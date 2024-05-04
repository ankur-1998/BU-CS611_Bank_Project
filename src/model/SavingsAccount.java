package model;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;


public class SavingsAccount extends BankAccount {
    private double interestRate; // Annual interest rate
    private LocalDate lastInterestDate; // The last date interest was added
    private FeeStructure feeStructure;
    private InterestStrategy interestStrategy; // Strategy to calculate interest
    private int compoundingFrequency = 1; // anually

    public SavingsAccount(String accountId, double initialBalance, User accountHolder, double interestRate) {
        super(accountId, initialBalance, "Savings", accountHolder);
        this.interestRate = interestRate;
        this.lastInterestDate = LocalDate.now(); // Initialize to current date
        this.feeStructure = new FeeStructure("savings"); // Use default savings account fees
        this.interestStrategy = new SavingsInterestStrategy(interestRate, compoundingFrequency); // Initialize the interest strategy

        // Deduct the account opening fee from the initial balance
        if (initialBalance >= this.feeStructure.getAccountOpeningFee()) {
            this.balance -= this.feeStructure.getAccountOpeningFee(); // Apply opening fee
            System.out.println("Savings account opened with opening fee of $" + this.feeStructure.getAccountOpeningFee() + " deducted. Initial balance: $" + this.balance);
        } else {
            System.out.println("Insufficient funds to open account after deducting opening fee.");
        }
    }

    // Method to apply interest based on the interest strategy
    public void applyInterest() {
        LocalDate today = LocalDate.now();
        long monthsBetween = ChronoUnit.MONTHS.between(lastInterestDate, today);
        if (monthsBetween >= 1) { // Assuming interest is added monthly
            double interest = interestStrategy.calculateInterest(balance, 12);
            balance += interest;
            lastInterestDate = today; // Update the last interest date to today
            System.out.println("Interest applied: $" + interest + ". New balance: $" + balance);
        }
    }

    // Override deposit method to include transaction fees
    @Override
    public void deposit(double amount) {
        if (amount > feeStructure.getTransactionFee()) {
            super.deposit(amount - feeStructure.getTransactionFee());  // Deduct the transaction fee from the deposit amount
            System.out.println("Transaction fee of $" + feeStructure.getTransactionFee() + " applied to deposit.");
        } else {
            System.out.println("Deposit amount must be greater than the transaction fee of $" + feeStructure.getTransactionFee());
        }
    }

    // Override withdraw method to include transaction fees
    @Override
    public boolean withdraw(double amount) {
        double totalAmount = amount + feeStructure.getTransactionFee();
        if (totalAmount <= balance) {
            balance -= totalAmount;
            System.out.println("Withdrawal of $" + amount + " successful. Transaction fee of $" + feeStructure.getTransactionFee() + " was also deducted. Remaining balance: $" + balance);
            return true;
        }
        System.out.println("Withdrawal failed: Total amount including transaction fee exceeds balance.");
        return false;
    }
    
    // Savings to Savings
    public void transferToSavings(SavingsAccount destSavingsAccount, double amount) {
    	double totalAmount = amount + feeStructure.getTransactionFee();
    	if(totalAmount <= balance) {
    		this.balance -= totalAmount;
    		destSavingsAccount.deposit(amount);
    		System.out.println("Transferred $" + amount + " to " + destSavingsAccount.getAccountType() + " Account. Transaction fee of $" + feeStructure.getTransactionFee() + " applied.");
        } else {
            System.out.println("Transfer failed: Insufficient balance in Checking Account.");
        }
    }
    
    
    public void transferToChecking(CheckingAccount destCheckingAccount, double amount) {
    	double totalAmount = amount + feeStructure.getTransactionFee();
    	if(totalAmount <= balance) {
    		this.balance -= totalAmount;
    		destCheckingAccount.deposit(amount);
    		System.out.println("Transferred $" + amount + " to " + destCheckingAccount.getAccountType() + " Account. Transaction fee of $" + feeStructure.getTransactionFee() + " applied.");
        } else {
            System.out.println("Transfer failed: Insufficient balance in Checking Account.");
        }
    }

    // Getter for interest rate
    public double getInterestRate() {
        return interestRate;
    }

    // Setter for interest rate
    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
        this.interestStrategy = new SavingsInterestStrategy(interestRate, compoundingFrequency); // Update the strategy when interest rate changes
    }
    

    @Override
    public String toString() {
        return "SavingsAccount{" +
               "accountId='" + getAccountId() + '\'' +
               ", balance=" + getBalance() +
               ", interestRate=" + interestRate +
               ", lastInterestDate=" + lastInterestDate +
               ", feeStructure=" + feeStructure +
               '}';
    }

	public FeeStructure getFeeStructure() {
		// TODO Auto-generated method stub
		return this.feeStructure;
	}
}
