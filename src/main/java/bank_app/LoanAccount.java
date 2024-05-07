package bank_app;

// This class represents a loan account.
public class LoanAccount extends Account {
    
    double interestRate = Constants.LOAN_ACCOUNT_INTEREST_RATE;

    public LoanAccount(double amount) {
        super();
        accountType = "Loan";
        balance = amount;
    }

    public void updateDate() {
        // Transaction transaction = new Transaction("Interest", balance * interestRate);
    }

    public int withdraw(double amount) {
        // balance += amount;
        System.out.println("You cannot withdraw from a loan account.");
        return 1;
    }

    public double getWithdrawalLimit() {
        return 0.0f;
    }
}
