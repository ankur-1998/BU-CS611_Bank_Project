package model;

public class SavingsInterestStrategy implements InterestStrategy {
	private double annualInterestRate;
    private int compoundingFrequency;

    public SavingsInterestStrategy(double annualInterestRate, int compoundingFrequency) {
        this.annualInterestRate = annualInterestRate;
        this.compoundingFrequency = compoundingFrequency; 
        // Compound Frequency
        // 1 for annual
        // 2 for semi-annual
        // 4 for quarterly
        // 12 for monthly
        // 365 for daily
    }

    @Override
    public double calculateInterest(double accountBalance, int years) {
        // Calculate the compound interest using the formula:
        // A = P * (1 + r/n)^(nt)
        // Where:
        // P = principal amount (initial balance)
        // r = annual interest rate (decimal)
        // n = number of times interest applied per time period
        // t = time period in years (assuming 1 year for simplicity)
        double periodicRate = annualInterestRate / compoundingFrequency / 100;
        double compoundedAmount = accountBalance * Math.pow((1 + periodicRate), compoundingFrequency * years);
        return  compoundedAmount - accountBalance;
    }
}

