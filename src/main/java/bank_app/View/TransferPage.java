package bank_app.view;

import javax.swing.*;
import bank_app.*;


public class TransferPage extends ATMPage {
    private JLabel transferLabel;
    private JTextField transferField;
    private JButton transferButton;
    private JButton backButton;

    public TransferPage(Account fromAccount) {
        transferLabel = new JLabel("Enter the amount you would like to transfer:");
        transferField = new JTextField(10);
        transferButton = new JButton("Transfer");
        backButton = new JButton("Back");

        Account toAccount = null;
        //TODO: Implement a way to select the account to transfer to

        transferButton.addActionListener(e -> {
            double amount = Double.parseDouble(transferField.getText());
            bankController.transfer(fromAccount, toAccount, amount);
            transferField.setText("");
        });

        backButton.addActionListener(e -> {
            // bankController.showMainMenu();
        });

        add(transferLabel);
        add(transferField);
        add(transferButton);
        add(backButton);
    }
    
}
