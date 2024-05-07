package bank_app;

import java.util.List;


// This class represents a customer of the bank
public class Customer extends User {
    int customerId;
    CustomerData customerData;
    CheckingAccount checkingAccount;
    SavingAccount savingAccount;
    LoanAccount loanAccount;
    DematAccount dematAccount;
    List<Transaction> transactions;

    public Customer(CustomerData customerData, int customerId) {
        this.customerData = customerData;
        this.customerId = customerId;
        this.checkingAccount = new CheckingAccount();
        this.savingAccount = new SavingAccount();
        this.loanAccount = new LoanAccount();
        this.dematAccount = new DematAccount();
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
}
