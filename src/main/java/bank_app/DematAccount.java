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
        return 0.0f;
    }

    public int withdraw(double amount) {
        System.out.println("You cannot withdraw from a demat account.");
        return 1;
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
        StockTransaction stockTransaction = new StockTransaction("Buy Stock", transactionAmount, Date.getInstance(), "Bought " + stockQuantity + " shares of " + stockSymbol, stockSymbol, stockQuantity);
        addTransaction(stockTransaction);
    }

    public void removeStockAsset(StockAsset stockAsset) {
        StockAsset existingStockAsset = stockAssets.get(stockAsset.getStockSymbol());
        if (existingStockAsset != null) {
            existingStockAsset.setQuantity(existingStockAsset.getQuantity() - stockAsset.getQuantity());
            if (existingStockAsset.getQuantity() == 0) {
                stockAssets.remove(stockAsset.getStockSymbol());
            }
            String stockSymbol = stockAsset.getStock().getSymbol();
            int stockQuantity = stockAsset.getQuantity();
            double stockPrice = stockAsset.getStock().getPrice();
            double transactionAmount = stockQuantity * stockPrice;
            StockTransaction stockTransaction = new StockTransaction("Sell Stock", transactionAmount, Date.getInstance(), "Sold " + stockQuantity + " shares of " + stockSymbol, stockSymbol, stockQuantity);
            addTransaction(stockTransaction);
        }
    }

    public HashMap<String, StockAsset> getStockAssets() {
        return stockAssets;
    }


}
