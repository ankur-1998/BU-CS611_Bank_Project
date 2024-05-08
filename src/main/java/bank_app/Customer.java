package bank_app;

import java.util.List;
import java.io.Serializable;


// This class represents a customer of the bank
public class Customer extends User implements Serializable, Loanable {
    int customerId;
    CustomerData customerData;
    CheckingAccount checkingAccount;
    SavingAccount savingAccount;
    LoanAccount loanAccount;
    DematAccount dematAccount;
    List<Transaction> transactions;
    Collateral collateral;

    public Customer(CustomerData customerData, int customerId) {
        this.customerData = customerData;
        this.customerId = customerId;
    }

    public CustomerData getCustomerData(){
        return customerData;
    }

    public int getCustomerId() {
        return customerId;
    }

    public CheckingAccount getCheckingAccount() {
        return checkingAccount;
    }

    public SavingAccount getSavingAccount() {
        return savingAccount;
    }

    public LoanAccount getLoanAccount() {
        return loanAccount;
    }

    public DematAccount getDematAccount() {
        return dematAccount;
    }

    public List<Transaction> getTransactions() {
        return transactions;
    }

    public Collateral getCollateral() {
        return collateral;
    }

    public void setCheckingAccount(CheckingAccount checkingAccount) {
        this.checkingAccount = checkingAccount;
    }

    public void setSavingAccount(SavingAccount savingAccount) {
        this.savingAccount = savingAccount;
    }

    public void setLoanAccount(LoanAccount loanAccount) {
        this.loanAccount = loanAccount;
    }

    public void setDematAccount(DematAccount dematAccount) {
        this.dematAccount = dematAccount;
    }

    public void setCollateral(Collateral collateral) {
        this.collateral = collateral;
    }

    public double getLoanLimit() {
        return Constants.LOAN_TO_COLLATERAL_RATIO * collateral.getValue();
    }

    public double getLoanInterestRate() {
        return Constants.LOAN_ACCOUNT_INTEREST_RATE;
    }

    public int getLoan(double amount) {
        if (amount > getLoanLimit()) {
            return 1;
        }
        if (loanAccount != null) {
            return 2;
        }
        LoanAccount loanAccount = new LoanAccount(amount);
        setLoanAccount(loanAccount);
        AccountOpenFee accountOpenFee = new AccountOpenFee(loanAccount);
        Bank bank = Bank.getInstance();
        bank.addAccount(loanAccount, loanAccount.getAccountNumber());
        loanAccount.chargeFee(accountOpenFee);
        return 0;
    }
}
