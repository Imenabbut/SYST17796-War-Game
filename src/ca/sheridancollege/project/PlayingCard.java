/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ca.sheridancollege.project;

/**
 * Represents a playing card with a rank and suit.
 *
 * @author Imen Abbut 
 * Date: November 28, 2026
 */
public class PlayingCard extends Card {

    private final Rank rank;
    private final Suit suit;

    /**
     * Creates a playing card.
     *
     * @param rank the card rank
     * @param suit the card suit
     */
    public PlayingCard(Rank rank, Suit suit) {
        this.rank = rank;
        this.suit = suit;
    }

    /**
     * @return the rank of the card
     */

    /**
     * @return the string of the card
     */
    public Rank getRank() {
        return rank;
    }

    public Suit getSuit() {
        return suit;
    }

    /**
     * @return the string of the representation of the card
     */

    @Override
    public String toString() {
        return rank + " of " + suit;
    }
}
