package bank_app;

public class InterestTransaction extends Transaction {
    
    public InterestTransaction(double amount, String description, Date date) {
        super("Interest", amount, date, description);
    }
}
