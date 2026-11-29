// Перетворення рядка, введеного користувачем, у число.

public final class InputParser {

    private InputParser() {
    }

    public static double parseNumber(String text) throws InvalidInputException {
        if (text == null || text.trim().isEmpty()) {
            throw new InvalidInputException("Порожнє значення: введіть число");
        }
        String normalized = text.trim().replace(',', '.');
        double value;
        try {
            value = Double.parseDouble(normalized);
        } catch (NumberFormatException e) {
            throw new InvalidInputException("\"" + text.trim() + "\" не є числом", e);
        }
        
        if (Double.isNaN(value) || Double.isInfinite(value)) {
            throw new InvalidInputException("\"" + text.trim() + "\" не є допустимим числом");
        }
        return value;
    }
}
