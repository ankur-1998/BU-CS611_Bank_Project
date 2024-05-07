package bank_app;

import java.io.Serializable;

// This class will be used to represent a transaction.
public class Transaction implements Serializable {

    private String type;
    private double amount;
    private String date;
    private String description;

    public Transaction(String type, double amount, String date, String description) {
        this.type = type;
        this.amount = amount;
        this.date = date;
        this.description = description;
    }

    public String getType() {
        return type;
    }

    public double getAmount() {
        return amount;
    }

    public String getDate() {
        return date;
    }

    public String getDescription() {
        return description;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String toString() {
        return date + " : " + type + ", Amount: " + amount;
    }
    
}
