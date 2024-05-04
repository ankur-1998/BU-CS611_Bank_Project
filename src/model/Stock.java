package model;

public class Stock {
    private String symbol;
    private String companyName;
    private double currentPrice;
    private double openPrice; // Price at the start of the trading day
    private double highPrice; // Highest price of the day
    private double lowPrice;  // Lowest price of the day

    public Stock(String symbol, String companyName, double currentPrice) {
        this.symbol = symbol;
        this.companyName = companyName;
        this.currentPrice = currentPrice;
        this.openPrice = currentPrice; // Assuming the initial price is the opening price
        this.highPrice = currentPrice;
        this.lowPrice = currentPrice;
    }

    // Update the stock price and adjust high and low prices
    public void updatePrice(double newPrice) {
        if (newPrice > this.highPrice) {
            this.highPrice = newPrice;
        }
        if (newPrice < this.lowPrice) {
            this.lowPrice = newPrice;
        }
        this.currentPrice = newPrice;
    }

    // Getters and Setters
    public String getSymbol() {
        return symbol;
    }

    public void setSymbol(String symbol) {
        this.symbol = symbol;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public double getCurrentPrice() {
        return currentPrice;
    }

    public void setCurrentPrice(double currentPrice) {
        updatePrice(currentPrice);
    }

    public double getOpenPrice() {
        return openPrice;
    }

    public double getHighPrice() {
        return highPrice;
    }

    public double getLowPrice() {
        return lowPrice;
    }

    @Override
    public String toString() {
        return "Stock{" +
               "symbol='" + symbol + '\'' +
               ", companyName='" + companyName + '\'' +
               ", currentPrice=" + currentPrice +
               ", openPrice=" + openPrice +
               ", highPrice=" + highPrice +
               ", lowPrice=" + lowPrice +
               '}';
    }
}
