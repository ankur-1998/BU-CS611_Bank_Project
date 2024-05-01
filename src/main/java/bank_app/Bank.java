package bank_app;

// This is a singleton class that represents a bank.
public class Bank {
    
    // Singleton constructor
    private static Bank instance = null;

    private Bank() {
    }

    public static Bank getInstance() {
        if (instance == null) {
            instance = new Bank();
        }
        return instance;
    }
}
