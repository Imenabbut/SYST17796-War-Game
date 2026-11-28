/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ca.sheridancollege.project;

/**
 * Represents a standard deck of 52 playing cards.
 *
 * @author Imen Abbut Date: November 28, 2026
 */
public class Deck extends GroupOfCards {

    /**
     * Creates and shuffles a deck of 52 cards.
     */
    public Deck() {
        super(52);
        for (Suit suit : Suit.values()) {
            for (Rank rank : Rank.values()) {
                addCard(new PlayingCard(rank, suit));

            }
        }
        shuffle();
    }

}
