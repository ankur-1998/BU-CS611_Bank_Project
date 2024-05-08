package bank_app;


// This class represents a saving account.
public class SavingAccount extends Account implements DateObserver {
    
    private double interestRate = Constants.SAVING_ACCOUNT_INTEREST_RATE;

    private boolean hasDematAccount;

    SavingAccount() {
        super();
        accountType = "Saving";
        CurDate.getInstance().addObserver(this);
    }

    public void updateDate() {
        if (balance > 0.0f){
            InterestTransaction interestTransaction = new InterestTransaction(balance * interestRate, "Interest", CurDate.getInstance(), this);
            addTransaction(interestTransaction);
            balance += balance * interestRate;
        }
    }

    public double getWithdrawalLimit() {
        if (hasDematAccount) {
            double value = balance - Constants.MIN_BALANCE_FOR_DEMAT_TRANS;
            return value < 0.0f ? 0.0f : value;
        } else {
            return balance < 0.0f ? 0.0f : balance;
        }
    } 

    public int withdraw(double amount) {
        if (amount > getWithdrawalLimit()) {
            return 1;
        }
        balance -= amount;
        WithdrawTransaction withdrawTransaction = new WithdrawTransaction(amount, "Cash Withdrawal at ATM", CurDate.getInstance());
        addTransaction(withdrawTransaction);
        return 0;
    }

    public void setHasDematAccount(boolean hasDematAccount) {
        this.hasDematAccount = hasDematAccount;
    }
}
