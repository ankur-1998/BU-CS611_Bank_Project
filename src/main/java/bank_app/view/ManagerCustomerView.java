package bank_app.view;

import bank_app.*;
import javax.swing.*;
import java.awt.*;

import java.util.HashMap;


// This class represents the page where the manager can view customer information.
public class ManagerCustomerView extends ATMPage {

    private JComboBox<String> dateComboBox;
    private JButton viewButton = new JButton("View");
    private JButton backButton = new JButton("Back");
    private HashMap<Integer, Customer> customersMap;

    private JPanel customerPanel = new JPanel();

    private void panelFunction(){
        customersMap = bank.getCustomersMap();
        String[] customerName = new String[customersMap.size()];
        for (int i = 0; i < customersMap.size(); i++) {
            customerName[i] = customersMap.get(i).getCustomerData().getName();
        }
        dateComboBox = new JComboBox<String>(customerName);

        viewButton.addActionListener(e -> {
            customersMap = bank.getCustomersMap();
            
            // String selectedDate = (String) dateComboBox.getSelectedItem();
            String selectedCustomer = (String) dateComboBox.getSelectedItem();
            System.out.println("Selected Customer: " + selectedCustomer);

            Customer selectedCustomerObj = null;
            
            for (int i = 0; i < customersMap.size(); i++) {
                if (customersMap.get(i).getCustomerData().getName().equals(selectedCustomer)) {
                    selectedCustomerObj = customersMap.get(i);
                    break;
                }
            }

            if (selectedCustomerObj == null) {
                System.out.println("No customer found");
                this.customerPanel.removeAll();
                this.customerPanel.revalidate();
                return;
            }
    
            this.customerPanel.removeAll();
            GridBagConstraints gbc = new GridBagConstraints();
            gbc.fill = GridBagConstraints.HORIZONTAL;
            gbc.insets = new Insets(5, 4, 5, 4);

            gbc.gridx = 1;
            this.customerPanel.add(new JLabel("Customer Info:"), gbc);
            
            CustomerData customerData = selectedCustomerObj.getCustomerData();
            JLabel nameLabel = new JLabel("Name: " + customerData.getName());
            gbc.gridy = row++;
            this.customerPanel.add(nameLabel, gbc);
            boolean hasCheckingAccount = selectedCustomerObj.getCheckingAccount() != null;
            if (hasCheckingAccount) {
                CheckingAccount checkingAccount = selectedCustomerObj.getCheckingAccount();
                JLabel checkingAccountLabel = new JLabel("Checking Account: " + checkingAccount.getAccountNumber());
                JLabel checkingAccountBalanceLabel = new JLabel("Balance: " + checkingAccount.getBalance());
                gbc.gridy = row++;
                this.customerPanel.add(checkingAccountLabel, gbc);
                gbc.gridy = row++;
                this.customerPanel.add(checkingAccountBalanceLabel, gbc);
            }
            boolean hasSavingAccount = selectedCustomerObj.getSavingAccount() != null;
            if (hasSavingAccount) {
                SavingAccount savingAccount = selectedCustomerObj.getSavingAccount();
                JLabel savingAccountLabel = new JLabel("Saving Account: " + savingAccount.getAccountNumber());
                JLabel savingAccountBalanceLabel = new JLabel("Balance: " + savingAccount.getBalance());
                gbc.gridy = row++;
                this.customerPanel.add(savingAccountLabel, gbc);
                gbc.gridy = row++;
                this.customerPanel.add(savingAccountBalanceLabel, gbc);
            }
            boolean hasLoanAccount = selectedCustomerObj.getLoanAccount() != null;
            if (hasLoanAccount) {
                LoanAccount loanAccount = selectedCustomerObj.getLoanAccount();
                JLabel loanAccountLabel = new JLabel("Loan Account: " + loanAccount.getAccountNumber());
                JLabel loanAccountBalanceLabel = new JLabel("Balance: " + loanAccount.getBalance());
                JLabel loanAccountLoanAmountLabel = new JLabel("Loan Amount: " + loanAccount.getLoanAmount());
                gbc.gridy = row++;
                this.customerPanel.add(loanAccountLabel, gbc);
                gbc.gridy = row++;
                this.customerPanel.add(loanAccountBalanceLabel, gbc);
                gbc.gridy = row++;
                this.customerPanel.add(loanAccountLoanAmountLabel, gbc);
            }
            boolean hasDematAccount = selectedCustomerObj.getDematAccount() != null;
            if (hasDematAccount) {
                DematAccount dematAccount = selectedCustomerObj.getDematAccount();
                JLabel dematAccountLabel = new JLabel("Demat Account: " + dematAccount.getAccountNumber());
                JLabel dematAccountBalanceLabel = new JLabel("Balance: " + dematAccount.getBalance());
                gbc.gridy = row++;
                this.customerPanel.add(dematAccountLabel, gbc);
                gbc.gridy = row++;
                this.customerPanel.add(dematAccountBalanceLabel, gbc);
            }         
            boolean hasCollateral = selectedCustomerObj.getCollateral() != null;
            if (hasCollateral) {
                Collateral collateral = selectedCustomerObj.getCollateral();
                JLabel collateralLabel = new JLabel("Collateral: " + collateral.getType());
                JLabel collateralValueLabel = new JLabel("Value: " + collateral.getValue());
                gbc.gridy = row++;
                this.customerPanel.add(collateralLabel, gbc);
                gbc.gridy = row++;
                this.customerPanel.add(collateralValueLabel, gbc);
            }
            this.customerPanel.revalidate();
            this.customerPanel.repaint();
            super.revalidate();
            super.repaint();
        });

        backButton.addActionListener(e -> {
            bankController.openManagerOverviewPage();
        });

        super.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(10, 10, 10, 10);

        gbc.gridx = 0;
        row = 0;

        this.customerPanel.setLayout(new GridBagLayout());

        addCompLine(new JLabel("Select Customer:"));
        addCompLine(dateComboBox);
        addCompLine(viewButton);
        addCompLine(this.customerPanel);
        addCompLine(backButton);
    }

    public ManagerCustomerView() {
        panelFunction();
    }

}