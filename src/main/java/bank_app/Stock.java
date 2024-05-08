package bank_app;
import java.io.Serializable;

// This class will be used to represent a stock.
public class Stock implements Serializable, DateObserver {

    private String symbol;
    private double price;

    public Stock(String symbol, double price) {
        this.symbol = symbol;
        this.price = price;
    }

    public void updateDate() {
        // Change stock price randomly with std deviation of 0.1
        price += price * 0.1 * 2 * (Math.random() - 0.5);
    }

    public String getSymbol() {
        return symbol;
    }

    public double getPrice() {
        return price;
    }

    public void setSymbol(String symbol) {
        this.symbol = symbol;
    }

    public void setPrice(double price) {
        this.price = price;
    }
    
}
