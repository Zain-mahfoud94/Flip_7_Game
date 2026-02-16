package com.zcompany.Game;


import com.zcompany.Cards.Card;
import com.zcompany.Player.Player;

import java.util.ArrayList;
import java.util.List;

public class GameState {
    private final Player currentPlayer;
    private final List<Card> playerCards;
    private final List<Player> stoppedPlayers;
    private final int remainingCardsInDeck;
    private final List<Card> remainingCards;
    private final double winProbability;

    private GameState(Builder builder) {
        this.currentPlayer = builder.currentPlayer;
        this.playerCards = List.copyOf(builder.playerCards);
        this.stoppedPlayers = List.copyOf(builder.stoppedPlayers);
        this.remainingCardsInDeck = builder.remainingCardsInDeck;
        this.remainingCards = List.copyOf(builder.remainingCards);
        this.winProbability = builder.winProbability;
    }

    public Player getCurrentPlayer() {
        return currentPlayer;
    }

    public List<Card> getPlayerCards() {
        return playerCards;
    }

    public List<Player> getStoppedPlayers() {
        return stoppedPlayers;
    }

    public int getRemainingCardsInDeck() {
        return remainingCardsInDeck;
    }

    public List<Card> getRemainingCards() {
        return remainingCards;
    }

    public double getWinProbability() {
        return winProbability;
    }

    // Builder pattern for creating GameState instances
    public static class Builder {
        private Player currentPlayer;
        private List<Card> playerCards = new ArrayList<>();
        private List<Player> stoppedPlayers = new ArrayList<>();
        private int remainingCardsInDeck;
        private List<Card> remainingCards = new ArrayList<>();
        private double winProbability;

        public Builder currentPlayer(Player player) {
            this.currentPlayer = player;
            return this;
        }

        public Builder playerCards(List<Card> cards) {
            this.playerCards = cards;
            return this;
        }

        public Builder stoppedPlayers(List<Player> players) {
            this.stoppedPlayers = players;
            return this;
        }

        public Builder remainingCardsInDeck(int count) {
            this.remainingCardsInDeck = count;
            return this;
        }

        public Builder remainingCards(List<Card> cards) {
            this.remainingCards = cards;
            return this;
        }

        public Builder winProbability(double probability) {
            this.winProbability = probability;
            return this;
        }

        public GameState build() {
            return new GameState(this);
        }
    }
}
