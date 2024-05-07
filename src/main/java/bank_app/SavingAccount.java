package bank_app;


// This class represents a saving account.
public class SavingAccount extends Account implements DateObserver {
    
    float interestRate = Constants.SAVING_ACCOUNT_INTEREST_RATE;

    SavingAccount() {
        super();
        accountType = "Saving";
    }

    public void updateDate() {
        // Transaction transaction = new Transaction("Interest", balance * interestRate);
        // TODO: Add transaction to transactions

        balance += balance * interestRate;
    }

}
