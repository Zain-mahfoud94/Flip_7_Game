
import com.zcompany.Cards.NumberCards;
import com.zcompany.Player.PlayerHand;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class SpielerHandTest {

    private PlayerHand hand;

    @BeforeEach
    void setUp() {
        // This runs before EVERY test, ensuring a fresh hand
        hand = new PlayerHand();
    }

    @Test
    void testCalculateScore_NormalCards() {
        // Arrange
        hand.addCard(new NumberCards(5));
        hand.addCard(new NumberCards(7));
        hand.addCard(new NumberCards(3));

        // Act
        int score = hand.calculateScore();

        // Assert
        assertEquals(15, score, "The score should be the sum of all number cards (5+7+3).");
    }

    @Test
    void testBustDetection_DuplicateNumbers() {
        // Arrange
        hand.addCard(new NumberCards(4));
        hand.addCard(new NumberCards(8));

        // Act & Assert
        assertFalse(hand.hasDuplicate(), "Hand should not have duplicates yet.");

        hand.addCard(new NumberCards(4)); // Adding a duplicate!
        assertTrue(hand.hasDuplicate(), "Hand should detect the duplicate 4.");
    }

    @Test
    void testSecondChance_PreventsFirstBustAndIsConsumed() {
        // Arrange
        hand.addCard(new NumberCards(6));
        hand.activateSecondChance(); // Player drew a Second Chance card

        assertTrue(hand.hasSecondChance(), "Second chance should be active.");

        // Act - Draw a duplicate
        hand.addCard(new NumberCards(6));

        // Simulate Dealer logic calling the check
        if (hand.hasDuplicate() && hand.hasSecondChance()) {
            hand.consumeSecondChance(); // The dealer consumes it
        }

        // Assert
        assertFalse(hand.hasSecondChance(), "Second chance MUST be consumed after saving the player!");
        assertFalse(hand.isBusted(), "Player should NOT be busted because Second Chance saved them.");
    }

    @Test
    void testScoreIsZeroWhenBusted() {
        // Arrange
        hand.addCard(new NumberCards(10));
        hand.addCard(new NumberCards(12));
        hand.bust(); // Player officially busts

        // Act
        int score = hand.calculateScore();

        // Assert
        assertEquals(0, score, "A busted hand must always return 0 points for the round.");
    }
}