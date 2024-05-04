package model;

public class Currency {
    private String currencyCode;
    private double conversionRateToUSD; // Assuming USD as the base currency for simplicity

    public Currency(String currencyCode, double conversionRateToUSD) {
        this.currencyCode = currencyCode;
        this.conversionRateToUSD = conversionRateToUSD;
    }

    public String getCurrencyCode() {
        return currencyCode;
    }

    public void setCurrencyCode(String currencyCode) {
        this.currencyCode = currencyCode;
    }

    public double getConversionRateToUSD() {
        return conversionRateToUSD;
    }

    public void setConversionRateToUSD(double conversionRateToUSD) {
        this.conversionRateToUSD = conversionRateToUSD;
    }

    // Convert an amount from this currency to USD
    public double convertToUSD(double amount) {
        return amount * conversionRateToUSD;
    }

    // Convert an amount from USD to this currency
    public double convertFromUSD(double amount) {
        if (conversionRateToUSD == 0) {
            throw new IllegalArgumentException("Conversion rate to USD cannot be zero.");
        }
        return amount / conversionRateToUSD;
    }

    @Override
    public String toString() {
        return "Currency{" +
               "currencyCode='" + currencyCode + '\'' +
               ", conversionRateToUSD=" + conversionRateToUSD +
               '}';
    }
}

