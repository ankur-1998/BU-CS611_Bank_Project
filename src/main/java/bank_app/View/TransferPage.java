package bank_app.view;

import javax.swing.*;
import bank_app.*;

import java.awt.*;
import java.util.*;


public class TransferPage extends ATMPage {
    private JLabel amountLabel;
    private JTextField amountField;
    private JLabel currencyLabel;
    private JLabel toAccountLabel;
    private JLabel transferableAmountLabel;
    private JLabel transferableAmountField;
    private JButton transferButton;
    private JButton backButton;
    private JComboBox<String> toAccountField;

    public TransferPage(Account fromAccount) {
        amountLabel = new JLabel("Enter the amount you would like to transfer:");
        amountField = new JTextField(10);
        transferButton = new JButton("Transfer");
        toAccountLabel = new JLabel("Transfer to Account:");
        transferableAmountLabel = new JLabel("Transferable Amount:");
        transferableAmountField = new JLabel(fromAccount.getWithdrawalLimit() + "");
        backButton = new JButton("Back");

        // Account toAccount = null;
        HashMap<Integer, Account> accountsMap = bank.getAccountsMap();
        ArrayList<String> accountNumbers = new ArrayList<String>();
        accountNumbers.add("");
        for (int accountNumber : accountsMap.keySet()) {
            if (accountNumber != fromAccount.getAccountNumber()) {
                accountNumbers.add(Integer.toString(accountNumber));
            }
        }

        transferButton.addActionListener(e -> {
            System.out.println("Transfer Button Clicked");

            // double amount = Double.parseDouble(amountField.getText());
            String amountString = amountField.getText();
            double amount = 0;
            try {
                amount = Double.parseDouble(amountString);
            } catch (NumberFormatException ex) {
                System.out.println("Invalid amount entered");
                JOptionPane.showMessageDialog(null, "Invalid amount entered", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (amount > fromAccount.getWithdrawalLimit()) {
                System.out.println("Amount exceeds withdrawal limit");
                JOptionPane.showMessageDialog(null, "Amount exceeds withdrawal limit", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            String toAccountString = (String) toAccountField.getSelectedItem();
            if (toAccountString.equals("")) {
                System.out.println("Please select an account to transfer to");
                JOptionPane.showMessageDialog(null, "Please select an account to transfer to", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            int toAccountNumber = Integer.parseInt(toAccountString);
            Account toAccount = accountsMap.get(toAccountNumber);
            bankController.transfer(fromAccount, toAccount, amount);
            bankController.openAccountInformationPage(fromAccount);
        });

        backButton.addActionListener(e -> {
            System.out.println("Back Button Clicked");
            bankController.openAccountInformationPage(fromAccount);
        });

        super.setLayout(new GridBagLayout());
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(5, 4, 5, 4);

        addCompLine(amountLabel);
        addCompLine(amountField);
        addCompLine(transferableAmountLabel);
        addCompLine(transferableAmountField);
        toAccountField = new JComboBox<String>(accountNumbers.toArray(new String[0]));
        addCompLine(toAccountLabel);
        addCompLine(toAccountField);
        addCompLine(transferButton);
        addCompLine(backButton);
    }
    
}
