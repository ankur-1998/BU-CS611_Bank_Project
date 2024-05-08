package bank_app.view;

import bank_app.*;

import java.awt.*;
import javax.swing.*;

public class CustomerOverviewPage extends ATMPage {

    Customer customer;

    public CustomerOverviewPage() {
        System.out.println("CustomeOverviewPage created");
        customer = bankController.getCurrentCustomer();
        
        int row = 0;

        boolean hasCheckingAccount = customer.getCheckingAccount() != null;
        boolean hasSavingAccount = customer.getSavingAccount() != null;
        boolean hasLoanAccount = customer.getLoanAccount() != null;
        boolean hasDematAccount = customer.getDematAccount() != null;
        boolean hasCollateralAccount = customer.getCollateral() != null;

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
            if(hasCheckingAccount){
                System.out.println("View Checking Account");
                bankController.openAccountInformationPage(customer.getCheckingAccount());
            } else {
                int canOpen = bankController.openAccount("Checking");
                if (canOpen == 2){
                    System.out.println("Not Eligible for Checking Account");
                    JOptionPane.showMessageDialog(null, "Not Eligible for Checking Account");
                }
                System.out.println("Checking Account Opened : " + canOpen);
                JOptionPane.showMessageDialog(null, "Checking Account Opened Successfully");
                bankController.openCustomerOverviewPage();
            }
            
        });
        super.add(checkingAccountButton, gbc);

        gbc.gridx = 0;
        gbc.gridy = ++row;
        // Add button to view saving account else button to open saving account
        String savingAccountText = hasSavingAccount ? "View Saving Account" : "Open Saving Account";
        JButton savingAccountButton = new JButton(savingAccountText);
        savingAccountButton.addActionListener(e -> {
            System.out.println("Saving Account Button Clicked");
            if(hasSavingAccount){
                System.out.println("View Saving Account");
                bankController.openAccountInformationPage(customer.getSavingAccount());
            }else {
                int canOpen = bankController.openAccount("Saving");
                if (canOpen == 2){
                    System.out.println("Not Eligible for Saving Account");
                    JOptionPane.showMessageDialog(null, "Not Eligible for Saving Account");
                }
                System.out.println("Opened Saving Account : " + canOpen);
                JOptionPane.showMessageDialog(null, "Saving Account Opened Successfully");
                bankController.openCustomerOverviewPage();
            }
        });
        super.add(savingAccountButton, gbc);

        gbc.gridx = 0;
        gbc.gridy = ++row;
        // Add button to view loan account else button to open loan account
        String loanAccountText = hasLoanAccount ? "View Loan Account" : "Open Loan Account";
        JButton loanAccountButton = new JButton(loanAccountText);
        loanAccountButton.addActionListener(e -> {
            System.out.println("Loan Account Button Clicked");
            if(hasLoanAccount){
                System.out.println("View Loan Information");
                bankController.openAccountInformationPage(customer.getLoanAccount());
            } else {
                Customer customer = bankController.getCurrentCustomer();
                Collateral collateral = customer.getCollateral();
                if (collateral == null){
                    JOptionPane.showMessageDialog(null, "Please give collateral first");
                    return;
                }
                bankController.openNewLoanAccountPage(customer);
            }
        });
        super.add(loanAccountButton, gbc);

        gbc.gridx = 0;
        gbc.gridy = ++row;
        // Add button to view demat account else button to open demat account
        String dematAccountText = hasDematAccount ? "View Demat Account" : "Open Demat Account";
        JButton dematAccountButton = new JButton(dematAccountText);
        dematAccountButton.addActionListener(e -> {
            System.out.println("Demat Account Button Clicked");
            if(hasDematAccount){
                System.out.println("View Demat Account");
                bankController.openAccountInformationPage(customer.getDematAccount());
            }else {
                int canOpen = bankController.openAccount("Demat");
                if (canOpen == 2){
                    JOptionPane.showMessageDialog(null, "Not Eligible for Demat Account");
                    return;
                }
                System.out.println("Opened Demat Account : " + canOpen);
                JOptionPane.showMessageDialog(null, "Demat Account Opened Successfully");
                bankController.openCustomerOverviewPage();
            }
        });
        super.add(dematAccountButton, gbc);

        //Add Collateral Account Button
        gbc.gridx = 0;
        gbc.gridy = ++row;
        String collateralAccountText = hasCollateralAccount ? "View Collateral" : "Give Collateral";
        JButton collateralAccountButton = new JButton(collateralAccountText);
        collateralAccountButton.addActionListener(e -> {
            System.out.println("Collateral Account Button Clicked");
            if(hasCollateralAccount){
                System.out.println("View Collateral Account");
                bankController.showCollateralPage(customer);
            }else {
                System.out.println("Give Collateral");
                bankController.openGiveCollateralPage(customer);
            }
        });
        super.add(collateralAccountButton, gbc);

        gbc.gridx = 0;
        gbc.gridy = ++row;
        JButton btnSignOut = new JButton("Sign Out");
        btnSignOut.addActionListener(e -> {
            System.out.println("Sign Out Button Clicked");
            bankController.signOut();
        });
        super.add(btnSignOut, gbc);

    }
}
