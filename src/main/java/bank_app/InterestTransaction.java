package bank_app;

public class InterestTransaction extends Transaction {
    
    public InterestTransaction(double amount, String description, Date date, Account account) {
        super("Intrst_" + account.getAccountType(), amount, date, description);
    }
}
