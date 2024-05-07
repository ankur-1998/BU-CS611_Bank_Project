package bank_app;


// This class represents a loan account.
public class LoanAccount extends Account {
    
    float interestRate = Constants.LOAN_ACCOUNT_INTEREST_RATE;

    public LoanAccount() {
        super();
        accountType = "Loan";
    }

    public void updateDate() {
        // Transaction transaction = new Transaction("Interest", balance * interestRate);
    }
}
