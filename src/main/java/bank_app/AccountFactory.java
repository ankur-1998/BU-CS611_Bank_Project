package bank_app;


// This is an abstract factory class that creates accounts.
public class AccountFactory {

    public int canOpenAccount(String accountType, Customer customer) {
        // 0: can open account, 1: account already exists, 2: Conditions not met, 3: Invalid account type

        if (accountType.equals("Checking")) {
            return customer.getCheckingAccount() == null ? 0 : 1;
        } else if (accountType.equals("Saving")) {
            return customer.getSavingAccount() == null ? 0 : 1;
        } else if (accountType.equals("Loan")) {
            if (customer.getLoanAccount() != null) {
                return 1;
            }
            if (customer.getCollateral() == null) {
                return 2;
            }
            return 0;
        } else if (accountType.equals("Demat")) {
            if (customer.getDematAccount() != null) {
                return 1;
            }
            if (customer.getSavingAccount() == null) {
                return 2;
            }
            if (customer.getSavingAccount().getBalance() < Constants.MIN_BALANCE_FOR_DEMAT_OPEN) {
                return 2;
            }
            return 0;
        } else {
            return 3;
        } 
    }

    public int createAccount(String accountType, Customer customer) {
        
        int canOpen = canOpenAccount(accountType, customer);
        Account account = null;

        if (canOpen == 0) {
            if (accountType.equals("Checking")) {
                CheckingAccount checkingAccount = new CheckingAccount();
                customer.setCheckingAccount(checkingAccount);
                account = checkingAccount;
            } else if (accountType.equals("Saving")) {
                SavingAccount savingAccount = new SavingAccount();
                customer.setSavingAccount(savingAccount);
                account = savingAccount;
            } else if (accountType.equals("Loan")) {
                LoanAccount loanAccount = new LoanAccount();
                customer.setLoanAccount(loanAccount);
                account = loanAccount;
            } else if (accountType.equals("Demat")) {
                DematAccount dematAccount = new DematAccount();
                customer.setDematAccount(dematAccount);
                account = dematAccount;
            }
            Bank bank = Bank.getInstance();
            bank.addAccount(account, account.getAccountNumber());
        }        
        return canOpen;

    }

    
}
