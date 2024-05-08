package bank_app;
 import java.util.*;

// This class represents a demat account.
public class DematAccount extends Account {
    
    private HashMap<String, StockAsset> unrealisedStockAssets;
    private HashMap<String, StockAsset> realisedStockAssets;


    public DematAccount() {
        super();
        accountType = "Demat";
        unrealisedStockAssets = new HashMap<String, StockAsset>();
        realisedStockAssets = new HashMap<String, StockAsset>();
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
        StockAsset stockAsset = unrealisedStockAssets.get(stockSymbol);
        return stockAsset;
    }

    public void addStockAsset(StockAsset stockAsset) {
        
        StockAsset existingStockAsset = unrealisedStockAssets.get(stockAsset.getStockSymbol());
        double cost = stockAsset.getStock().getPrice() * stockAsset.getQuantity();
        if (existingStockAsset != null) {
            double currentCost = existingStockAsset.getCost();
            existingStockAsset.setQuantity(existingStockAsset.getQuantity() + stockAsset.getQuantity());
            existingStockAsset.setCost(currentCost + cost);
        } else {
            stockAsset.setCost(cost);
            unrealisedStockAssets.put(stockAsset.getStockSymbol(), stockAsset);
        }

        // Create a transaction for the stock purchase
        String stockSymbol = stockAsset.getStock().getSymbol();
        int stockQuantity = stockAsset.getQuantity();
        double stockPrice = stockAsset.getStock().getPrice();
        double transactionAmount = stockQuantity * stockPrice;
        StockTransaction stockTransaction = new StockTransaction("Buy Stock", transactionAmount, CurDate.getInstance(), "Bought " + stockQuantity + " shares of " + stockSymbol, stockSymbol, stockQuantity);
        addTransaction(stockTransaction);
    }

    public void removeStockAsset(StockAsset stockAsset) {
        System.out.println("Selling stock asset: " + stockAsset.getStockSymbol());
        
        
        StockAsset existingStockAsset = unrealisedStockAssets.get(stockAsset.getStockSymbol());
        
        if (existingStockAsset != null) {
            int changeQuantity = stockAsset.getQuantity();
            double changeCost = stockAsset.getStock().getPrice() * changeQuantity;
            double changeProfit = changeCost - stockAsset.getCost();

            StockAsset realisedStockAsset = realisedStockAssets.get(stockAsset.getStockSymbol());

            if (realisedStockAsset != null) {
                realisedStockAsset.setQuantity(realisedStockAsset.getQuantity() + changeQuantity);
                realisedStockAsset.setCost(realisedStockAsset.getCost() + changeCost);
                realisedStockAsset.setProfit(realisedStockAsset.getProfit() + changeProfit);
            } else {
                stockAsset.setCost(changeCost);
                stockAsset.setProfit(changeProfit);
                realisedStockAssets.put(stockAsset.getStockSymbol(), stockAsset);
            }

            existingStockAsset.setQuantity(existingStockAsset.getQuantity() - stockAsset.getQuantity());
            existingStockAsset.setCost(existingStockAsset.getCost() - changeCost);
            
            if (existingStockAsset.getQuantity() == 0) {
                unrealisedStockAssets.remove(stockAsset.getStockSymbol());
            }

            // Create a transaction for the stock sale
            String stockSymbol = stockAsset.getStock().getSymbol();
            int stockQuantity = stockAsset.getQuantity();
            double stockPrice = stockAsset.getStock().getPrice();
            double transactionAmount = stockQuantity * stockPrice;
            StockTransaction stockTransaction = new StockTransaction("Sell Stock", transactionAmount, CurDate.getInstance(), "Sold " + stockQuantity + " shares of " + stockSymbol, stockSymbol, stockQuantity);
            addTransaction(stockTransaction);
        }
    }

    public HashMap<String, StockAsset> getUnrealisedStockAssets() {
        return unrealisedStockAssets;
    }

    public HashMap<String, StockAsset> getRealisedStockAssets() {
        return realisedStockAssets;
    }


}
