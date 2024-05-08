package bank_app;

public class TransferTransaction extends Transaction {
    
    private String fromAccount;
    private String toAccount;
    
    public TransferTransaction(double amount, String description, Date date, String fromAccount, String toAccount, String type) {
        super(("Transfer " + type), amount, date, description);
        this.fromAccount = fromAccount;
        this.toAccount = toAccount;
    }
    
    public String getFromAccount() {
        return fromAccount;
    }
    
    public String getToAccount() {
        return toAccount;
    }
    
    public void setFromAccount(String fromAccount) {
        this.fromAccount = fromAccount;
    }
    
    public void setToAccount(String toAccount) {
        this.toAccount = toAccount;
    }
    
}
