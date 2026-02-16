package com.zcompany.CardDealer;


import com.zcompany.CardDealer.Probability.ProbabilityCalculator;
import com.zcompany.CardDealer.Probability.StandardProbabilityCalculator;
import com.zcompany.Cards.ActionCards;
import com.zcompany.Cards.Card;
import com.zcompany.Deck.Deck;
import com.zcompany.Game.GameState;
import com.zcompany.GameStrategy.Gamestrategie;
import com.zcompany.Player.Player;
import com.zcompany.Player.PlayerAction;
import com.zcompany.Player.PlayerHand;

import java.util.*;

// The Dealer controls the game flow and manages player turns
public class Dealer {
    private final Deck deck;
    private final List<Player> players;
    private final Map<Player, Gamestrategie> strategies;
    private final ProbabilityCalculator probabilityCalculator;
    private final List<Card> discardPile;

    public Dealer(List<Player> players, Map<Player, Gamestrategie> strategies) {
        this(players, strategies, new StandardProbabilityCalculator());
    }

    public Dealer(List<Player> players, Map<Player, Gamestrategie> strategies,
                  ProbabilityCalculator probabilityCalculator) {
        if (players.size() < 3 || players.size() > 18) {
            throw new IllegalArgumentException("Number of players must be between 3 and 18");
        }

        this.players = new ArrayList<>(players);
        this.strategies = new HashMap<>(strategies);
        this.probabilityCalculator = probabilityCalculator;
        this.deck = new Deck();
        this.discardPile = new ArrayList<>();

        for (Player player : players) {
            if (!strategies.containsKey(player)) {
                throw new IllegalArgumentException("All players must have a strategy assigned");
            }
        }
    }

    // Plays a single round for all players
    public void playRound() {
        System.out.println("\n========== Starting New Round ==========");

        for (Player player : players) {
            player.resetHand();
        }

        // Initial Deal (1 card per player to start)
        for (Player player : players) {
            drawCard(player, false);
        }

        // Turn loop: continues until all players are stopped, frozen, or busted
        boolean roundActive = true;
        while (roundActive) {
            int activeCount = 0;

            for (Player player : players) {
                PlayerHand hand = player.getCurrentHand();
                if (!hand.hasStopped() && !hand.isBusted()) {
                    activeCount++;
                    playPlayerTurn(player);
                }
            }

            if (activeCount == 0) {
                roundActive = false;
            }
        }

        scoreRound();
    }

    // Plays a single player's turn
    private void playPlayerTurn(Player player) {
        PlayerHand hand = player.getCurrentHand();
        if (hand.hasStopped() || hand.isBusted()) return;

        System.out.println("\n--- " + player.getName() + "'s Turn ---");
        Gamestrategie strategy = strategies.get(player);

        GameState gameState = buildGameState(player);

        System.out.println("Current hand: " + hand.getCards());
        System.out.println("Current score: " + hand.calculateScore());
        System.out.println("Win probability: " + String.format("%.2f%%", gameState.getWinProbability() * 100));
        System.out.println("Remaining cards in deck: " + deck.remainingCards());

        PlayerAction action = strategy.decideAction(gameState);
        System.out.println("Decision: " + action);

        executeAction(player, action);
    }

    // Executes a player action
    private void executeAction(Player player, PlayerAction action) {
        PlayerHand hand = player.getCurrentHand();

        switch (action) {
            case HIT:
                drawCard(player, true);
                break;
            case STAY:
                hand.stop();
                System.out.println(player.getName() + " stops.");
                break;
        }
    }

    // Draws a card for a player and triggers actions immediately
    private void drawCard(Player player, boolean triggerActions) {
        if (deck.isEmpty()) {
            reshuffleDeck();
        }

        Card card = deck.drawCard();
        if (card == null) {
            System.out.println("No cards available!");
            player.getCurrentHand().stop();
            return;
        }

        PlayerHand hand = player.getCurrentHand();
        hand.addCard(card);

        System.out.println("Drew: " + card);

        if (card.isActionCard()) {
            if (triggerActions) {
                handleActionCard(player, (ActionCards) card);
            }
        } else {
            checkBust(player);
        }
    }

    // Checks if the player busted, considering Second Chance
    private void checkBust(Player player) {
        PlayerHand hand = player.getCurrentHand();

        if (hand.hasDuplicate()) {
            if (hand.hasSecondChance()) {
                System.out.println(player.getName() + " used SECOND CHANCE to survive a duplicate!");
                hand.consumeSecondChance(); // Custom method needed in SpielerHand to remove the buff
            } else {
                hand.bust();
                System.out.println("BUST! " + player.getName() + " drew a duplicate number card.");
            }
        }
    }

