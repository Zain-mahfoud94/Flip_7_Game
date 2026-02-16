
import com.zcompany.Player.Player;
import com.zcompany.Player.PlayerHand;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SpielerTest {

    @Test
    void testPlayerTotalScoreAccumulatesAcrossRounds() {
        // Arrange
        Player player = new Player(0, "ALICE");

        // Act - Round 1
        player.addToTotalScore(15);

        // Act - Round 2
        player.addToTotalScore(20);

        // Assert
        assertEquals(35, player.getTotalScore(), "Total score should accumulate across rounds.");
    }

    @Test
    void testPlayerHandCanBeFrozen() {
        // Arrange
        PlayerHand hand = new PlayerHand();

        // Act
        hand.stop(); // Simulating a Freeze action which forces a stop

        // Assert
        assertTrue(hand.hasStopped(), "Hand should be marked as stopped when frozen.");
    }
}