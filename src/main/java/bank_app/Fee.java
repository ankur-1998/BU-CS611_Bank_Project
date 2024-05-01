package bank_app;


// This class represents a fee that can be charged to an account.
public class Fee {
    private double fee;
    private String description;
    
    public Fee(double fee, String description) {
        this.fee = fee;
        this.description = description;
    }
    
    public double getFee() {
        return fee;
    }
    
    public String getDescription() {
        return description;
    }
}