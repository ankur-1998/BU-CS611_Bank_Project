package bank_app.View;

import javax.swing.*;

public class TransferPage extends ATMPage {
    private JLabel transferLabel;
    private JTextField transferField;
    private JButton transferButton;
    private JButton backButton;

    public TransferPage() {
        transferLabel = new JLabel("Enter the amount you would like to transfer:");
        transferField = new JTextField(10);
        transferButton = new JButton("Transfer");
        backButton = new JButton("Back");

        transferButton.addActionListener(e -> {
            double amount = Double.parseDouble(transferField.getText());
            // bankController.transfer(amount);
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
