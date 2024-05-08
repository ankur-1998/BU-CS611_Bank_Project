package bank_app;

public class CurrencyFactory {
    
    public static Currency getCurrency(String currency) {
        if (currency == null) {
            return null;
        }
        if (currency.equalsIgnoreCase("USD")) {
            return new USD();
        } else if (currency.equalsIgnoreCase("INR")) {
            return new INR();
        } else if (currency.equalsIgnoreCase("EUR")) {
            return new EUR();
        }
        return null;
    }

    public static Currency[] getAllCurrencies() {
        return new Currency[] {new USD(), new INR(), new EUR()};
    }
}
