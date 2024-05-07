package bank_app;


// This class represents a demat account.
public class DematAccount extends Account {
    

    public DematAccount() {
        super();
        accountType = "Demat";
    }

    public double getWithdrawalLimit() {
        return 0.0f;
    }

    public int withdraw(double amount) {
        System.out.println("You cannot withdraw from a demat account.");
        return 1;
    }
}
