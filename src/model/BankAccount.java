package model;

public abstract class BankAccount {
    private String accountId;
    protected double balance;
    private String accountType; // e.g., "Checking", "Savings", "Loan", "Securities"
    protected User accountHolder; // Reference to the User object

    public BankAccount(String accountId, double initialBalance, String accountType, User accountHolder) {
        this.balance = initialBalance;
        this.accountHolder = accountHolder;
        setAccountType(accountType); // Set account type and then initialize accountId with prefix
        setAccountId(accountId); // Set account ID with type-specific prefix
    }

    // Method to update account ID with prefix based on account type
    private void updateAccountIdPrefix() {
        String prefix = "";
        switch (accountType.toLowerCase()) {
            case "checking":
                prefix = "chk";
                break;
            case "savings":
                prefix = "sav";
                break;
            case "loan":
                prefix = "ln";
                break;
            case "securities":
                prefix = "sec";
                break;
            default:
                prefix = "unk"; // Unknown type
                break;
        }
        this.accountId = prefix + accountId.substring(3); // Assumes original accountId has at least 3 characters
    }

    // Deposit money into the account
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited $" + amount + ". New balance is $" + balance);
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    // Withdraw money from the account
    public boolean withdraw(double amount) {
        if (amount <= balance && amount > 0) {
            balance -= amount;
            System.out.println("Withdrew $" + amount + ". Remaining balance is $" + balance);
            return true;
        } else {
            System.out.println("Insufficient funds or invalid amount.");
            return false;
        }
    }

    // Getters and setters
    public String getAccountId() {
        return accountId;
    }

    public void setAccountId(String accountId) {
        this.accountId = accountId;
        updateAccountIdPrefix(); // Update the prefix when setting the account ID
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public String getAccountType() {
        return accountType;
    }

    public void setAccountType(String accountType) {
        this.accountType = accountType;
        updateAccountIdPrefix(); // Ensure the account ID prefix is updated whenever account type changes
    }

    public User getAccountHolder() {
        return accountHolder;
    }

    public void setAccountHolder(User accountHolder) {
        this.accountHolder = accountHolder;
    }

    @Override
    public String toString() {
        return "BankAccount{" +
               "accountId='" + accountId + '\'' +
               ", balance=" + balance +
               ", accountType='" + accountType + '\'' +
               ", accountHolder=" + accountHolder.getName() +  // Assuming User has a getName method
               '}';
    }

}
