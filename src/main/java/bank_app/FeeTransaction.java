package bank_app;

public class FeeTransaction extends Transaction {
    
    private Fee fee;
    
    public FeeTransaction(Fee fee, Date date) {
        super("Fee_" + fee.getType(), fee.getFee(), date, fee.getDescription());
        this.fee = fee;
    }
    
    public Fee getFee() {
        return fee;
    }
    
    public void setFee(Fee fee) {
        this.fee = fee;
    }
    
}
