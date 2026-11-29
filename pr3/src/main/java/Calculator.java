// Калькулятор з базовими арифметичними операціями. 
// Кожен метод приймає два параметри типу double та повертає результат.

public class Calculator {

    public double add(double a, double b) throws InvalidInputException {
        validate(a, b);
        return checkResult(a + b);
    }

    public double subtract(double a, double b) throws InvalidInputException {
        validate(a, b);
        return checkResult(a - b);
    }

    public double multiply(double a, double b) throws InvalidInputException {
        validate(a, b);
        return checkResult(a * b);
    }

    public double divide(double a, double b) throws InvalidInputException {
        validate(a, b);
        if (b == 0) {
            throw new ArithmeticException("Ділення на нуль неможливе");
        }
        return checkResult(a / b);
    }

    public double squareRoot(double a) throws InvalidInputException {
        validate(a);
        if (a < 0) {
            throw new InvalidInputException(
                    "Квадратний корінь з від'ємного числа (" + a + ") не визначений");
        }
        return Math.sqrt(a);
    }

    private void validate(double... values) throws InvalidInputException {
        for (double v : values) {
            if (Double.isNaN(v) || Double.isInfinite(v)) {
                throw new InvalidInputException("Некоректне числове значення: " + v);
            }
        }
    }

    private double checkResult(double result) {
        if (Double.isInfinite(result)) {
            throw new ArithmeticException("Переповнення: результат виходить за межі типу double");
        }
        return result;
    }
}
