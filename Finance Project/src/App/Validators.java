package App;

import Domain.Category;

import java.time.LocalDateTime;

public class Validators {

    /**
     * Validates a phone number.
     * Regex: \+?[1-9]\d{7,14}
     * Accepts:
     * - Numbers with optional '+' at the start
     * - Total length between 8 and 15 digits
     * - Must start with digits 1–9 (not 0)
     * Rejects:
     * - Numbers starting with 0
     * - Numbers shorter than 8 digits or longer than 15
     * - Any letters or special symbols
     */
    public static boolean isValidPhoneNumber(String str) {
        str = str.replaceAll("[\\s\\-()]", "");
        return str.matches("\\+?[1-9]\\d{7,14}");
    }

    /**
     * Validates a personal name.
     * <p>
     * Regex: [\p{L}]+(?:[\s'-][\p{L}]+)*
     * <p>
     * Accepts:
     * - Names made of letters only (supports all languages)
     * - Spaces, apostrophes, or hyphens between name parts
     * - Examples: "John", "Anne-Marie", "O’Connor", "محمد علي"
     * <p>
     * Rejects:
     * - Any digits (e.g., "John123")
     * - Underscores or other symbols (e.g., "John_Doe")
     * - Empty strings
     */
    public static boolean isValidName(String str) {
        return str.matches("\\p{L}+(?:[\\s'-]\\p{L}+)*");
    }

    /**
     * Validates an email address.
     * <p>
     * Regex: ^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$
     * <p>
     * Accepts:
     * - Standard email formats (letters, digits, dots, underscores, dashes before '@')
     * - A valid domain after '@'
     * - Examples: "user@example.com", "john.doe@mail.co"
     * <p>
     * Rejects:
     * - Missing '@' or domain (e.g., "user@", "@domain.com")
     * - Invalid symbols (e.g., "user!@mail.com")
     */
    public static boolean isValidEmail(String str) {
        return str.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$");
    }

    /**
     * Validates a password (simple check).
     * <p>
     * Regex: ^.{6,20}$
     * <p>
     * Accepts:
     * - Any characters
     * - Minimum length = 6
     * - Maximum length = 20
     * <p>
     * Rejects:
     * - Passwords shorter than 6 or longer than 20
     * <p>
     * (⚠ This is a very basic rule; no checks for special chars, digits, etc.)
     */
    public static boolean isValidPassword(String str) {
        return str.matches("^.{6,20}$");
    }

    /**
     * Amount: allow positive (income) or negative (expense), but not zero/NaN/Inf
     */
    public static boolean isValidAmount(double amount) {
        return !Double.isNaN(amount) && !Double.isInfinite(amount) && amount != 0.0;
    }

    /**
     * Accept enum name in any case, with spaces/underscores normalized
     */
    public static boolean isValidCategoryName(String category) {
        if (category == null || category.isBlank()) return false;
        try {
            toCategory(category);
            return true;
        } catch (IllegalArgumentException ex) {
            return false;
        }
    }

    /**
     * Normalize + parse a category string into the enum
     */
    public static Category toCategory(String category) {
        String normalized = category.trim().toUpperCase().replace(' ', '_');
        return Category.valueOf(normalized);
    }

    public static boolean isValidDate(LocalDateTime dt) {
        if (dt == null) return false;
        return !dt.isAfter(LocalDateTime.now().plusMinutes(5));
    }

    public static boolean isValidDescription(String desc) {
        if (desc.length() > 200) return false;
        // If you don't want commas in your CSV fields, keep this line:
        if (desc.contains(",")) return false;
        return true;
    }

    public static boolean isValidTransactionId(int id) {
        return id >= 0;
    }

    public static boolean isValidUserId(int userId) {
        return userId >= 0;
    }

}



