package bank_app;


// This class will be used to represent interest.
public class Interest implements DateObserver{
    private double interestRate;
    private String date;

    // This method will be used to update the date.
    // TODO: Implement this method.
    public void updateDate() {
        
    }
    
    public Interest(double interestRate) {
        this.interestRate = interestRate;
    }
    
    public double getInterestRate() {
        return interestRate;
    }
    
    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }
    
    public String getDate() {
        return date;
    }
}
