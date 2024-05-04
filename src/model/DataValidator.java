package model;

public class DataValidator {

    // Validate email format using a simple regex
    public static boolean validateEmail(String email) {
        String emailRegex = "^[a-zA-Z0-9_+&*-]+(?:\\.[a-zA-Z0-9_+&*-]+)*@(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,7}$";
        return email != null && email.matches(emailRegex);
    }

    // Validate that the amount is non-negative and not excessively large
    public static boolean validateAmount(double amount) {
        return amount >= 0 && amount <= 1_000_000_000; // Arbitrary cap at one billion
    }

    // Validate phone numbers (assumes US format, can be adapted for international formats)
    public static boolean validatePhoneNumber(String phoneNumber) {
        String phoneRegex = "^\\+?1? ?\\(?\\d{3}\\)? ?-?\\d{3} ?-?\\d{4}$";
        return phoneNumber != null && phoneNumber.matches(phoneRegex);
    }

    // Validate that strings are not empty and meet optional length requirements
    public static boolean validateString(String str, int minLength, int maxLength) {
        if (str == null || str.isEmpty()) return false;
        int len = str.length();
        return len >= minLength && len <= maxLength;
    }

    // Validate a date string (example for a simple YYYY-MM-DD format)
    public static boolean validateDate(String date) {
        String dateRegex = "^\\d{4}-\\d{2}-\\d{2}$";
        return date != null && date.matches(dateRegex);
    }
}
