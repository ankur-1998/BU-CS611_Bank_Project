package bank_app;
 import java.util.*;

// This class represents a demat account.
public class DematAccount extends Account {
    
    private HashMap<String, StockAsset> stockAssets;

    public DematAccount() {
        super();
        accountType = "Demat";
        stockAssets = new HashMap<String, StockAsset>();
    }

    public double getWithdrawalLimit() {
        return balance < 0.0f ? 0.0f : balance;
    }

    public int withdraw(double amount) {
        if (amount > getWithdrawalLimit()) {
            return 1;
        }
        balance -= amount;
        WithdrawTransaction withdrawTransaction = new WithdrawTransaction(amount, "Cash Withdraw at ATM", CurDate.getInstance());
        addTransaction(withdrawTransaction);
        return 0;
    }

    public int deductStockCost(double amount) {
        balance -= amount;
        return 0;
    }

    public int addStockCost(double amount) {
        balance += amount;
        return 0;
    }

    public StockAsset getStockAssets(String stockSymbol) {
        StockAsset stockAsset = stockAssets.get(stockSymbol);
        return stockAsset;
    }

    public void addStockAsset(StockAsset stockAsset) {
        StockAsset existingStockAsset = stockAssets.get(stockAsset.getStockSymbol());
        if (existingStockAsset != null) {
            existingStockAsset.setQuantity(existingStockAsset.getQuantity() + stockAsset.getQuantity());
        } else {
            stockAssets.put(stockAsset.getStockSymbol(), stockAsset);
        }
        String stockSymbol = stockAsset.getStock().getSymbol();
        int stockQuantity = stockAsset.getQuantity();
        double stockPrice = stockAsset.getStock().getPrice();
        double transactionAmount = stockQuantity * stockPrice;
        StockTransaction stockTransaction = new StockTransaction("Buy Stock", transactionAmount, CurDate.getInstance(), "Bought " + stockQuantity + " shares of " + stockSymbol, stockSymbol, stockQuantity);
        addTransaction(stockTransaction);
    }

    public void removeStockAsset(StockAsset stockAsset) {
        StockAsset existingStockAsset = stockAssets.get(stockAsset.getStockSymbol());
        System.out.println("Selling stock asset: " + stockAsset.getStockSymbol());
        if (existingStockAsset != null) {
            existingStockAsset.setQuantity(existingStockAsset.getQuantity() - stockAsset.getQuantity());
            if (existingStockAsset.getQuantity() == 0) {
                stockAssets.remove(stockAsset.getStockSymbol());
            }
            String stockSymbol = stockAsset.getStock().getSymbol();
            int stockQuantity = stockAsset.getQuantity();
            double stockPrice = stockAsset.getStock().getPrice();
            double transactionAmount = stockQuantity * stockPrice;
            StockTransaction stockTransaction = new StockTransaction("Sell Stock", transactionAmount, CurDate.getInstance(), "Sold " + stockQuantity + " shares of " + stockSymbol, stockSymbol, stockQuantity);
            addTransaction(stockTransaction);
        }
    }

    public HashMap<String, StockAsset> getStockAssets() {
        return stockAssets;
    }


}
