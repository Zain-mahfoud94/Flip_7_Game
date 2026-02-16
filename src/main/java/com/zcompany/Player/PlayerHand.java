package com.zcompany.Player;



import com.zcompany.Cards.ActionCards;
import com.zcompany.Cards.Card;
import com.zcompany.Cards.NumberCards;

import java.util.*;

// Represents a player's hand and state in the current round
public class PlayerHand {
    private final List<Card> cards;
    private boolean hasStopped;
    private boolean isBusted;
    private boolean hasSecondChance;
    private boolean isFrozen;

    public PlayerHand() {
        this.cards = new ArrayList<>();
        this.hasStopped = false;
        this.isBusted = false;
        this.hasSecondChance = false;
        this.isFrozen = false;
    }

    // Adds a card to the hand
    public void addCard(Card card) {
        if (card == null) {
            throw new IllegalArgumentException("Card cannot be null");
        }
        cards.add(card);
    }

    // Gets all cards in hand
    public List<Card> getCards() {
        return Collections.unmodifiableList(cards);
    }

    // return true if duplicate exists
    public boolean hasDuplicate() {
        Set<Integer> seenValues = new HashSet<>();
        for (Card card : cards) {
            if (!card.isActionCard()) {
                NumberCards numberCard = (NumberCards) card;
                if (!seenValues.add(numberCard.getValue())) {
                    return true;
                }
            }
        }
        return false;
    }

    // Calculates the current score for this hand
    public int calculateScore() {

        if (isBusted) {
            return 0;
        }

        // Check for duplicates
        if (hasDuplicate() && !hasSecondChance) {
            return 0;
        }

        int score = 0;
        boolean hasSecondChanceCard = false;

        for (Card card : cards) {
            if (!card.isActionCard()) {
                score += card.getValue();
            } else if (card == ActionCards.SECOND_CHANCE) {
                hasSecondChanceCard = true;
            }
        }

        // Apply Second Chance multiplier if present
        if (hasSecondChanceCard) {
            score = score * 2 + 2;
        }

        return score;
    }

    public boolean hasStopped() {
        return hasStopped;
    }

    public void stop() {
        this.hasStopped = true;
    }

    public boolean isBusted() {
        return isBusted;
    }

    public void bust() {
        this.isBusted = true;
    }

    public boolean hasSecondChance() {
        return hasSecondChance;
    }

    public void activateSecondChance() {
        this.hasSecondChance = true;
    }

    public void consumeSecondChance() {
        this.hasSecondChance = false;
    }

    public boolean isFrozen() {
        return isFrozen;
    }

    public void freeze() {
        this.isFrozen = true;
        this.hasStopped = true;
    }

    // Resets the hand for a new round
    public void reset() {
        cards.clear();
        hasStopped = false;
        isBusted = false;
        hasSecondChance = false;
        isFrozen = false;
    }

    @Override
    public String toString() {
        return "Hand{cards=" + cards + ", score=" + calculateScore() +
                ", stopped=" + hasStopped + ", busted=" + isBusted + "}";
    }
}
