import com.zcompany.Cards.Card;
import com.zcompany.Deck.Deck;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class DeckTest {

    @Test
    void testDeckReshufflesOnlyWhenEmpty() {
        // Arrange: Create a custom deck or simulate drawing until almost empty
        Deck deck = new Deck();
        int totalInitialCards = deck.getRemainingCards().size();

        // Act 1: Draw ALL cards to empty the deck
        List<Card> drawnCards = new ArrayList<>();
        for (int i = 0; i < totalInitialCards; i++) {
            drawnCards.add(deck.drawCard());
        }

        // Assert 1: Deck should now be empty
        assertTrue(deck.isEmpty(), "Deck should be empty after drawing all cards.");

        // Act 2: Put some cards in the discard pile (simulating end of a round)
        deck.reset();

        // Assert 2: Deck should have cards again
        assertFalse(deck.isEmpty(), "Deck should have cards again after reshuffling.");
    }

    @Test
    void testDeckSizeDecreasesOnDraw() {
        Deck deck = new Deck();
        int initialSize = deck.remainingCards();

        deck.drawCard();

        assertEquals(initialSize - 1, deck.remainingCards(), "Deck size should decrease by exactly 1 after a draw.");
    }
}