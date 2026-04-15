package util;

public class InputValidator {

    public static void validateReadings(int prev, int curr) {
        if (prev > curr) {
            throw new IllegalArgumentException(
                "Previous reading cannot be greater than current reading"
            );
        }
    }
}