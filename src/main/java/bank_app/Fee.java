package bank_app;

import java.io.Serializable;

// This class represents a fee that can be charged to an account.
public abstract class Fee implements Serializable {
    protected double fee;
    protected String description;
    protected String type;
    
    public double getFee() {
        return fee;
    }
    
    public String getDescription() {
        return description;
    }

    public String getType() {
        return type;
    }
}