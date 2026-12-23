package io.github.ratnakumar16.labs.core;

public final class StringAndExceptionLabs {
    public static class InvalidFormatException extends RuntimeException {
        public InvalidFormatException(String message) { super(message); }
    }

    public static String normalizeWhitespace(String input) {
        if (input == null || input.isBlank()) throw new InvalidFormatException("Input text must not be blank");
        return input.trim().replaceAll("\\s+", " ");
    }

    public static boolean isPalindrome(String input) {
        if (input == null) throw new InvalidFormatException("Input must not be null");
        String cleaned = input.replaceAll("[^A-Za-z0-9]", "").toLowerCase();
        return cleaned.contentEquals(new StringBuilder(cleaned).reverse());
    }
}
