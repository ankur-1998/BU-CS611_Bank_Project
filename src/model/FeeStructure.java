package model;

public class FeeStructure {
    private double accountOpeningFee;
    private double accountClosureFee;
    private double transactionFee;
    private double loanApplicationFee;

    // Default fees for different account types
    public static final double DEFAULT_CHECKING_OPENING_FEE = 25.0;
    public static final double DEFAULT_CHECKING_TRANSACTION_FEE = 0.5;
    public static final double DEFAULT_SAVINGS_OPENING_FEE = 15.0;
    public static final double DEFAULT_SAVINGS_TRANSACTION_FEE = 0.2;
    public static final double DEFAULT_SECURITIES_TRANSACTION_FEE = 7.5;

    // Constructor for custom fees
    public FeeStructure(double accountOpeningFee, double accountClosureFee, double transactionFee, double loanApplicationFee) {
        this.accountOpeningFee = accountOpeningFee;
        this.accountClosureFee = accountClosureFee;
        this.transactionFee = transactionFee;
        this.loanApplicationFee = loanApplicationFee;
    }

    // Constructor for default fees based on account type
    public FeeStructure(String accountType) {
        switch (accountType.toLowerCase()) {
            case "checking":
                this.accountOpeningFee = DEFAULT_CHECKING_OPENING_FEE;
                this.transactionFee = DEFAULT_CHECKING_TRANSACTION_FEE;
                break;
            case "savings":
                this.accountOpeningFee = DEFAULT_SAVINGS_OPENING_FEE;
                this.transactionFee = DEFAULT_SAVINGS_TRANSACTION_FEE;
                break;
            case "securities":
            	this.transactionFee = DEFAULT_SECURITIES_TRANSACTION_FEE;
            	break;
            default:
                // Set to zero or nominal fees if account type is unrecognized
                this.accountOpeningFee = 0;
                this.transactionFee = 0;
                break;
        }
        // Default values for other fees, adjust as necessary
        this.accountClosureFee = 0;
        this.loanApplicationFee = 0;
    }

    // Getters and setters
    public double getAccountOpeningFee() {
        return accountOpeningFee;
    }

    public void setAccountOpeningFee(double accountOpeningFee) {
        this.accountOpeningFee = accountOpeningFee;
    }

    public double getAccountClosureFee() {
        return accountClosureFee;
    }

    public void setAccountClosureFee(double accountClosureFee) {
        this.accountClosureFee = accountClosureFee;
    }

    public double getTransactionFee() {
        return transactionFee;
    }

    public void setTransactionFee(double transactionFee) {
        this.transactionFee = transactionFee;
    }

    public double getLoanApplicationFee() {
        return loanApplicationFee;
    }

    public void setLoanApplicationFee(double loanApplicationFee) {
        this.loanApplicationFee = loanApplicationFee;
    }

    @Override
    public String toString() {
        return "FeeStructure{" +
                "accountOpeningFee=" + accountOpeningFee +
                ", accountClosureFee=" + accountClosureFee +
                ", transactionFee=" + transactionFee +
                ", loanApplicationFee=" + loanApplicationFee +
                '}';
    }
}
