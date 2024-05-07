package bank_app;
 import java.util.*;

// This class represents a demat account.
public class DematAccount extends Account {
    
    private List<StockAsset> stockAssets;

    public DematAccount() {
        super();
        accountType = "Demat";
        stockAssets = new ArrayList<StockAsset>();
    }

    public double getWithdrawalLimit() {
        return 0.0f;
    }

    public int withdraw(double amount) {
        System.out.println("You cannot withdraw from a demat account.");
        return 1;
    }
}
