package ca.sheridancollege.project;

import java.io.PrintStream;
import java.util.Scanner;

/**
 * Reads and validates everything the user types in the War game.
 *
 * Each "get" method keeps asking until the input is valid, so the rest of
 * the game never has to deal with bad input. The "isValid" methods are
 * static and don't use the keyboard, so they are easy to JUnit test.
 *
 * @author Toluwanimi Akinfaloye
 */
public class InputValidator {

    /** Longest name allowed. */
    public static final int MAX_NAME_LENGTH = 20;

    private final Scanner scanner;
    private final PrintStream out;

    /**
     * Creates a validator that reads from the keyboard and prints to the console.
     */
    public InputValidator() {
        this(new Scanner(System.in), System.out);
    }

    /**
     * Creates a validator with a custom input and output (useful for testing).
     *
     * @param scanner where input is read from
     * @param out where prompts and error messages are printed
     */
    public InputValidator(Scanner scanner, PrintStream out) {
        this.scanner = scanner;
        this.out = out;
    }

    // ------------------------------------------------------------
    // Rules (no keyboard needed - easy to test)
    // ------------------------------------------------------------

    /**
     * A valid name is 1-20 characters after trimming, and contains only
     * letters, spaces, hyphens or apostrophes, and at least one letter.
     *
     * @param name the name to check
     * @return true if the name is valid
     */
    public static boolean isValidName(String name) {
        if (name == null) {
            return false;
        }
        String trimmed = name.trim();
        if (trimmed.isEmpty() || trimmed.length() > MAX_NAME_LENGTH) {
            return false;
        }
        return trimmed.matches("[A-Za-z][A-Za-z '\\-]*");
    }

    /**
     * Checks that two names are not the same (ignoring case and extra spaces).
     *
     * @param first first player's name
     * @param second second player's name
     * @return true if the names are different
     */
    public static boolean areNamesDifferent(String first, String second) {
        if (first == null || second == null) {
            return false;
        }
        return !first.trim().equalsIgnoreCase(second.trim());
    }

    /**
     * @param input the user's answer
     * @return true if the answer is y, yes, n or no (any case)
     */
    public static boolean isValidYesNo(String input) {
        if (input == null) {
            return false;
        }
        String answer = input.trim().toLowerCase();
        return answer.equals("y") || answer.equals("yes")
                || answer.equals("n") || answer.equals("no");
    }

    /**
     * @param input the user's text
     * @param min smallest allowed number
     * @param max largest allowed number
     * @return true if the text is a whole number between min and max
     */
    public static boolean isIntInRange(String input, int min, int max) {
        if (input == null) {
            return false;
        }
        try {
            int value = Integer.parseInt(input.trim());
            return value >= min && value <= max;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    // ------------------------------------------------------------
    // Prompts (keep asking until the input is valid)
    // ------------------------------------------------------------

    /**
     * Asks for a player name until a valid one is entered.
     *
     * @param prompt message shown to the user
     * @return the trimmed, valid name
     */
    public String getValidName(String prompt) {
        while (true) {
            out.print(prompt);
            String input = readLine();
            if (isValidName(input)) {
                return input.trim();
            }
            out.println("Invalid name. Use 1-" + MAX_NAME_LENGTH
                    + " letters (spaces, - and ' allowed). Try again.");
        }
    }

    /**
     * Asks for a name that is valid AND different from an existing name.
     *
     * @param prompt message shown to the user
     * @param takenName the name already used by the other player
     * @return the trimmed, valid, unique name
     */
    public String getUniqueName(String prompt, String takenName) {
        while (true) {
            String name = getValidName(prompt);
            if (areNamesDifferent(name, takenName)) {
                return name;
            }
            out.println("That name is already taken. Please choose a different name.");
        }
    }

    /**
     * Asks a yes/no question until y/yes/n/no is entered.
     *
     * @param prompt message shown to the user
     * @return true for yes, false for no
     */
    public boolean getYesNo(String prompt) {
        while (true) {
            out.print(prompt);
            String input = readLine();
            if (isValidYesNo(input)) {
                return input.trim().toLowerCase().startsWith("y");
            }
            out.println("Please enter y or n.");
        }
    }

    /**
     * Asks for a whole number in a range until a valid one is entered.
     *
     * @param prompt message shown to the user
     * @param min smallest allowed number
     * @param max largest allowed number
     * @return the valid number
     */
    public int getIntInRange(String prompt, int min, int max) {
        while (true) {
            out.print(prompt);
            String input = readLine();
            if (isIntInRange(input, min, max)) {
                return Integer.parseInt(input.trim());
            }
            out.println("Please enter a whole number from " + min + " to " + max + ".");
        }
    }

    /**
     * Pauses until the user presses Enter (e.g. "Press Enter to flip").
     *
     * @param prompt message shown to the user
     */
    public void waitForEnter(String prompt) {
        out.print(prompt);
        readLine();
    }

    /**
     * Reads one line. If input runs out, the game can't continue,
     * so an exception is thrown instead of looping forever.
     */
    private String readLine() {
        if (!scanner.hasNextLine()) {
            throw new IllegalStateException("No more input available.");
        }
        return scanner.nextLine();
    }
}
