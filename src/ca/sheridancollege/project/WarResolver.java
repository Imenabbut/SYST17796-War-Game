/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ca.sheridancollege.project;

import java.util.ArrayList;
import java.util.Collections;
/**
 *
 * @author titus
 */
public class WarResolver {

    private GameDisplay display;

    public WarResolver(GameDisplay display) {
        this.display = display;
    }

    public WarPlayer resolveRound(WarPlayer p1, WarPlayer p2) {
        ArrayList<Card> pile = new ArrayList<>();

        PlayingCard c1 = (PlayingCard) p1.playCard();
        PlayingCard c2 = (PlayingCard) p2.playCard();
        pile.add(c1);
        pile.add(c2);
        display.showPlayedCard(p1, c1);
        display.showPlayedCard(p2, c2);

        // loop as long as the cards have the same rank
        while (c1.getRank() == c2.getRank()) {
            display.showWar();

            // each player needs 3 face-down cards + 1 face-up card (4 total)
            if (!p1.hasAtLeast(4) && !p2.hasAtLeast(4)) {
                display.showNotEnoughCardsForWar(p1);
                display.showNotEnoughCardsForWar(p2);
                return null; // draw if neither has enough cards
            } else if (!p1.hasAtLeast(4)) {
                display.showNotEnoughCardsForWar(p1);
                return givePileToWinner(p2, pile);
            } else if (!p2.hasAtLeast(4)) {
                display.showNotEnoughCardsForWar(p2);
                return givePileToWinner(p1, pile);
            }

            // add 3 face-down cards from each player
            for (int i = 0; i < 3; i++) {
                pile.add(p1.playCard());
                pile.add(p2.playCard());
            }
            display.showFaceDownCards(p1, 3);
            display.showFaceDownCards(p2, 3);

            // play the deciding face-up cards
            c1 = (PlayingCard) p1.playCard();
            c2 = (PlayingCard) p2.playCard();
            pile.add(c1);
            pile.add(c2);
            display.showPlayedCard(p1, c1);
            display.showPlayedCard(p2, c2);
        }

        // check who had the higher card
        if (c1.getRank().compareTo(c2.getRank()) > 0) {
            return givePileToWinner(p1, pile);
        } else {
            return givePileToWinner(p2, pile);
        }
    }

    private WarPlayer givePileToWinner(WarPlayer winner, ArrayList<Card> pile) {
        Collections.shuffle(pile); // shuffle so the game doesn't repeat the same loop
        winner.addCards(pile);
        display.showRoundWinner(winner, pile.size());
        return winner;
    }
}