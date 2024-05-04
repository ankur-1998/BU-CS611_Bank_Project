package model;

import java.util.Random;

public class APIGateway {
    // Example method to get currency conversion rate
    public double getCurrencyConversionRate(String fromCurrency, String toCurrency) {
        // Here you would normally make an HTTP request to a currency conversion API.
        // We'll simulate this with a dummy response for demonstration purposes.
        System.out.println("Fetching currency conversion rate from " + fromCurrency + " to " + toCurrency);
        
        // Dummy implementation for the example
        return simulateCurrencyConversionRate(fromCurrency, toCurrency);
    }

    // Example method to get stock price
    public double getStockPrice(String stockSymbol) {
        // Similarly, an actual call to a stock price API would go here.
        // Simulating with a dummy response.
        System.out.println("Fetching stock price for " + stockSymbol);
        
        // Dummy implementation for the example
        return simulateStockPrice(stockSymbol);
    }

    // Simulate fetching a currency conversion rate
    private double simulateCurrencyConversionRate(String fromCurrency, String toCurrency) {
        // Simulation logic can vary; this is just a placeholder.
        Random rand = new Random();
        double baseRate = rand.nextDouble() * 0.5 + 1; // Generate a random rate between 1.0 and 1.5
        return (fromCurrency.equals("USD") || toCurrency.equals("USD")) ? baseRate : baseRate * 0.9;
    }

    // Simulate fetching a stock price
    private double simulateStockPrice(String stockSymbol) {
        // Stock price simulation based on random values.
        Random rand = new Random();
        return 100.0 + rand.nextDouble() * 50.0; // Generate a price between 100.0 and 150.0
    }
}
