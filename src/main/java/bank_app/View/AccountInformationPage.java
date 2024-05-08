package bank_app.view;

import bank_app.*;

import javax.swing.*;
import java.awt.*;

import java.util.List;

public class AccountInformationPage extends ATMPage {
 
    private Account account;

    private BankController bankController = BankController.getInstance();

    public AccountInformationPage(Account account) {
        this.account = account;
        String accountType = account.getAccountType();

        if(accountType.equals("Checking") || accountType.equals("Saving")){
            simpleAccountView();
        } else if(accountType.equals("Loan")){
            loanAccountView();
        } else if(accountType.equals("Demat")){
            dematAccountView();
        }
    }

    private void simpleAccountView(){
        String accountType = account.getAccountType();

        System.out.println("Account Type: " + accountType + " view created");

        super.setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(5, 4, 5, 4);

        int row = 0;

        gbc.gridx = 0;
        gbc.gridy = row;
        super.add(new JLabel(accountType + " Account"), gbc);

        gbc.gridx = 0;
        gbc.gridy = ++row;
        super.add(new JLabel("Account Number: " + this.account.getAccountNumber()), gbc);

        gbc.gridx = 0;
        gbc.gridy = ++row;
        super.add(new JLabel("Avaiable Balance: " + account.getBalance()), gbc);

        gbc.gridx = 0;
        gbc.gridy = ++row;
        super.add(new JLabel("Withdrawable Balance: " + account.getWithdrawalLimit()), gbc);

        // Deposit Button
        gbc.gridx = 0;
        gbc.gridy = ++row;
        JButton depositButton = new JButton("Deposit");
        depositButton.addActionListener(e -> {
            bankController.openDepositPage(account);
        });
        super.add(depositButton, gbc);

        
        double withdrawLimit = account.getWithdrawalLimit();
        gbc.gridx = 0;
        gbc.gridy = ++row;
        super.add(new JLabel("Withdrawal Limit: " + withdrawLimit), gbc);

        // Withdraw Button
        gbc.gridx = 0;
        gbc.gridy = ++row;
        JButton withdrawButton = new JButton("Withdraw");
        withdrawButton.addActionListener(e -> {
            bankController.openWithdrawPage(account);
        });
        if (withdrawLimit <= 0) {
            withdrawButton.setEnabled(false);
        }
        super.add(withdrawButton, gbc);

        // Transfer Button
        gbc.gridx = 0;
        gbc.gridy = ++row;
        JButton transferButton = new JButton("Transfer");
        transferButton.addActionListener(e -> {
            bankController.openTransferPage(account);
        });
        if (withdrawLimit <= 0) {
            transferButton.setEnabled(false);
        }
        super.add(transferButton, gbc);

        // Back Button
        gbc.gridx = 0;
        gbc.gridy = ++row;
        JButton backButton = new JButton("Back");
        backButton.addActionListener(e -> {
            bankController.openCustomerOverviewPage();
        });
        super.add(backButton, gbc);

        List<Transaction> transactions = account.getTransactions();
        JLabel transactionLabel = new JLabel("Transactions: ");
        gbc.gridx = 1;
        gbc.gridy = 0;
        super.add(transactionLabel, gbc);
        JLabel[] transactionLabels = new JLabel[transactions.size()];
        for(int i = 0; i < transactions.size(); i++){
            Transaction transaction = transactions.get(i);
            transactionLabels[i] = new JLabel(transaction.toString());
            gbc.gridx = 1;
            gbc.gridy = i+1;
            super.add(transactionLabels[i], gbc);
        }
    }

    private void loanAccountView(){
        String accountType = account.getAccountType();
        Customer customer = BankController.getInstance().getCurrentCustomer();
        Collateral collateral = customer.getCollateral();

        System.out.println("Account Type: " + accountType + " view created");

        super.setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(5, 4, 5, 4);

        int row = 0;

        gbc.gridx = 0;
        gbc.gridy = row;
        super.add(new JLabel(accountType + " Account"), gbc);

        gbc.gridx = 0;
        gbc.gridy = ++row;
        super.add(new JLabel("Account Number: " + this.account.getAccountNumber()), gbc);

        gbc.gridx = 0;
        gbc.gridy = ++row;
        super.add(new JLabel("Loan Account Balance: " + account.getBalance()), gbc);

        gbc.gridx = 0;
        gbc.gridy = ++row;
        super.add(new JLabel("Loan Amount: " + ((LoanAccount)account).getLoanAmount()), gbc);

        gbc.gridx = 0;
        gbc.gridy = ++row;
        super.add(new JLabel("Interest Rate: " + Constants.LOAN_ACCOUNT_INTEREST_RATE), gbc);

        gbc.gridx = 0;
        gbc.gridy = ++row;
        super.add(new JLabel("Collateral Type: " + collateral.getType()), gbc);

        gbc.gridx = 0;
        gbc.gridy = ++row;
        super.add(new JLabel("Collateral Value: " + collateral.getValue()), gbc);

        // Transfer Button
        gbc.gridx = 0;
        gbc.gridy = ++row;
        JButton transferButton = new JButton("Transfer");
        transferButton.addActionListener(e -> {
            bankController.openTransferPage(account);
        });
        if (account.getWithdrawalLimit() <= 0) {
            transferButton.setEnabled(false);
        }
        super.add(transferButton, gbc);

        // // Pay Loan Button
        // gbc.gridx = 0;
        // gbc.gridy = ++row;
        // JButton payLoanButton = new JButton("Pay Loan");
        // payLoanButton.addActionListener(e -> {
        //     bankController.openPayLoanPage(account);
        // });
        // super.add(payLoanButton, gbc);

        // Back Button
        gbc.gridx = 0;
        gbc.gridy = ++row;
        JButton backButton = new JButton("Back");
        backButton.addActionListener(e -> {
            bankController.openCustomerOverviewPage();
        });
        super.add(backButton, gbc);

        List<Transaction> transactions = account.getTransactions();
        JLabel transactionLabel = new JLabel("Transactions: ");
        gbc.gridx = 1;
        gbc.gridy = 0;
        super.add(transactionLabel, gbc);
        JLabel[] transactionLabels = new JLabel[transactions.size()];
        for(int i = 0; i < transactions.size(); i++){
            Transaction transaction = transactions.get(i);
            transactionLabels[i] = new JLabel(transaction.toString());
            gbc.gridx = 1;
            gbc.gridy = i+1;
            super.add(transactionLabels[i], gbc);
        }
    }

