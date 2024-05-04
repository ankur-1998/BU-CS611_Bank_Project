package model;

public class LoanInterestStrategy implements InterestStrategy {
    private double annualInterestRate;

    public LoanInterestStrategy(double annualInterestRate) {
        this.annualInterestRate = annualInterestRate;
    }

    @Override
    public double calculateInterest(double loanAmount, int years) {
        // Simple interest formula: Interest = P * r * t
        double interest = loanAmount * (annualInterestRate / 100) * years;
        return interest; // Return the interest amount for the given time period
    }

}
