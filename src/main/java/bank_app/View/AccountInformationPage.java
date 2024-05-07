package bank_app.View;

import bank_app.*;

import javax.swing.*;
import java.awt.*;

public class AccountInformationPage extends ATMPage {
 
    private Account account;

    private BankController bankController = BankController.getInstance();

    public AccountInformationPage(Account account) {
        this.account = account;
        String accountType = account.getAccountType();

        if(accountType.equals("Checking") || accountType.equals("Savings")){
            simpleAccountView();
        }
        // } else if(accountType.equals("Loan")){
        //     loanAccountView(balance);
        // } else if(accountType.equals("Demat")){
        //     dematAccountView(balance);
        // }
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
        super.add(new JLabel("Balance: " + account.getBalance()), gbc);

        // Back Button
        gbc.gridx = 0;
        gbc.gridy = ++row;
        JButton backButton = new JButton("Back");
        backButton.addActionListener(e -> {
            bankController.openCustomerOverviewPage();
        });
        super.add(backButton, gbc);

        gbc.gridx = 0;
        gbc.gridy = ++row;
        super.add(new JLabel("Transactions"), gbc);
    }

}
