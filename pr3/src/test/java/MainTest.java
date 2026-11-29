import static org.junit.jupiter.api.Assertions.*;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;
import org.junit.jupiter.api.Test;

class MainTest {

    private String run(String input) {
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        PrintStream out = new PrintStream(buffer, true, StandardCharsets.UTF_8);
        Scanner scanner = new Scanner(input);
        Main.processRequest(scanner, new Calculator(), out);
        return buffer.toString(StandardCharsets.UTF_8);
    }

    @Test
    void successfulOperationPrintsResultAndFinally() {
        String output = run("6\n3\n/\n");
        assertTrue(output.contains("Результат: 2.0"));
        assertTrue(output.contains("Обробку запиту завершено."));
    }

    @Test
    void divisionByZeroPrintsFriendlyMessageAndFinally() {
        String output = run("10\n0\n/\n");
        assertTrue(output.contains("Помилка обчислення"));
        assertTrue(output.contains("Ділення на нуль"));
        assertTrue(output.contains("Обробку запиту завершено."));
    }

    @Test
    void textInsteadOfNumberPrintsFriendlyMessageAndFinally() {
        String output = run("abc\n");
        assertTrue(output.contains("Некоректні вхідні дані"));
        assertTrue(output.contains("Обробку запиту завершено."));
    }

    @Test
    void negativeSquareRootPrintsCustomExceptionMessage() {
        String output = run("-9\n0\nsqrt\n");
        assertTrue(output.contains("Некоректні вхідні дані"));
        assertTrue(output.contains("від'ємного"));
        assertTrue(output.contains("Обробку запиту завершено."));
    }

    @Test
    void unknownOperationThrowsInvalidInputException() {
        assertThrows(InvalidInputException.class,
                () -> Main.calculate(new Calculator(), 1, 2, "%"));
    }

    @Test
    void interruptedInputPrintsMessageAndFinally() {
        String output = run("5\n"); 
        assertTrue(output.contains("введення перервано"));
        assertTrue(output.contains("Обробку запиту завершено."));
    }
}
