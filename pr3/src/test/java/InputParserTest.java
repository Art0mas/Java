import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class InputParserTest {

    @Test
    void parsesIntegerAndDecimal() throws InvalidInputException {
        assertEquals(5.0, InputParser.parseNumber("5"), 1e-9);
        assertEquals(-2.75, InputParser.parseNumber(" -2.75 "), 1e-9);
    }

    @Test
    void acceptsCommaAsDecimalSeparator() throws InvalidInputException {
        assertEquals(3.14, InputParser.parseNumber("3,14"), 1e-9);
    }

    @Test
    void textInsteadOfNumberThrowsInvalidInputException() {
        InvalidInputException ex = assertThrows(InvalidInputException.class,
                () -> InputParser.parseNumber("abc"));
        assertTrue(ex.getMessage().contains("abc"));
        assertInstanceOf(NumberFormatException.class, ex.getCause());
    }

    @Test
    void mixedTextThrowsInvalidInputException() {
        assertThrows(InvalidInputException.class, () -> InputParser.parseNumber("12abc"));
        assertThrows(InvalidInputException.class, () -> InputParser.parseNumber("1.2.3"));
    }

    @Test
    void emptyOrNullThrowsInvalidInputException() {
        assertThrows(InvalidInputException.class, () -> InputParser.parseNumber(""));
        assertThrows(InvalidInputException.class, () -> InputParser.parseNumber("   "));
        assertThrows(InvalidInputException.class, () -> InputParser.parseNumber(null));
    }

    @Test
    void nanAndInfinityAreRejected() {
        assertThrows(InvalidInputException.class, () -> InputParser.parseNumber("NaN"));
        assertThrows(InvalidInputException.class, () -> InputParser.parseNumber("Infinity"));
        assertThrows(InvalidInputException.class, () -> InputParser.parseNumber("-Infinity"));
    }
}
