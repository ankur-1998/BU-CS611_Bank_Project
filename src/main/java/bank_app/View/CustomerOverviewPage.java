package bank_app.View;

import bank_app.*;

import java.awt.*;
import javax.swing.*;

public class CustomerOverviewPage extends ATMPage {

    Bank bank = Bank.getInstance();
    BankController bankController = BankController.getInstance();
    Customer customer;
    

    public CustomerOverviewPage() {
        System.out.println("CustomeOverviewPage created");
        customer = bankController.getCurrentCustomer();
        
        int row = 0;

        boolean hasCheckingAccount = customer.getCheckingAccount() != null;
        boolean hasSavingAccount = customer.getSavingAccount() != null;
        boolean hasLoanAccount = customer.getLoanAccount() != null;
        boolean hasDematAccount = customer.getDematAccount() != null;

        super.setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();

        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(5, 4, 5, 4);

        gbc.gridx = 0;
        gbc.gridy = row;
        super.add(new JLabel("Customer Overview"), gbc);

        gbc.gridx = 0;
        gbc.gridy = ++row;
        super.add(new JLabel("Name: " + customer.getCustomerData().getName()), gbc);

        gbc.gridx = 0;
        gbc.gridy = ++row;
        // Add button to view checking account else button to open checking account
        String checkingAccountText = hasCheckingAccount ? "View Checking Account" : "Open Checking Account";
        JButton checkingAccountButton = new JButton(checkingAccountText);
        checkingAccountButton.addActionListener(e -> {
            System.out.println("Checking Account Button Clicked");
        });
        super.add(checkingAccountButton, gbc);

        gbc.gridx = 0;
        gbc.gridy = ++row;
        // Add button to view saving account else button to open saving account
        String savingAccountText = hasSavingAccount ? "View Saving Account" : "Open Saving Account";
        JButton savingAccountButton = new JButton(savingAccountText);
        savingAccountButton.addActionListener(e -> {
            System.out.println("Saving Account Button Clicked");
        });
        super.add(savingAccountButton, gbc);

        gbc.gridx = 0;
        gbc.gridy = ++row;
        // Add button to view loan account else button to open loan account
        String loanAccountText = hasLoanAccount ? "View Loan Account" : "Open Loan Account";
        JButton loanAccountButton = new JButton(loanAccountText);
        loanAccountButton.addActionListener(e -> {
            System.out.println("Loan Account Button Clicked");
        });
        super.add(loanAccountButton, gbc);

        gbc.gridx = 0;
        gbc.gridy = ++row;
        // Add button to view demat account else button to open demat account
        String dematAccountText = hasDematAccount ? "View Demat Account" : "Open Demat Account";
        JButton dematAccountButton = new JButton(dematAccountText);
        dematAccountButton.addActionListener(e -> {
            System.out.println("Demat Account Button Clicked");
        });
        super.add(dematAccountButton, gbc);
        

    }
    
}
