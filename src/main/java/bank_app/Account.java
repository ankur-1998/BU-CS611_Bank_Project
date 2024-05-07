package bank_app;

import java.util.*;

import java.io.Serializable;
// This is an abstract class that represents an account.
public abstract class Account implements Serializable, Withdrawable{
    protected double balance;
    protected int accountNumber;
    protected List<Transaction> transactions = new ArrayList<Transaction>();
    protected String accountType;

    public double getBalance() {
        return balance;
    }

    public List<Transaction> getTransactions() {
        return transactions;
    }

    Account() {
        balance = 0;
        accountNumber = Bank.getInstance().getAccountsMap().size() + 1;
    }

    public String getAccountType() {
        return accountType;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public void deposit(double amount) {
        balance += amount;
        DepositTransaction depositTransaction = new DepositTransaction(amount, "Cash Deposit at ATM", Date.getInstance());
        addTransaction(depositTransaction);
    }

    public void addTransaction(String type, double amount, String description) {
        Date date = Date.getInstance();
        Transaction transaction = new Transaction(type, amount, date, description);
        Bank.getInstance().addTransaction(transaction);
        transactions.add(transaction);
    }

    public <T extends Transaction> void addTransaction(T transaction) {
        Bank.getInstance().addTransaction(transaction);
        transactions.add(transaction);
    }
}
