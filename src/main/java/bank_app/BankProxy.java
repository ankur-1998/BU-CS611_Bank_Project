package bank_app;

public class BankProxy {
    // private Bank bank = Bank.getInstance();

    private static BankProxy instance = null;

    private BankProxy() {
        System.out.println("BankProxy created");
    }

    public static BankProxy getInstance() {
        if (instance == null) {
            instance = new BankProxy();
        }
        return instance;
    }
}
