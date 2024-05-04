package model;

import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;

public class FraudDetectionSystem {
    private List<Transaction> transactions;

    public FraudDetectionSystem() {
        this.transactions = new ArrayList<>();
    }

    // Analyze a single transaction for potential fraud
    public boolean analyzeTransaction(Transaction transaction) {
        // Log transaction for history and analysis
        transactions.add(transaction);

        // Example of simple fraud detection rules
        if (isHighValueTransaction(transaction)) {
            System.out.println("High-value transaction flagged for review: $" + transaction.getAmount());
            return true; // Flag as potentially fraudulent
        }

        if (isRapidSuccessionTransactions(transaction)) {
            System.out.println("Multiple rapid transactions flagged for review from account: " + transaction.getAccountNumber());
            return true; // Flag as potentially fraudulent
        }

        if (isHighRiskGeography(transaction)) {
            System.out.println("Transaction to high-risk geography flagged for review: " + transaction.getAccountNumber());
            return true; // Flag as potentially fraudulent
        }

        return false; // No fraud detected
    }

    // Define what constitutes a high-value transaction
    private boolean isHighValueTransaction(Transaction transaction) {
        double threshold = 10000; // Example threshold
        return transaction.getAmount() > threshold;
    }

    // Check for rapid succession of transactions
    private boolean isRapidSuccessionTransactions(Transaction transaction) {
        long timeLimit = 600000; // 10 minutes in milliseconds
        long currentTime = transaction.getTransactionDate().getTime();

        // Filter and count transactions within the last 10 minutes
        long count = transactions.stream()
                                 .filter(t -> t.getAccountNumber().equals(transaction.getAccountNumber()))
                                 .filter(t -> currentTime - t.getTransactionDate().getTime() < timeLimit)
                                 .count();
        return count > 5; // More than 5 transactions in 10 minutes is suspicious
    }

    // Check for transactions to high-risk geographies
    private boolean isHighRiskGeography(Transaction transaction) {
        // List of high-risk countries could be based on latest financial fraud reports
        List<String> highRiskCountries = Arrays.asList("HighRiskCountry1", "HighRiskCountry2");
        return highRiskCountries.contains(transaction.getDescription()); // Assuming description contains country info
    }
}
