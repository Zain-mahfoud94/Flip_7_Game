package com.zcompany.Deck;


import com.zcompany.Cards.ActionCards;
import com.zcompany.Cards.Card;
import com.zcompany.Cards.NumberCards;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

// Represents the deck of cards in Flip 7
public class Deck {
    private final List<Card> cards;
    private final Random random;

    // initialize the deck
    public Deck() {
        this.cards = new ArrayList<>();
        this.random = new Random();
        initializeDeck();
        shuffle();
    }


    // Factory method to create the standard Flip 7 deck
    private void initializeDeck() {
        cards.clear();

        // Add number cards (0-12 with increasing frequency)
        for (int value = 0; value <= 12; value++) {
            int count = value == 0 ? 1 : value;
            for (int i = 0; i < count; i++) {
                cards.add(new NumberCards(value));
            }
        }

        // Add 3 action cards of each type
        for (int i = 0; i < 3; i++) {
            cards.add(ActionCards.FREEZE);
            cards.add(ActionCards.FLIP_THREE);
            cards.add(ActionCards.SECOND_CHANCE);
        }
    }

    // Shuffles the deck
    public void shuffle() {
        Collections.shuffle(cards, random);
    }


    // return the top of the deck card, or null if deck is empty
    public Card drawCard() {
        if (cards.isEmpty()) {
            return null;
        }
        return cards.removeFirst();
    }

    // return number of cards left in deck
    public int remainingCards() {
        return cards.size();
    }

    // return true if empty, false otherwise
    public boolean isEmpty() {
        return cards.isEmpty();
    }

    //Resets and reshuffles the entire deck
    public void reset() {
        initializeDeck();
        shuffle();
    }

    // unmodifiable list of remaining cards
    public List<Card> getRemainingCards() {
        return List.copyOf(cards);
    }
}
