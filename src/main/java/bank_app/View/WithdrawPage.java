package bank_app.View;
import javax.swing.*;

import bank_app.Account;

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
            double amount = Double.parseDouble(withdrawField.getText());
            bankController.withdraw(account, amount);
            withdrawField.setText("");
        });

        backButton.addActionListener(e -> {
            // bankController.showMainMenu();
        });

        add(withdrawLabel);
        add(withdrawField);
        add(withdrawButton);
        add(backButton);
    }
    
}
