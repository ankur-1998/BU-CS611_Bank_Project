package bank_app;


// This class will be used to represent a stock transaction.
public class StockTransaction extends Transaction {
    
    private String stockSymbol;
    private int quantity;
    
    public StockTransaction(String type, double amount, Date date, String description, String stockSymbol, int quantity) {
        super(type, amount, date, description);
        this.stockSymbol = stockSymbol;
        this.quantity = quantity;
    }
    
    public String getStockSymbol() {
        return stockSymbol;
    }
    
    public int getQuantity() {
        return quantity;
    }
    
    public void setStockSymbol(String stockSymbol) {
        this.stockSymbol = stockSymbol;
    }
    
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
    
    public String toString() {
        return super.toString() + ", Stock Symbol: " + stockSymbol + ", Quantity: " + quantity;
    }
    
}
