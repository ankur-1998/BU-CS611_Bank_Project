package bank_app;

public interface Loanable {
    public double getLoanLimit();
    public int getLoan(double amount);
}
