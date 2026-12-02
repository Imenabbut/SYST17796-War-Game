package ca.sheridancollege.project;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.List;

/**
 * A player in the game of War.
 *
 * Extends the starter-code Player class. Each player holds a hand of cards
 * like a face-down pile: cards are played from the TOP and cards won are
 * added to the BOTTOM.
 *
 * The hand is private and only changed through this class's methods
 * (encapsulation), so no other class can add or remove cards directly.
 *
 * @author Toluwanimi Akinfaloye
 */
public class WarPlayer extends Player {

    private final Deque<Card> hand;
    private Card lastPlayedCard;

    /**
     * Creates a player with an empty hand.
     *
     * @param name the player's name (should be validated by InputValidator first)
     */
    public WarPlayer(String name) {
        super(name);
        this.hand = new ArrayDeque<>();
        this.lastPlayedCard = null;
    }
    /**
     * Returns the player's name. The starter Player class stores the name
     * as "playerID", so this gives it a clearer name for display.
     *
     * @return the player's name
     */
    public String getName() {
        return getPlayerID();
    }

    /**
     * Flips the top card of the hand and remembers it as the last played card.
     * Required by the abstract Player class.
     */
    @Override
    public void play() {
        lastPlayedCard = playCard();
    }

    /**
     * Removes and returns the top card of the hand.
     *
     * @return the top card
     * @throws IllegalStateException if the hand is empty
     */
    public Card playCard() {
        if (hand.isEmpty()) {
            throw new IllegalStateException(getName() + " has no cards left to play.");
        }
        return hand.pollFirst();
    }

    /**
     * Adds one card to the bottom of the hand (used when dealing).
     *
     * @param card the card to add; nulls are ignored
     */
    public void addCard(Card card) {
        if (card != null) {
            hand.addLast(card);
        }
    }

    /**
     * Adds won cards to the bottom of the hand.
     *
     * @param cards the cards won this round; nulls are ignored
     */
    public void addCards(List<? extends Card> cards) {
        if (cards == null) {
            return;
        }
        for (Card card : cards) {
            addCard(card);
        }
    }

    /**
     * @return number of cards currently in the hand
     */
    public int getHandSize() {
        return hand.size();
    }

    /**
     * @return true if the player still has at least one card
     */
    public boolean hasCards() {
        return !hand.isEmpty();
    }

    /**
     * Checks if the player has enough cards for a move, e.g. a war
     * (WarResolver decides how many cards a war needs).
     *
     * @param count number of cards needed
     * @return true if the hand has at least that many cards
     */
    public boolean hasAtLeast(int count) {
        return hand.size() >= count;
    }

    /**
     * @return the card flipped by the most recent call to play(), or null
     */
    public Card getLastPlayedCard() {
        return lastPlayedCard;
    }

    /**
     * Returns a read-only copy of the hand, top card first.
     * Other classes can look at it but cannot change it.
     *
     * @return unmodifiable list of the cards in the hand
     */
    public List<Card> getHand() {
        return Collections.unmodifiableList(new ArrayList<>(hand));
    }

    /**
     * Empties the hand (for starting a new game).
     */
    public void clearHand() {
        hand.clear();
        lastPlayedCard = null;
    }

    @Override
    public String toString() {
        return getName() + " (" + getHandSize() + " cards)";
    }
}
