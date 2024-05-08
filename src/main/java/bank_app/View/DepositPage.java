package bank_app.view;
import javax.swing.*;
import java.awt.*;

import bank_app.*;

public class DepositPage extends ATMPage {
    private JLabel depositLabel;
    private JTextField depositField;
    private JButton depositButton;
    private JButton convertButton;
    private JButton backButton;
    private JComboBox<String> currencyComboBox;
    private JLabel currencyLabel = new JLabel("Select currency:");
    private JLabel USDAmountLabel = new JLabel("USD Amount: ");
    private JLabel USDValueLabel = new JLabel("");

    public DepositPage(Account account) {
        depositLabel = new JLabel("Enter the amount you would like to deposit:");
        depositField = new JTextField(10);
        depositButton = new JButton("Deposit");
        backButton = new JButton("Back");
        convertButton = new JButton("Show USD value");
        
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
            String depositAmount = depositField.getText();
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
            double USDValue = Currency.exchange(currencyObj, USD, amount);
            USDValueLabel.setText(Double.toString(USDValue));
            super.revalidate();
        });

        depositButton.addActionListener(e -> {
            String currency = (String) currencyComboBox.getSelectedItem();
            String depositAmount = depositField.getText();
            double amount;
            if (currency == null || currency.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please select a currency.");
                return;
            }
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
            double USDValue = Currency.exchange(currencyObj, USD, amount);
            bankController.deposit(account, USDValue);
            depositField.setText("");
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
            Currency currencyObj = CurrencyFactory.getCurrency(currency);
            Currency USD = CurrencyFactory.getCurrency("USD");
            double USDValue = Currency.exchange(currencyObj, USD, amount);
            USDValueLabel.setText(Double.toString(USDValue));
            super.revalidate();
        });

        super.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;

        row = 0;

        gbc.gridx = 0;
        addCompLine(depositLabel);
        addCompLine(depositField);
        addCompLine(currencyLabel);
        addCompLine(currencyComboBox);
        addCompLine(USDAmountLabel);
        addCompLine(USDValueLabel);
        addCompLine(convertButton);
        addCompLine(depositButton);
        addCompLine(backButton);
    }
    
}
