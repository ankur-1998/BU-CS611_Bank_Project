package bank_app;


// This class will be used to represent a deposit transaction.
// This will be implemented using Strategy Pattern.
public class DepositTransaction extends Transaction {
    
    public DepositTransaction(double amount, String description, Date date) {
        super("Deposit", amount, date, description);
    }
    
}
