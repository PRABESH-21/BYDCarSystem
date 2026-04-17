
package com.byd.util;

import java.util.regex.Pattern;

/**
 * ValidationUtil - Reusable input validation helpers.
 * Centralises all validation logic to reduce redundancy (OOP principle).
 */
public class ValidationUtil {

    // Regex patterns
    private static final Pattern EMAIL_PATTERN =
            Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");

    private static final Pattern PHONE_PATTERN =
            Pattern.compile("^[0-9]{7,15}$");

    private static final Pattern NAME_PATTERN =
            Pattern.compile("^[A-Za-z ]{2,100}$");

    // Strong password: min 8 chars, 1 uppercase, 1 digit, 1 special char
    private static final Pattern PASSWORD_PATTERN =
            Pattern.compile("^(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{8,}$");

    private ValidationUtil() {}

    /** Validates that the value is not null or blank. */
    public static boolean isNotEmpty(String value) {
        return value != null && !value.trim().isEmpty();
    }

    /** Validates an email address format. */
    public static boolean isValidEmail(String email) {
        return isNotEmpty(email) && EMAIL_PATTERN.matcher(email.trim()).matches();
    }

    /** Validates a phone number (digits only, 7-15 chars). */
    public static boolean isValidPhone(String phone) {
        return isNotEmpty(phone) && PHONE_PATTERN.matcher(phone.trim()).matches();
    }

    /**
     * Validates a full name (letters and spaces only).
     * Returns an error message if invalid, or null if valid.
     */
    public static String validateFullName(String name) {
        if (!isNotEmpty(name)) return "Full name is required.";
        if (!NAME_PATTERN.matcher(name.trim()).matches())
            return "Full name must contain letters only (no numbers or special characters).";
        return null;
    }

    /** Validates password strength. */
    public static boolean isStrongPassword(String password) {
        return isNotEmpty(password) && PASSWORD_PATTERN.matcher(password).matches();
    }

    /** Sanitises a string to prevent XSS (basic HTML escaping). */
    public static String sanitise(String input) {
        if (input == null) return "";
        return input.trim()
                    .replace("&",  "&amp;")
                    .replace("<",  "&lt;")
                    .replace(">",  "&gt;")
                    .replace("\"", "&quot;")
                    .replace("'",  "&#x27;");
    }

    /** Returns true if the string is a valid positive integer. */
    public static boolean isPositiveInt(String value) {
        try {
            return isNotEmpty(value) && Integer.parseInt(value.trim()) > 0;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}
