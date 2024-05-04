package model;

//public class Report {
//    public String generateFinancialSummary() {
//        // Implementation for financial summaries
//        return "Financial Summary: All accounts show a positive balance.";
//    }
//
//    public String generateCustomerReport(String customerId) {
//        // Implementation for detailed customer reports
//        return "Report for customer ID: " + customerId;
//    }
//
//    public String generateStockTransactionReport() {
//        // Implementation for stock transaction reports
//        return "Stock Transaction Report: Recent stock transactions listed here.";
//    }
//}
//
import java.util.List;
import java.util.stream.Collectors;

public class Report {

    private List<Transaction> transactions;

    public Report(List<Transaction> transactions) {
        this.transactions = transactions;
    }

    // Generate a report on all transactions
    public String generateTransactionReport() {
        StringBuilder report = new StringBuilder();
        report.append("Transaction Report:\n");
        transactions.forEach(t -> report.append(String.format("Transaction ID: %s, Type: %s, Amount: $%.2f, Date: %s\n",
                                                            t.getTransactionId(), t.getTransactionType(), t.getAmount(), t.getTransactionDate())));
        return report.toString();
    }

    // Generate a report on customer activity
    public String generateCustomerActivityReport(String customerId) {
        List<Transaction> customerTransactions = transactions.stream()
                                                              .filter(t -> t.getAccountNumber().equals(customerId))
                                                              .collect(Collectors.toList());
        StringBuilder report = new StringBuilder();
        report.append("Customer Activity Report for ID: " + customerId + "\n");
        customerTransactions.forEach(t -> report.append(String.format("Transaction ID: %s, Type: %s, Amount: $%.2f, Date: %s\n",
                                                                     t.getTransactionId(), t.getTransactionType(), t.getAmount(), t.getTransactionDate())));
        return report.toString();
    }

    // Generate a financial summary report
    public String generateFinancialSummary() {
        double totalIncome = transactions.stream()
                                         .filter(t -> t.getTransactionType().equals("Deposit"))
                                         .mapToDouble(Transaction::getAmount)
                                         .sum();
        double totalExpenses = transactions.stream()
                                           .filter(t -> t.getTransactionType().equals("Withdrawal"))
                                           .mapToDouble(Transaction::getAmount)
                                           .sum();
        return String.format("Financial Summary:\nTotal Income: $%.2f\nTotal Expenses: $%.2f\nNet Flow: $%.2f",
                             totalIncome, totalExpenses, totalIncome - totalExpenses);
    }

    // Generate a risk assessment report
    public String generateRiskAssessmentReport() {
        long highValueTransactionsCount = transactions.stream()
                                                      .filter(t -> t.getAmount() > 10000)
                                                      .count();
        return "Risk Assessment Report:\nHigh-Value Transactions Count: " + highValueTransactionsCount;
    }
}
