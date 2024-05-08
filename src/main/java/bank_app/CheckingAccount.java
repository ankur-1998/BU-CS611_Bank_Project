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
        WithdrawTransaction withdrawTransaction = new WithdrawTransaction(amount, "Cash Withdraw at ATM", CurDate.getInstance());
        addTransaction(withdrawTransaction);
        return 0;
    }

}
