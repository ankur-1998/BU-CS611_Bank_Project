package model;

import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class UIFormatter {
    private static final Locale DEFAULT_LOCALE = Locale.US; // Default to US locale, can be changed as needed

    // Method to format currency
    public static String formatCurrency(double amount) {
        NumberFormat currencyFormat = NumberFormat.getCurrencyInstance(DEFAULT_LOCALE);
        return currencyFormat.format(amount);
    }

    // Method to format dates
    public static String formatDate(Date date) {
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd", DEFAULT_LOCALE);
        return dateFormat.format(date);
    }

    // Method to format plain numbers
    public static String formatNumber(double number) {
        DecimalFormat numberFormat = new DecimalFormat("#,##0.00"); // Customize the pattern as needed
        return numberFormat.format(number);
    }

    // Method to format percentages
    public static String formatPercentage(double percentage) {
        NumberFormat percentFormat = NumberFormat.getPercentInstance(DEFAULT_LOCALE);
        percentFormat.setMinimumFractionDigits(2); // Ensuring that the percentage is formatted with two decimal places
        return percentFormat.format(percentage / 100.0); // Assuming input is 20 for 20%
    }
}
