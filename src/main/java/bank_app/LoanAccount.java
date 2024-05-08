package bank_app;

// This class represents a loan account.
public class LoanAccount extends Account implements DateObserver {
    
    double interestRate = Constants.LOAN_ACCOUNT_INTEREST_RATE;
    double loanAmount;

    public LoanAccount(double amount) {
        super();
        accountType = "Loan";
        balance = amount;
        loanAmount = amount;
        CurDate.getInstance().addObserver(this);
    }

    public double getLoanAmount() {
        return loanAmount;
    }

    public void updateDate() {
        double difference = loanAmount - balance;
        if (difference > 0.0f){
            double interest = difference * interestRate;
            InterestTransaction interestTransaction = new InterestTransaction(interest, "Interest", CurDate.getInstance(), this);
            addTransaction(interestTransaction);
            balance -= interest;
        }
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

    public double getWithdrawalLimit() {
        return balance < 0.0f ? 0.0f : balance;
    }

    @Override
    public void deposit(double amount) {
        balance += amount;
        DepositTransaction depositTransaction = new DepositTransaction(amount, "Cash Deposit at ATM", CurDate.getInstance());
        addTransaction(depositTransaction);
    }
}
