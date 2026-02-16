package com.zcompany.CardDealer.Probability;


import com.zcompany.Cards.ActionCards;
import com.zcompany.Cards.Card;
import com.zcompany.Cards.NumberCards;
import com.zcompany.Player.PlayerHand;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class StandardProbabilityCalculator implements ProbabilityCalculator{
    @Override
    public double calculateNoBustProbability(PlayerHand playerHand, List<Card> remainingCards) {
        if (remainingCards.isEmpty()) {
            return 0.0;
        }
        // If the player ALREADY has an active Second Chance, the very next draw is 100% safe (1.0).
        if (playerHand.hasSecondChance()) {
            return 1.0;
        }

        // Get the number values already in the player's hand
        Set<Integer> existingNumbers = new HashSet<>();
        for (Card card : playerHand.getCards()) {
            if (!card.isActionCard()) {
                existingNumbers.add(card.getValue());
            }
        }
        // Count safe cards (cards that won't cause a bust)
        int safeCards = 0;
        int totalCards = remainingCards.size();

        for (Card card : remainingCards) {
            // Action cards are generally safe (except context-dependent ones)
            if (card.isActionCard()) {
                // FREEZE and FLIP_THREE might be risky, SECOND_CHANCE is beneficial
                if (card == ActionCards.SECOND_CHANCE) {
                    safeCards++;
                } else if (card == ActionCards.FREEZE) {
                    // Freeze forces stop, consider it "safe" as it doesn't cause bust
                    safeCards++;
                } else if (card == ActionCards.FLIP_THREE) {
                    // Flip three is risky, don't count as safe
                    // (simplified - actual risk depends on remaining cards)
                }
            } else {
                // Number card is safe if we don't already have that number
                NumberCards numberCard = (NumberCards) card;
                if (!existingNumbers.contains(numberCard.getValue())) {
                    safeCards++;
                }
            }
        }

        return (double) safeCards / totalCards;
    }
}
