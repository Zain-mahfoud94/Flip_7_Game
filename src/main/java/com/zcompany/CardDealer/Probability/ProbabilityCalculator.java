package com.zcompany.CardDealer.Probability;


import com.zcompany.Cards.Card;
import com.zcompany.Player.PlayerHand;

import java.util.List;

public interface ProbabilityCalculator {
    // Calculates the probability that the next card drawn will not cause a bust
    double calculateNoBustProbability(PlayerHand playerHand, List<Card> remainingCards);
}
