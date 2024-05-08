package bank_app;

public class AccountOpenFee extends Fee {

    String AccountType;

    public AccountOpenFee(Account account) {
        // Check what type of account it is and set the fee accordingly
        this.AccountType = account.getAccountType();
        if (AccountType.equals("Checking")) {
            super.fee = Constants.CURRENT_ACCOUNT_OPEN_FEE;
            super.description = "Current Account Open Fee";
        } else if (AccountType.equals("Saving")) {
            super.fee = Constants.SAVING_ACCOUNT_OPEN_FEE;
            super.description = "Saving Account Open Fee";
        } else if (AccountType.equals("Demat")) {
            super.fee = Constants.DEMAT_ACCOUNT_OPEN_FEE;
            super.description = "Demat Account Open Fee";
        } else if (AccountType.equals("Loan")) {
            super.fee = Constants.LOAN_ACCOUNT_OPEN_FEE;
            super.description = "Loan Account Open Fee";
        }   
    }

    @Override
    public String getType() {
        return "FEE_ACC_OPEN_" + AccountType;
    }
    
}
