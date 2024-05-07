package bank_app;
import java.io.Serializable;
// This class represents a collateral that can be used to secure a loan.
public class Collateral implements Serializable {
 
    private String type;
    private double value;

    public Collateral(String type, double value) {
        this.type = type;
        this.value = value;
    }

    public String getType() {
        return type;
    }

    public double getValue() {
        return value;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setValue(double value) {
        this.value = value;
    }

}
