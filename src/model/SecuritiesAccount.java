package model;

import java.util.HashMap;
import java.util.Map;

public class SecuritiesAccount extends BankAccount {
    private Map<String, Integer> securities; // Holds the symbol and quantity of each security
    private double portfolioValue; // Total value of all holdings
    private FeeStructure feeStructure;

    public SecuritiesAccount(String accountId, double initialBalance, User accountHolder, FeeStructure feeStructure) {
        super(accountId, initialBalance, "Securities", accountHolder);
        this.securities = new HashMap<>();
        this.portfolioValue = 0.0;
        this.feeStructure = new FeeStructure("securities"); // Initialize the fee structure specific for securities account
    }

    // Method to add funds from savings account
    public void transferFromSavings(SavingsAccount sourceSavingsAccount, double amount) {
    	double totalAmount = amount + sourceSavingsAccount.getFeeStructure().getTransactionFee();
    	if(totalAmount <= sourceSavingsAccount.balance) {
    		sourceSavingsAccount.withdraw(amount);
            this.deposit(amount);  // No fee applied here since it's an internal transfer
            System.out.println("Transferred $" + amount + " from Savings Account to Securities Account.");
        } else {
            System.out.println("Transfer failed: Insufficient funds in Savings Account.");
        }
    }

    // Buy securities in the account
    public void buySecurities(String symbol, int quantity, double pricePerUnit) {
        double transactionCost = quantity * pricePerUnit;
        if (this.balance >= transactionCost) {
            securities.put(symbol, securities.getOrDefault(symbol, 0) + quantity);
            this.balance -= transactionCost;
            updatePortfolioValue(); // Updates portfolio value after purchase
            System.out.println("Purchased " + quantity + " of " + symbol + " for $" + transactionCost);
        } else {
            System.out.println("Purchase failed: Insufficient funds.");
        }
    }

    // Sell securities in the account
    public void sellSecurities(String symbol, int quantity, double pricePerUnit) {
        if (securities.containsKey(symbol) && securities.get(symbol) >= quantity) {
            securities.put(symbol, securities.get(symbol) - quantity);
            double transactionRevenue = quantity * pricePerUnit;
            this.balance += transactionRevenue;
            updatePortfolioValue(); // Updates portfolio value after sale
            System.out.println("Sold " + quantity + " of " + symbol + " for $" + transactionRevenue);
        } else {
            System.out.println("Sale failed: Insufficient securities.");
        }
    }

    // Method to transfer money back to savings account
    public void transferToSavings(SavingsAccount savingsAccount, double amount) {
        double fee = feeStructure.getTransactionFee();
        if (this.balance >= amount + fee) {
            this.balance -= (amount + fee);
            savingsAccount.deposit(amount);
            System.out.println("Transferred $" + amount + " to Savings Account from Securities Account. Transaction fee of $" + fee + " applied.");
        } else {
            System.out.println("Transfer failed: Insufficient balance in Securities Account.");
        }
    }

    // Updates the portfolio value based on current securities and their market prices
    private void updatePortfolioValue() {
        double newValue = 0.0;
        for (Map.Entry<String, Integer> entry : securities.entrySet()) {
            String symbol = entry.getKey();
            int quantity = entry.getValue();
            double marketPrice = getMarketPrice(symbol);
            newValue += marketPrice * quantity;
        }
        this.portfolioValue = newValue;
    }

    // Placeholder for getting the market price of a security
    private double getMarketPrice(String symbol) {
        // This should be replaced by actual market data retrieval logic
        return 100.00; // Dummy value for example purposes
    }

    @Override
    public String toString() {
        return "SecuritiesAccount{" +
               "accountId='" + getAccountId() + '\'' +
               ", balance=" + getBalance() +
               ", securities=" + securities +
               ", portfolioValue=" + portfolioValue +
               '}';
    }
}
