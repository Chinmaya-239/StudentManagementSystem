package com.sms.util;

import java.util.regex.Pattern;

/**
 * Reusable, stateless validation helpers used by the Controller/View layers
 * before any data is sent to the database — keeps invalid input from ever
 * reaching the SQL layer.
 */
public final class ValidationUtil {

    private static final Pattern EMAIL_PATTERN =
            Pattern.compile("^[\\w.+-]+@[\\w-]+\\.[a-zA-Z]{2,}$");

    private ValidationUtil() {
    }

    public static boolean isNullOrBlank(String value) {
        return value == null || value.trim().isEmpty();
    }

    public static boolean isValidEmail(String email) {
        return !isNullOrBlank(email) && EMAIL_PATTERN.matcher(email).matches();
    }

    public static boolean isValidAge(int age) {
        return age > 0 && age < 120;
    }

    public static boolean isValidMarks(double marks) {
        return marks >= 0 && marks <= 100;
    }

    public static boolean isPositiveId(int id) {
        return id > 0;
    }

    /**
     * Parses a string to int, returning a sentinel (-1) instead of throwing,
     * so the View layer can re-prompt the user instead of crashing.
     */
    public static int parseIntSafe(String value) {
        try {
            return Integer.parseInt(value.trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    public static double parseDoubleSafe(String value) {
        try {
            return Double.parseDouble(value.trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}
