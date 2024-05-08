package bank_app;


// This class represents a currency.
// Might be abstract, but for now it's just a placeholder.
public class Currency {

    private String name;
    private String symbol;
    double exchangeRate;

    public Currency(String name, String symbol, double exchangeRate) {
        this.name = name;
        this.symbol = symbol;
        this.exchangeRate = exchangeRate;
    }

    public static double exchange(Currency from, Currency to, double amount) {
        return amount * to.exchangeRate / from.exchangeRate;
    }

    public String getName() {
        return name;
    }

    public String getSymbol() {
        return symbol;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSymbol(String symbol) {
        this.symbol = symbol;
    }
    
}
