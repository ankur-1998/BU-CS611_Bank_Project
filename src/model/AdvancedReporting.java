package model;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class AdvancedReporting {
    private List<Transaction> transactions;

    public AdvancedReporting(List<Transaction> transactions) {
        this.transactions = transactions;
    }

    // Method to generate a report on customer transaction behavior
    public String generateCustomerBehaviorReport(String customerId) {
        List<Transaction> customerTransactions = transactions.stream()
                                                              .filter(t -> t.getAccountNumber().equals(customerId))
                                                              .collect(Collectors.toList());
        return formatCustomerBehaviorReport(customerId, customerTransactions);
    }

    // Method to generate a financial summary report
    public String generateFinancialSummary() {
        double totalTransactionsValue = transactions.stream()
                                                    .mapToDouble(Transaction::getAmount)
                                                    .sum();
        return formatFinancialSummary(totalTransactionsValue);
    }

    // Method to generate a risk assessment report
    public String generateRiskAssessmentReport() {
        long highValueTransactionsCount = transactions.stream()
                                                      .filter(t -> t.getAmount() > 10000)
                                                      .count();
        return formatRiskAssessmentReport(highValueTransactionsCount);
    }

    // Helper method to format the customer behavior report
    private String formatCustomerBehaviorReport(String customerId, List<Transaction> transactions) {
        DateFormat df = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
        StringBuilder report = new StringBuilder();
        report.append("Transaction Behavior Report for Customer ID: ").append(customerId).append("\n");
        transactions.forEach(t -> report.append("Date: ").append(df.format(t.getTransactionDate()))
                                        .append(", Type: ").append(t.getTransactionType())
                                        .append(", Amount: $").append(t.getAmount())
                                        .append("\n"));
        return report.toString();
    }

    // Helper method to format the financial summary report
    private String formatFinancialSummary(double totalTransactionsValue) {
        return "Financial Summary Report: Total Value of Transactions: $" + String.format("%.2f", totalTransactionsValue);
    }

    // Helper method to format the risk assessment report
    private String formatRiskAssessmentReport(long highValueTransactionsCount) {
        return "Risk Assessment Report: Number of High-Value Transactions: " + highValueTransactionsCount;
    }
}
