package bank_app.View;
import javax.swing.*;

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
            double amount = Double.parseDouble(depositField.getText());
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

        add(depositLabel);
        add(depositField);
        add(depositButton);
        add(backButton);
        // add(blankLabel);
    }
    
}
