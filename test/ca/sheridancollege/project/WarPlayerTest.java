package ca.sheridancollege.project;

import java.util.Arrays;
import java.util.List;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 * JUnit tests for WarPlayer (good, bad and boundary cases).
 *
 * @author Toluwanimi Akinfaloye
 */
public class WarPlayerTest {

    /** Simple card used only for testing, so these tests don't depend on other classes. */
    private static class TestCard extends Card {
        private final String label;
        TestCard(String label) { this.label = label; }
        @Override public String toString() { return label; }
    }

    private WarPlayer player;
    private Card ace;
    private Card king;
    private Card two;

    @Before
    public void setUp() {
        player = new WarPlayer("Tolu");
        ace = new TestCard("Ace of Spades");
        king = new TestCard("King of Hearts");
        two = new TestCard("2 of Clubs");
    }

    @Test
    public void testNewPlayerHasEmptyHand() {
        assertEquals("Tolu", player.getName());
        assertEquals(0, player.getHandSize());
        assertFalse(player.hasCards());
        assertNull(player.getLastPlayedCard());
    }

    @Test
    public void testPlayCardTakesFromTop() {
        player.addCard(ace);
        player.addCard(king);
        assertSame(ace, player.playCard());
        assertEquals(1, player.getHandSize());
    }

    @Test
    public void testWonCardsGoToBottom() {
        player.addCard(ace);
        player.addCards(Arrays.asList(king, two));
        assertSame(ace, player.playCard());
        assertSame(king, player.playCard());
        assertSame(two, player.playCard());
    }

    @Test
    public void testPlaySetsLastPlayedCard() {
        player.addCard(king);
        player.play();
        assertSame(king, player.getLastPlayedCard());
        assertFalse(player.hasCards());
    }

    @Test(expected = IllegalStateException.class)
    public void testPlayCardWithEmptyHandThrows() {
        player.playCard();
    }

    @Test
    public void testNullCardsIgnored() {
        player.addCard(null);
        player.addCards(null);
        player.addCards(Arrays.asList(ace, null));
        assertEquals(1, player.getHandSize());
    }

    @Test
    public void testHasAtLeastBoundary() {
        player.addCards(Arrays.asList(ace, king, two));
        assertTrue(player.hasAtLeast(3));   // exactly enough
        assertFalse(player.hasAtLeast(4));  // one short
    }

    @Test(expected = UnsupportedOperationException.class)
    public void testGetHandCannotBeModified() {
        player.addCard(ace);
        List<Card> hand = player.getHand();
        hand.add(king);
    }

    @Test
    public void testClearHand() {
        player.addCard(ace);
        player.play();
        player.addCard(king);
        player.clearHand();
        assertEquals(0, player.getHandSize());
        assertNull(player.getLastPlayedCard());
    }
}
