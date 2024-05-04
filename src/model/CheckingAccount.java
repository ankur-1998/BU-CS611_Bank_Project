package model;

public class CheckingAccount extends BankAccount {
    private double overdraftLimit;
    private FeeStructure feeStructure;

    public CheckingAccount(String accountId, double initialBalance, User accountHolder, double overdraftLimit) {
        super(accountId, initialBalance, "Checking", accountHolder);
        this.feeStructure = new FeeStructure("checking");  // Initialize with default checking account fees
        this.overdraftLimit = overdraftLimit;

        // Deduct the account opening fee from the initial balance upon account creation
        if (initialBalance >= this.feeStructure.getAccountOpeningFee()) {
            this.balance -= this.feeStructure.getAccountOpeningFee();  // Apply opening fee
            System.out.println("Account opened with opening fee of $" + this.feeStructure.getAccountOpeningFee() + " deducted. Initial balance: $" + this.balance);
        } else {
            System.out.println("Insufficient funds to open account after deducting opening fee.");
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

    // Override withdraw method to include transaction fees and handle overdraft
    @Override
    public boolean withdraw(double amount) {
        double totalAmount = amount + feeStructure.getTransactionFee();
        if (amount <= 0) {
            System.out.println("Withdrawal failed: Amount must be greater than zero.");
            return false;
        }
        if (totalAmount <= balance + overdraftLimit) {
            balance -= totalAmount;
            System.out.println("Withdrawal of $" + amount + " successful. Transaction fee of $" + feeStructure.getTransactionFee() + " was also deducted. Remaining balance: $" + balance);
            return true;
        }
        System.out.println("Withdrawal failed: Total amount including transaction fee exceeds balance and overdraft limit.");
        return false;
    }
    
    // Checking to Checking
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
    
    // Checking to Savings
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

    // Getter and setter for overdraft limit
    public double getOverdraftLimit() {
        return overdraftLimit;
    }

    public void setOverdraftLimit(double overdraftLimit) {
        this.overdraftLimit = overdraftLimit;
    }

    // Getter for fee structure
    public FeeStructure getFeeStructure() {
        return feeStructure;
    }

    @Override
    public String toString() {
        return "CheckingAccount{" +
               "accountId='" + getAccountId() + '\'' +
               ", balance=" + getBalance() +
               ", overdraftLimit=" + overdraftLimit +
               ", feeStructure=" + feeStructure +
               '}';
    }
}
