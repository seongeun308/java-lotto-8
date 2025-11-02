package lotto;

public class InputParser {
    
    public int parseAmountPaid(String input) {
        validateNotBlank(input);

        int amountPaid = parseNumber(input);
        validatePositive(amountPaid);

        return amountPaid;
    }

    private void validatePositive(int num) {
        if (num < 0) {
            throw new IllegalArgumentException();
        }
    }

    private int parseNumber(String input) {
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException();
        }
    }

    private void validateNotBlank(String input) {
        if (input == null || input.isBlank()) {
            throw new IllegalArgumentException();
        }
    }
}
