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
        DepositTransaction depositTransaction = new DepositTransaction(amount, "Cash Deposit at ATM", CurDate.getInstance());
        addTransaction(depositTransaction);
    }

    public void addTransaction(String type, double amount, String description) {
        Date date = CurDate.getInstance();
        Transaction transaction = new Transaction(type, amount, date, description);
        Bank.getInstance().addTransaction(transaction);
        transactions.add(transaction);
    }

    public <T extends Transaction> void addTransaction(T transaction) {
        Bank.getInstance().addTransaction(transaction);
        transactions.add(transaction);
    }

    public double transferToAccount(double amount, Account toAccount) {
        if (amount > getWithdrawalLimit()) {
            return 0;
        }
        else {
            balance -= amount;
            TransferTransaction transferTransaction = new TransferTransaction(amount, "Transfer debit " + toAccount.getAccountNumber(), CurDate.getInstance(), Integer.toString(accountNumber), Integer.toString(toAccount.getAccountNumber()), "Out");
            addTransaction(transferTransaction);
            return amount;
        }
    }

    public void transferFromAccount(double amount, Account fromAccount) {
        balance += amount;
        TransferTransaction transferTransaction = new TransferTransaction(amount, "Transfer credit " + fromAccount.getAccountNumber(), CurDate.getInstance(), Integer.toString(fromAccount.getAccountNumber()), Integer.toString(accountNumber), "In");
        addTransaction(transferTransaction);
    }

    public void chargeFee(Fee fee) {
        balance -= fee.getFee();
        FeeTransaction feeTransaction = new FeeTransaction(fee, CurDate.getInstance());
        addTransaction(feeTransaction);        
    }
    
}
