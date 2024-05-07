package bank_app;
import java.io.Serializable;

public class StockAsset implements Serializable {
    private Stock stock;
    private int quantity;

    public StockAsset(Stock stock, int quantity) {
        this.stock = stock;
        this.quantity = quantity;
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
