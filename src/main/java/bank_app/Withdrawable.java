package bank_app;


// This interface will be used to represent an object that can be withdrawn from.
public interface Withdrawable {

    public double getWithdrawalLimit();
    public int withdraw(double amount);
}