    public void dematAccountView() {
        String accountType = account.getAccountType();

        System.out.println("Account Type: " + accountType + " view created");

        super.setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(5, 4, 5, 4);

        int row = 0;

        gbc.gridx = 0;
        gbc.gridy = row;
        super.add(new JLabel(accountType + " Account"), gbc);

        gbc.gridx = 0;
        gbc.gridy = ++row;
        super.add(new JLabel("Account Number: " + this.account.getAccountNumber()), gbc);

        gbc.gridx = 0;
        gbc.gridy = ++row;
        super.add(new JLabel("Balance: " + account.getBalance()), gbc);

        // Transfer Button
        gbc.gridx = 0;
        gbc.gridy = ++row;
        JButton transferButton = new JButton("Transfer");
        if (account.getWithdrawalLimit() <= 0) {
            transferButton.setEnabled(false);
        }
        transferButton.addActionListener(e -> {
            bankController.openTransferPage(account);
        });
        super.add(transferButton, gbc);
        
        // Buy Stock Button
        gbc.gridx = 0;
        gbc.gridy = ++row;
        JButton buyOrSellStockButton = new JButton("Buy Stocks");
        buyOrSellStockButton.addActionListener(e -> {
            Customer customer = BankController.getInstance().getCurrentCustomer();
            SavingAccount savingAccount = customer.getSavingAccount();
            boolean check = false;
            if (savingAccount != null) {
                double savingAccountBalance = savingAccount.getBalance();
                if (savingAccountBalance > Constants.MIN_BALANCE_FOR_DEMAT_TRANS) {
                    check = true;
                }
            }
            if (!check) {
                JOptionPane.showMessageDialog(null, "Insufficient Balance in Saving Account");
                return;
            }
            bankController.openBuyStocksPage(account);
        });
        super.add(buyOrSellStockButton, gbc);

        // Sell Stock Button
        gbc.gridx = 0;
        gbc.gridy = ++row;
        JButton sellStockButton = new JButton("Sell Stock");
        sellStockButton.addActionListener(e -> {
            bankController.openSellStocksPage((DematAccount)account);
        });
        super.add(sellStockButton, gbc);

        // View Stock Button
        gbc.gridx = 0;
        gbc.gridy = ++row;
        JButton viewStockButton = new JButton("View Stocks");
        viewStockButton.addActionListener(e -> {
            bankController.openViewStocksPage((DematAccount)account);
        });
        super.add(viewStockButton, gbc);

        // View Positions Button
        gbc.gridx = 0;
        gbc.gridy = ++row;
        JButton viewPositionsButton = new JButton("View Positions");
        viewPositionsButton.addActionListener(e -> {
            bankController.openViewPositionsPage((DematAccount)account);
        });
        super.add(viewPositionsButton, gbc);

        // // Transfer Button
        // gbc.gridx = 0;
        // gbc.gridy = ++row;
        // JButton transferButton = new JButton("Transfer");


        // Back Button
        gbc.gridx = 0;
        gbc.gridy = ++row;
        JButton backButton = new JButton("Back");
        backButton.addActionListener(e -> {
            bankController.openCustomerOverviewPage();
        });
        super.add(backButton, gbc);

        List<Transaction> transactions = account.getTransactions();
        JLabel transactionLabel = new JLabel("Transactions: ");
        gbc.gridx = 1;
        gbc.gridy = 0;
        super.add(transactionLabel, gbc);
        JLabel[] transactionLabels = new JLabel[transactions.size()];
        for(int i = 0; i < transactions.size(); i++){
            Transaction transaction = transactions.get(i);
            transactionLabels[i] = new JLabel(transaction.toString());
            gbc.gridx = 1;
            gbc.gridy = i+1;
            super.add(transactionLabels[i], gbc);
        }
    }

}
