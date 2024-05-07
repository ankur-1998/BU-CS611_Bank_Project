package bank_app;

// This is the main class that will be used to run the bank.java
public final class Main {
    public static void main(String[] args) {
        BankController bankController = BankController.getInstance();
        bankController.startBank();
    }
}