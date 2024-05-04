package model;

import java.util.Calendar;
import java.util.Date;

public class LoanAccount extends BankAccount {
    private double principal;
    private Date loanStartDate;
    private Date loanEndDate;
    private InterestStrategy interestStrategy;
    private int termYears;
    private double interestRate;

    public LoanAccount(String accountId, User accountHolder, double principal, double interestRate, int termYears) {
        super(accountId, -principal, "Loan", accountHolder);  // Negative balance representing the loan amount
        this.principal = principal;
        this.interestRate = interestRate;
        this.interestStrategy = new LoanInterestStrategy(interestRate); // Initialize the interest strategy with given rate
        this.loanStartDate = new Date();
        this.termYears = termYears;
        setLoanDuration(termYears);
    }

    // Set the loan duration and calculate the loan end date
    private void setLoanDuration(int termYears) {
        Calendar cal = Calendar.getInstance();
        cal.setTime(loanStartDate);
        cal.add(Calendar.YEAR, termYears);
        this.loanEndDate = cal.getTime();
    }

    // Apply interest to the loan balance
    public void applyInterest() {
        double interest = interestStrategy.calculateInterest(-getBalance(), termYears); // Calculate interest on the outstanding balance
        this.balance -= interest; // Increase the debt
        System.out.println("Interest applied: $" + interest + ". New loan balance: $" + getBalance());
    }

    // Make a repayment towards the loan
    public boolean makeRepayment(double amount) {
        if (amount <= 0) {
            System.out.println("Repayment amount must be positive.");
            return false;
        }
        this.balance += amount; // Reduce the debt
        System.out.println("Repayment of $" + amount + " made. New loan balance: $" + getBalance());
        return true;
    }

    // Getters and setters
    public double getPrincipal() {
        return principal;
    }

    public void setPrincipal(double principal) {
        this.principal = principal;
    }

    public Date getLoanStartDate() {
        return loanStartDate;
    }

    public Date getLoanEndDate() {
        return loanEndDate;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
    	this.interestRate = interestRate;
        this.interestStrategy = new LoanInterestStrategy(interestRate); // Update interest strategy
    }

    @Override
    public String toString() {
        return "LoanAccount{" +
               "accountId='" + getAccountId() + '\'' +
               ", principal=" + principal +
               ", balance=" + getBalance() +
               ", interestRate=" + getInterestRate() +
               ", loanStartDate=" + loanStartDate +
               ", loanEndDate=" + loanEndDate +
               '}';
    }
}
