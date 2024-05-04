package model;

import java.util.Date;

public class Transaction {
    private String transactionId;
    private String accountNumber;
    private double amount;
    private Date transactionDate;
    private String transactionType;  // Types might include "Deposit", "Withdrawal", "Transfer", etc.
    private String description;      // Optional description for the transaction

    public Transaction(String transactionId, String accountNumber, double amount, Date transactionDate, String transactionType, String description) {
        this.transactionId = transactionId;
        this.accountNumber = accountNumber;
        this.amount = amount;
        this.transactionDate = transactionDate;
        this.transactionType = transactionType;
        this.description = description;
    }

    // Getters and Setters
    public String getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public Date getTransactionDate() {
        return transactionDate;
    }

    public void setTransactionDate(Date transactionDate) {
        this.transactionDate = transactionDate;
    }

    public String getTransactionType() {
        return transactionType;
    }

    public void setTransactionType(String transactionType) {
        this.transactionType = transactionType;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public String toString() {
        return "Transaction{" +
               "transactionId='" + transactionId + '\'' +
               ", accountNumber='" + accountNumber + '\'' +
               ", amount=" + amount +
               ", transactionDate=" + transactionDate +
               ", transactionType='" + transactionType + '\'' +
               ", description='" + description + '\'' +
               '}';
    }
}
