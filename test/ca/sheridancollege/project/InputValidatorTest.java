package ca.sheridancollege.project;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Scanner;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 * JUnit tests for InputValidator (good, bad and boundary cases).
 *
 * @author Toluwanimi Akinfaloye
 */
public class InputValidatorTest {

    private InputValidator validatorWithInput(String typed) {
        return new InputValidator(new Scanner(typed),
                new PrintStream(new ByteArrayOutputStream()));
    }

    // ---- isValidName ----
    @Test
    public void testIsValidNameGood() {
        assertTrue(InputValidator.isValidName("Tolu"));
        assertTrue(InputValidator.isValidName("Mary-Jane O'Neil"));
    }

    @Test
    public void testIsValidNameBad() {
        assertFalse(InputValidator.isValidName(null));
        assertFalse(InputValidator.isValidName(""));
        assertFalse(InputValidator.isValidName("   "));
        assertFalse(InputValidator.isValidName("Tolu123"));
        assertFalse(InputValidator.isValidName("-Tolu"));
    }

    @Test
    public void testIsValidNameBoundary() {
        assertTrue(InputValidator.isValidName("A"));                     // 1 char
        assertTrue(InputValidator.isValidName("ABCDEFGHIJKLMNOPQRST"));  // 20 chars
        assertFalse(InputValidator.isValidName("ABCDEFGHIJKLMNOPQRSTU")); // 21 chars
    }

    // ---- areNamesDifferent ----
    @Test
    public void testAreNamesDifferent() {
        assertTrue(InputValidator.areNamesDifferent("Tolu", "Imen"));
        assertFalse(InputValidator.areNamesDifferent("Tolu", " tolu "));
        assertFalse(InputValidator.areNamesDifferent(null, "Tolu"));
    }

    // ---- isValidYesNo ----
    @Test
    public void testIsValidYesNo() {
        assertTrue(InputValidator.isValidYesNo("y"));
        assertTrue(InputValidator.isValidYesNo(" YES "));
        assertTrue(InputValidator.isValidYesNo("n"));
        assertFalse(InputValidator.isValidYesNo("maybe"));
        assertFalse(InputValidator.isValidYesNo(""));
    }

    // ---- isIntInRange ----
    @Test
    public void testIsIntInRange() {
        assertTrue(InputValidator.isIntInRange("1", 1, 3));   // lower boundary
        assertTrue(InputValidator.isIntInRange("3", 1, 3));   // upper boundary
        assertFalse(InputValidator.isIntInRange("0", 1, 3));
        assertFalse(InputValidator.isIntInRange("4", 1, 3));
        assertFalse(InputValidator.isIntInRange("abc", 1, 3));
        assertFalse(InputValidator.isIntInRange(null, 1, 3));
    }

    // ---- prompt methods keep asking until valid ----
    @Test
    public void testGetValidNameRetriesUntilValid() {
        InputValidator v = validatorWithInput("\n123\n  Tolu  \n");
        assertEquals("Tolu", v.getValidName("Name: "));
    }

    @Test
    public void testGetUniqueNameRejectsTakenName() {
        InputValidator v = validatorWithInput("tolu\nImen\n");
        assertEquals("Imen", v.getUniqueName("Name: ", "Tolu"));
    }

    @Test
    public void testGetYesNo() {
        assertTrue(validatorWithInput("x\nyes\n").getYesNo("Again? "));
        assertFalse(validatorWithInput("N\n").getYesNo("Again? "));
    }

    @Test
    public void testGetIntInRange() {
        InputValidator v = validatorWithInput("9\nhi\n2\n");
        assertEquals(2, v.getIntInRange("Pick 1-3: ", 1, 3));
    }
}
