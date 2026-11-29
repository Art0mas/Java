import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class CalculatorTest {

    private static final double DELTA = 1e-9;
    private Calculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new Calculator();
    }

    @Test
    void addReturnsSum() throws InvalidInputException {
        assertEquals(7.5, calculator.add(3.5, 4.0), DELTA);
    }

    @Test
    void subtractReturnsDifference() throws InvalidInputException {
        assertEquals(-2.0, calculator.subtract(3.0, 5.0), DELTA);
    }

    @Test
    void multiplyReturnsProduct() throws InvalidInputException {
        assertEquals(-12.0, calculator.multiply(3.0, -4.0), DELTA);
    }

    @Test
    void divideReturnsQuotient() throws InvalidInputException {
        assertEquals(2.5, calculator.divide(5.0, 2.0), DELTA);
    }

    @Test
    void divideByZeroThrowsArithmeticException() {
        ArithmeticException ex = assertThrows(ArithmeticException.class,
                () -> calculator.divide(10.0, 0.0));
        assertTrue(ex.getMessage().contains("нуль"));
    }

    @Test
    void divideByNegativeZeroThrowsArithmeticException() {
        assertThrows(ArithmeticException.class, () -> calculator.divide(1.0, -0.0));
    }

    @Test
    void divideZeroByZeroThrowsArithmeticException() {
        assertThrows(ArithmeticException.class, () -> calculator.divide(0.0, 0.0));
    }

    @Test
    void nanInputThrowsInvalidInputException() {
        assertThrows(InvalidInputException.class, () -> calculator.add(Double.NaN, 1.0));
        assertThrows(InvalidInputException.class, () -> calculator.subtract(1.0, Double.NaN));
    }

    @Test
    void infinityInputThrowsInvalidInputException() {
        assertThrows(InvalidInputException.class,
                () -> calculator.multiply(Double.POSITIVE_INFINITY, 2.0));
        assertThrows(InvalidInputException.class,
                () -> calculator.divide(1.0, Double.NEGATIVE_INFINITY));
    }

    @Test
    void squareRootOfNegativeThrowsInvalidInputException() {
        InvalidInputException ex = assertThrows(InvalidInputException.class,
                () -> calculator.squareRoot(-4.0));
        assertTrue(ex.getMessage().contains("від'ємного"));
    }

    @Test
    void squareRootOfNonNegativeWorks() throws InvalidInputException {
        assertEquals(3.0, calculator.squareRoot(9.0), DELTA);
        assertEquals(0.0, calculator.squareRoot(0.0), DELTA);
    }

    @Test
    void overflowThrowsArithmeticException() {
        assertThrows(ArithmeticException.class,
                () -> calculator.multiply(Double.MAX_VALUE, 2.0));
    }
}