    // Handles action cards IMMEDIATELY upon being drawn
    private void handleActionCard(Player player, ActionCards actionCard) {
        PlayerHand hand = player.getCurrentHand();

        switch (actionCard) {
            case FREEZE:
                Player freezeTarget = selectTargetForAction(player, "FREEZE");
                if (freezeTarget != null) {
                    freezeTarget.getCurrentHand().freeze();
                    System.out.println(player.getName() + " FROZE " + freezeTarget.getName() + "!");
                }
                break;

            case FLIP_THREE:
                Player flipThreeTarget = selectTargetForAction(player, "FLIP THREE");
                if (flipThreeTarget != null) {
                    System.out.println(player.getName() + " forces " + flipThreeTarget.getName() + " to draw 3 cards!");
                    executeFlipThree(flipThreeTarget);
                }
                break;

            case SECOND_CHANCE:
                hand.activateSecondChance();
                System.out.println("✨ " + player.getName() + " activated SECOND CHANCE! Next duplicate will be ignored.");
                break;
        }
    }

    // Forces the target to draw 3 cards consecutively.
    private void executeFlipThree(Player target) {
        PlayerHand targetHand = target.getCurrentHand();

        for (int i = 0; i < 3; i++) {
            // Stop drawing if they bust early or deck runs out
            if (targetHand.isBusted() || deck.isEmpty()) {
                break;
            }
            System.out.println("   -> Forced Draw " + (i + 1) + "/3 for " + target.getName() + "...");
            drawCard(target, true);
        }
    }

    // The player will deliberately choose the active opponent with the highest score.
    private Player selectTargetForAction(Player sourcePlayer, String actionName) {
        List<Player> validTargets = new ArrayList<>();

        for (Player p : players) {
            if (!p.getCurrentHand().hasStopped() && !p.getCurrentHand().isBusted()) {
                validTargets.add(p);
            }
        }

        if (validTargets.isEmpty()) return null;

        List<Player> opponents = new ArrayList<>(validTargets);
        opponents.remove(sourcePlayer);

        if (opponents.isEmpty()) {
            System.out.println(sourcePlayer.getName() + " has no other active opponents and must target themselves!");
            return sourcePlayer;
        }

        // Strategic Choice: Target the opponent who currently has the most points in this round
        Player target = opponents.stream()
                .max(Comparator.comparingInt(p -> p.getCurrentHand().calculateScore()))
                .orElse(opponents.getFirst());

        System.out.println("00000 Target selected: " + target.getName());
        return target;
    }

    // Builds the current game state for a player
    private GameState buildGameState(Player player) {
        List<Player> stoppedPlayers = new ArrayList<>();
        for (Player p : players) {
            if (p.getCurrentHand().hasStopped()) {
                stoppedPlayers.add(p);
            }
        }

        double probability = probabilityCalculator.calculateNoBustProbability(
                player.getCurrentHand(),
                deck.getRemainingCards()
        );

        return new GameState.Builder()
                .currentPlayer(player)
                .playerCards(player.getCurrentHand().getCards())
                .stoppedPlayers(stoppedPlayers)
                .remainingCardsInDeck(deck.remainingCards())
                .remainingCards(deck.getRemainingCards())
                .winProbability(probability)
                .build();
    }

    // Scores the round, awards points, and moves cards to discard pile
    private void scoreRound() {
        System.out.println("\n=== Round Scoring ===");

        for (Player player : players) {
            PlayerHand hand = player.getCurrentHand();
            int roundScore = hand.calculateScore();
            player.addToTotalScore(roundScore);

            System.out.println(player.getName() + ": +" + roundScore +
                    " points (Total: " + player.getTotalScore() + ")");

            discardPile.addAll(hand.getCards());
        }
    }

    // Reshuffles the deck with discarded cards
    private void reshuffleDeck() {
        System.out.println("\n*** Deck empty! Reshuffling the discard pile... ***");
        deck.reset();
        discardPile.clear();
    }

    public List<Player> getPlayers() {
        return Collections.unmodifiableList(players);
    }

    public Player getCurrentLeader() {
        return players.stream()
                .max(Comparator.comparingInt(Player::getTotalScore))
                .orElse(null);
    }
}