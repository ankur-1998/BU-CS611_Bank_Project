package bank_app.view;
import javax.swing.*;
import java.awt.*;

import bank_app.*;

public class WithdrawPage extends ATMPage {
    private JLabel withdrawLabel;
    private JTextField withdrawField;
    private JButton withdrawButton;
    private JButton backButton;

    private JButton convertButton;
    private JComboBox<String> currencyComboBox;
    private JLabel currencyLabel = new JLabel("Select currency:");
    private JLabel USDAmountLabel = new JLabel("Currency Amount: ");
    private JLabel USDValueLabel = new JLabel("");

    public WithdrawPage(Account account) {
        withdrawLabel = new JLabel("Enter the amount you would like to withdraw:");
        withdrawField = new JTextField(10);
        withdrawButton = new JButton("Withdraw");
        backButton = new JButton("Back");
        convertButton = new JButton("Show Currency value");
        
        Currency[] allCurrencies = CurrencyFactory.getAllCurrencies();
        String[] currencyNames = new String[allCurrencies.length + 1];
        currencyNames[0] = "";
        for (int i = 0; i < allCurrencies.length; i++) {
            currencyNames[i] = allCurrencies[i].getName();
        }

        currencyComboBox = new JComboBox<String>(currencyNames);

        currencyComboBox.addActionListener(e -> {
            double amount;
            String currency = (String) currencyComboBox.getSelectedItem();
            String depositAmount = withdrawField.getText();
            if (currency == null || currency.isEmpty()) {
                return;
            }
            try {
                amount = Double.parseDouble(depositAmount);
            } catch (NumberFormatException ex) {
                return;
            }            
            if (amount <= 0) {
                return;
            }
            
            if (currency == null || currency.isEmpty()) {
                return;
            }
            Currency currencyObj = CurrencyFactory.getCurrency(currency);
            Currency USD = CurrencyFactory.getCurrency("USD");
            double USDValue = Currency.exchange(USD, currencyObj, amount);
            USDValueLabel.setText(Double.toString(USDValue));
            super.revalidate();
        });

        withdrawButton.addActionListener(e -> {
            String currency = (String) currencyComboBox.getSelectedItem();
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
            Currency currencyObj = CurrencyFactory.getCurrency(currency);
            Currency USD = CurrencyFactory.getCurrency("USD");
            double currencyValue = Currency.exchange(USD, currencyObj, amount);
            bankController.withdraw(account, currencyValue);
            withdrawField.setText("");
            bankController.openCustomerOverviewPage();
        });

        backButton.addActionListener(e -> {
            bankController.openCustomerOverviewPage();
        });

        convertButton.addActionListener(e -> {
            String currency = (String) currencyComboBox.getSelectedItem();
            if (currency == null || currency.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please select a currency.");
                return;
            }
            String depositAmount = withdrawField.getText();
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
            Currency currencyObj = CurrencyFactory.getCurrency(currency);
            Currency USD = CurrencyFactory.getCurrency("USD");
            double currencyValue = Currency.exchange(USD, currencyObj, amount);
            USDValueLabel.setText(Double.toString(currencyValue));
            super.revalidate();
        });

        super.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;

        row = 0;

        gbc.gridx = 0;
        addCompLine(withdrawLabel);
        addCompLine(withdrawField);
        addCompLine(currencyLabel);
        addCompLine(currencyComboBox);
        addCompLine(USDAmountLabel);
        addCompLine(USDValueLabel);
        addCompLine(convertButton);
        addCompLine(withdrawButton);
        addCompLine(backButton);

    }
    
}
