package bank_app;

// This class represents a checking account.
public class CheckingAccount extends Account {

    public CheckingAccount() {
        super();
        accountType = "Checking";
    }
    
    public double getWithdrawalLimit() {
        return balance < 0.0f ? 0.0f : balance;
    }

    public int withdraw(double amount) {
        if (amount > getWithdrawalLimit()) {
            return 1;
        }
        balance -= amount;
        addTransaction("Withdraw", amount, "Cash Withdraw at ATM");
        return 0;
    }

}
