/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ca.sheridancollege.project;
import java.util.ArrayList;
import java.util.Arrays;
/**
 *
 * @author titus
 */
public class WarGame extends Game {

    private static final int MAX_ROUNDS = 2000; // stops infinite loops from happening

    private GameDisplay display;
    private InputValidator input;
    private WarResolver resolver;

    private WarPlayer player1;
    private WarPlayer player2;
    private int roundsPlayed;
    private boolean drawn;

    public WarGame() {
        super("War");
        display = new GameDisplay();
        input = new InputValidator();
        resolver = new WarResolver(display);
    }

    
    
    @Override
    public void play() {
       display.showWelcome();
        display.showRules();
        setupPlayers();

         do {
            boolean pause = input.getYesNo("Pause after each round? (y/n): ");
            dealCards();
            playRounds(pause);
            declareWinner();
        }  while (input.getYesNo("Play again? (y/n): "));

        display.showGoodbye();
    }

    private void setupPlayers() {
        String name1 = input.getValidName("Enter Player 1 name: ");
        String name2 = input.getUniqueName("Enter Player 2 name: ", name1);
        player1 = new WarPlayer(name1);
        player2 = new WarPlayer(name2);

        // update parent Game player list
        ArrayList<Player> players = new ArrayList<>();
        players.add(player1);
        players.add(player2);
        setPlayers(players);
    }

    private void dealCards() {
        player1.clearHand();
        player2.clearHand();

        Deck deck = new Deck();
        while (deck.getCardCount() > 0) {
            player1.addCard(deck.removeCard());
            player2.addCard(deck.removeCard());
        }
    }

    private void playRounds(boolean pause) {
        roundsPlayed = 0;
        drawn = false;

        while (player1.hasCards() && player2.hasCards() && roundsPlayed < MAX_ROUNDS) {
            roundsPlayed++;
            display.showRoundHeader(roundsPlayed);

            WarPlayer winner = resolver.resolveRound(player1, player2);
            if (winner == null) {
                // game ends in a draw if someone runs out of cards mid-war
                drawn = true;
                return;
            }

            display.showCardCounts(Arrays.asList(player1, player2));
            
            if (pause) {
                input.waitForEnter("Press Enter for the next round...");
            }
        }
    }

    @Override
    public void declareWinner() {
        if (drawn) {
            display.showDraw(roundsPlayed);
            return;
        }

        // the player that has no more cards wins (this covers both 0 cards left and round limit reached)
        if (player1.getHandSize() > player2.getHandSize()) {
            display.showGameWinner(player1, roundsPlayed);
        } else if (player2.getHandSize() > player1.getHandSize()) {
            display.showGameWinner(player2, roundsPlayed);
        } else {
            display.showDraw(roundsPlayed);
        }
    }

}
