import java.io.PrintStream;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Calculator calculator = new Calculator();
        try (Scanner scanner = new Scanner(System.in)) {
            boolean again = true;
            while (again) {
                processRequest(scanner, calculator, System.out);
                System.out.print("Виконати ще одну операцію? (y/n): ");
                again = scanner.hasNextLine() && scanner.nextLine().trim().equalsIgnoreCase
                    ("y");
            }
        }
        System.out.println("Роботу програми завершено.");
    }

    static void processRequest(Scanner scanner, Calculator calculator, PrintStream out) {
        try {
            out.print("Введіть перше число: ");
            double a = InputParser.parseNumber(scanner.nextLine());

            out.print("Введіть друге число: ");
            double b = InputParser.parseNumber(scanner.nextLine());

            out.print("Введіть операцію (+, -, *, /, sqrt — корінь з першого числа): ");
            String operation = scanner.nextLine().trim();

            double result = calculate(calculator, a, b, operation);
            out.println("Результат: " + result);
        } catch (ArithmeticException e) {
            out.println("Помилка обчислення: " + e.getMessage());
        } catch (InvalidInputException e) {
            out.println("Некоректні вхідні дані: " + e.getMessage());
        } catch (NoSuchElementException e) {
            out.println("Помилка: введення перервано, дані відсутні");
        } finally {
            out.println("Обробку запиту завершено.");
        }
    }

    static double calculate(Calculator calculator, double a, double b, String operation)
            throws InvalidInputException {
        switch (operation) {
            case "+":
                return calculator.add(a, b);
            case "-":
                return calculator.subtract(a, b);
            case "*":
                return calculator.multiply(a, b);
            case "/":
                return calculator.divide(a, b);
            case "sqrt":
                return calculator.squareRoot(a);
            default:
                throw new InvalidInputException("Невідома операція: \"" + operation + "\"");
        }
    }
}
