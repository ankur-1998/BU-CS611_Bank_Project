package bank_app;


// This class will be used to represent a withdraw transaction.
public class WithdrawTransaction extends Transaction {
    
    public WithdrawTransaction(double amount, String description, Date date) {
        super("Withdraw", amount, date, description);
    }
    
}
