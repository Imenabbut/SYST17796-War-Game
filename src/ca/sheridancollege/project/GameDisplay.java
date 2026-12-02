package ca.sheridancollege.project;

import java.io.PrintStream;
import java.util.List;

/**
 * Handles all console output for the War game.
 *
 * Keeping every print statement here means the game logic classes
 * (Game, WarResolver) only make decisions, and this class only shows
 * results. To change how the game looks, only this class changes.
 *
 * @author Toluwanimi Akinfaloye
 */
public class GameDisplay {

    private static final String LINE = "==========================================";
    private static final String THIN_LINE = "------------------------------------------";

    private final PrintStream out;

    /**
     * Creates a display that prints to the console.
     */
    public GameDisplay() {
        this(System.out);
    }

    /**
     * Creates a display that prints to a custom stream (useful for testing).
     *
     * @param out where output is printed
     */
    public GameDisplay(PrintStream out) {
        this.out = out;
    }

    /** Shows the title screen. */
    public void showWelcome() {
        out.println(LINE);
        out.println("          WELCOME TO THE GAME OF WAR");
        out.println(LINE);
    }

    /** Shows a short summary of the rules. */
    public void showRules() {
        out.println("RULES:");
        out.println(" 1. The deck is split evenly between two players.");
        out.println(" 2. Each round, both players flip their top card.");
        out.println(" 3. The higher card wins both cards.");
        out.println(" 4. If the cards tie, it's WAR: each player places cards");
        out.println("    face down, then flips one more. The higher card wins all.");
        out.println(" 5. A player who runs out of cards loses.");
        out.println(THIN_LINE);
    }

    /**
     * Shows the round number.
     *
     * @param roundNumber the current round
     */
    public void showRoundHeader(int roundNumber) {
        out.println();
        out.println("--------------- ROUND " + roundNumber + " ---------------");
    }

    /**
     * Shows the card a player flipped.
     *
     * @param player the player
     * @param card the card they flipped
     */
    public void showPlayedCard(WarPlayer player, Card card) {
        out.println(player.getName() + " plays: " + card);
    }

    /**
     * Shows who won the round and how many cards they took.
     *
     * @param winner the round winner
     * @param cardsWon number of cards collected
     */
    public void showRoundWinner(WarPlayer winner, int cardsWon) {
        out.println(">> " + winner.getName() + " wins the round and takes "
                + cardsWon + " cards!");
    }

    /** Announces that the cards tied and a war is starting. */
    public void showWar() {
        out.println("*** It's a tie... THIS MEANS WAR! ***");
    }

    /**
     * Shows that cards were placed face down during a war.
     *
     * @param player the player
     * @param count number of face-down cards
     */
    public void showFaceDownCards(WarPlayer player, int count) {
        out.println(player.getName() + " places " + count + " card(s) face down.");
    }

    /**
     * Shows that a player can't go to war because they don't have enough cards.
     *
     * @param player the player who ran out
     */
    public void showNotEnoughCardsForWar(WarPlayer player) {
        out.println(player.getName() + " doesn't have enough cards to go to war!");
    }

    /**
     * Shows how many cards each player has left.
     *
     * @param players the players in the game
     */
    public void showCardCounts(List<WarPlayer> players) {
        StringBuilder sb = new StringBuilder("Cards left -> ");
        for (int i = 0; i < players.size(); i++) {
            WarPlayer p = players.get(i);
            sb.append(p.getName()).append(": ").append(p.getHandSize());
            if (i < players.size() - 1) {
                sb.append(" | ");
            }
        }
        out.println(sb);
    }

    /**
     * Announces the overall winner.
     *
     * @param winner the player who won the game
     * @param roundsPlayed total rounds played
     */
    public void showGameWinner(WarPlayer winner, int roundsPlayed) {
        out.println();
        out.println(LINE);
        out.println("  " + winner.getName().toUpperCase() + " WINS THE GAME!");
        out.println("  Rounds played: " + roundsPlayed);
        out.println(LINE);
    }

    /**
     * Announces a draw (e.g. if a round limit is reached with equal cards).
     *
     * @param roundsPlayed total rounds played
     */
    public void showDraw(int roundsPlayed) {
        out.println();
        out.println(LINE);
        out.println("  THE GAME IS A DRAW after " + roundsPlayed + " rounds.");
        out.println(LINE);
    }

    /**
     * Shows an error or warning message.
     *
     * @param message the message
     */
    public void showMessage(String message) {
        out.println(message);
    }

    /** Shows the goodbye message. */
    public void showGoodbye() {
        out.println("Thanks for playing War! Goodbye.");
    }
}
