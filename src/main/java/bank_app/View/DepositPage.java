package bank_app.View;
import javax.swing.*;

import bank_app.*;

public class DepositPage extends ATMPage {
    private JLabel depositLabel;
    private JTextField depositField;
    private JButton depositButton;
    private JButton backButton;

    public DepositPage(Account account) {
        depositLabel = new JLabel("Enter the amount you would like to deposit:");
        depositField = new JTextField(10);
        depositButton = new JButton("Deposit");
        backButton = new JButton("Back");

        depositButton.addActionListener(e -> {
            double amount = Double.parseDouble(depositField.getText());
            bankController.deposit(amount, account);
            depositField.setText("");
            bankController.openCustomerOverviewPage();
        });

        backButton.addActionListener(e -> {
            // bankController.showMainMenu();
        });

        add(depositLabel);
        add(depositField);
        add(depositButton);
        add(backButton);
    }
    
}
