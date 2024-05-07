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

    public void addTransaction(Transaction transaction) {
        transactions.add(transaction);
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
    }

}
