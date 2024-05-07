package bank_app.view;
import javax.swing.*;
import java.awt.*;

import bank_app.*;

public class WithdrawPage extends ATMPage {
    private JLabel withdrawLabel;
    private JTextField withdrawField;
    private JButton withdrawButton;
    private JButton backButton;

    public WithdrawPage(Account account) {
        withdrawLabel = new JLabel("Enter the amount you would like to withdraw:");
        withdrawField = new JTextField(10);
        withdrawButton = new JButton("Withdraw");
        backButton = new JButton("Back");

        withdrawButton.addActionListener(e -> {
            String withdrawAmount = withdrawField.getText();
            double amount;
            try {
                amount = Double.parseDouble(withdrawAmount);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Please enter a valid amount.");
                return;
            }
            if (amount <= 0) {
                JOptionPane.showMessageDialog(this, "Please enter a positive amount.");
                return;
            }
            bankController.withdraw(account, amount);
            withdrawField.setText("");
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
        gbc.gridy = row;
        super.add(withdrawLabel, gbc);

        gbc.gridx = 0;
        gbc.gridy = ++row;
        super.add(withdrawField, gbc);

        gbc.gridx = 0;
        gbc.gridy = ++row;
        super.add(withdrawButton, gbc);

        gbc.gridx = 0;
        gbc.gridy = ++row;
        super.add(backButton, gbc);

    }
    
}
