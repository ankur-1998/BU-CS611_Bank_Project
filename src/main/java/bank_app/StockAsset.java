package bank_app;
import java.io.Serializable;

public class StockAsset implements Serializable, Prototype<StockAsset> {
    private Stock stock;
    private double cost;
    private int quantity;
    private double profit;

    public StockAsset(Stock stock, int quantity) {
        this.stock = stock;
        this.quantity = quantity;
        this.cost = 0;
        this.profit = 0;
    }

    public StockAsset(Stock stock, int quantity, double cost) {
        this.stock = stock;
        this.quantity = quantity;
        this.cost = cost;
        this.profit = 0;
    }

    public StockAsset(Stock stock, int quantity, double cost, double profit) {
        this.stock = stock;
        this.quantity = quantity;
        this.cost = cost;
        this.profit = profit;
    }

    public StockAsset clone(StockAsset stockAsset) {
        StockAsset stockAssetOut = new StockAsset(stockAsset.stock, stockAsset.quantity, stockAsset.cost);
        return stockAssetOut;
    }

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    public double getProfit() {
        return profit;
    }

    public void setProfit(double profit) {
        this.profit = profit;
    }

    public Stock getStock() {
        return stock;
    }

    public String getStockSymbol() {
        return stock.getSymbol();
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}
