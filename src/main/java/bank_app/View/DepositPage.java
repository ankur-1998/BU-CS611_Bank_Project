package bank_app.view;
import javax.swing.*;
import java.awt.*;

import bank_app.*;

public class DepositPage extends ATMPage {
    private JLabel depositLabel;
    private JTextField depositField;
    private JButton depositButton;
    private JButton backButton;
    // private JLabel blankLabel;

    public DepositPage(Account account) {
        depositLabel = new JLabel("Enter the amount you would like to deposit:");
        depositField = new JTextField(10);
        depositButton = new JButton("Deposit");
        backButton = new JButton("Back");
        // blankLabel = new JLabel("");


        depositButton.addActionListener(e -> {
            String depositAmount = depositField.getText();
            double amount;
            try {
                amount = Double.parseDouble(depositAmount);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Please enter a valid amount.");
                return;
            }            
            if (amount <= 0) {
                JOptionPane.showMessageDialog(this, "Please enter a positive amount.");
                return;
            }
            bankController.deposit(account, amount);
            depositField.setText("");
            bankController.openCustomerOverviewPage();
        });

        backButton.addActionListener(e -> {
            bankController.openCustomerOverviewPage();
        });

        super.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;

        int row = 0;

        gbc.gridx = 0;
        gbc.gridy = row++;
        super.add(depositLabel, gbc);

        gbc.gridx = 0;
        gbc.gridy = row++;
        super.add(depositField, gbc);

        gbc.gridx = 0;
        gbc.gridy = row++;
        super.add(depositButton, gbc);

        gbc.gridx = 0;
        gbc.gridy = row++;
        super.add(backButton, gbc);
    }
    
}
