
import com.zcompany.CardDealer.Probability.StandardProbabilityCalculator;
import com.zcompany.Cards.Card;
import com.zcompany.Cards.NumberCards;
import com.zcompany.Player.PlayerHand;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class StandardProbabilityCalculatorTest {

    @Test
    void testCalculateNoBustProbability_100PercentSafe() {
        // Arrange
        StandardProbabilityCalculator calculator = new StandardProbabilityCalculator();
        PlayerHand hand = new PlayerHand();
        hand.addCard(new NumberCards(5)); // Player only has a 5

        List<Card> remainingDeck = new ArrayList<>();
        remainingDeck.add(new NumberCards(3));
        remainingDeck.add(new NumberCards(4));
        remainingDeck.add(new NumberCards(6));
        // Deck does NOT contain a 5.

        // Act
        double probability = calculator.calculateNoBustProbability(hand, remainingDeck);

        // Assert
        assertEquals(1.0, probability, 0.001, "Probability should be 100% (1.0) since there are no 5s left.");
    }

    @Test
    void testCalculateNoBustProbability_50PercentSafe() {
        // Arrange
        StandardProbabilityCalculator calculator = new StandardProbabilityCalculator();
        PlayerHand hand = new PlayerHand();
        hand.addCard(new NumberCards(8)); // Player has an 8

        List<Card> remainingDeck = new ArrayList<>();
        remainingDeck.add(new NumberCards(8)); // Danger!
        remainingDeck.add(new NumberCards(2)); // Safe
        remainingDeck.add(new NumberCards(8)); // Danger!
        remainingDeck.add(new NumberCards(12)); // Safe
        // 4 cards total. Two of them are 8s. 2 safe, 2 dangerous.

        // Act
        double probability = calculator.calculateNoBustProbability(hand, remainingDeck);

        // Assert
        assertEquals(0.5, probability, 0.001, "Probability should be 50% (0.5) because half the deck is dangerous.");
    }

    @Test
    void testCalculateNoBustProbability_WithSecondChance() {
        // Arrange
        StandardProbabilityCalculator calculator = new StandardProbabilityCalculator();
        PlayerHand hand = new PlayerHand();
        hand.addCard(new NumberCards(10));
        hand.activateSecondChance(); // Player is protected!

        List<Card> remainingDeck = new ArrayList<>();
        remainingDeck.add(new NumberCards(10));
        remainingDeck.add(new NumberCards(10));
        // Even though the deck is ONLY duplicates, they have a second chance.

        // Act
        double probability = calculator.calculateNoBustProbability(hand, remainingDeck);

        // Assert
        assertEquals(1.0, probability, 0.001, "Probability should be 100% safe for the next card because Second Chance protects them.");
    }
}