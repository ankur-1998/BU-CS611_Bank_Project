package bank_app.view;

import bank_app.*;
import javax.swing.*;
import java.awt.*;

import java.util.List;
import java.util.ArrayList;

public class BuyStocksPage extends ATMPage {

    private List<Stock> stock = bank.getStocksList();
    private String[] stockSymbols;
    private JLabel stockLabel = new JLabel("Stock:");
    private JComboBox<String> stockNameField;
    private JLabel priceLabel = new JLabel("Price:");
    private JLabel priceTotalField = new JLabel("0");
    private JLabel pricePerStockField = new JLabel("0");
    private JLabel totalLabel = new JLabel("Total:");
    private JLabel maxQuantityLabel = new JLabel("Quantity:");
    private JLabel maxQuantityValue = new JLabel("0");
    private JLabel quantityLabel = new JLabel("Quantity:");
    private JTextField quantityField = new JTextField(10);
    private JButton addButton = new JButton("Buy Stock");
    private JButton backButton = new JButton("Back");
    private JLabel balanceLabel = new JLabel("Available Balance:");
    private JLabel balanceValue;


    public BuyStocksPage(Account account) {        
        balanceValue = new JLabel(Double.toString(account.getBalance()));

        backButton.addActionListener(e -> {
            bankController.openAccountInformationPage(account);
        });

        super.setLayout(new GridBagLayout());
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(5, 4, 5, 4);

        if (stock != null) {
            stockSymbols = new String[stock.size() + 1];
            stockSymbols[0] = "";
            for (Stock s : stock) {
                stockSymbols[stock.indexOf(s) + 1] = s.getSymbol();
            }
            stockNameField = new JComboBox<String>(stockSymbols);
            stockNameField.addActionListener(e -> {
                String quantityText = quantityField.getText();
                int quantity;
                try {
                    quantity = Integer.parseInt(quantityText);
                } catch (NumberFormatException ex) {
                    quantity = 0;
                }
                String selectedStock = (String) stockNameField.getSelectedItem();
                for (Stock s : stock) {
                    if (s.getSymbol().equals(selectedStock)) {
                        pricePerStockField.setText(Double.toString(s.getPrice()));
                        priceTotalField.setText(Double.toString(s.getPrice() * quantity));
                        maxQuantityValue.setText(Integer.toString(quantity));
                    }
                }
            });
            gbc.gridx = 0;
            row = 0;
            addCompLine(stockLabel);
            addCompLine(stockNameField);
            addCompLine(priceLabel);
            addCompLine(pricePerStockField);
            addCompLine(maxQuantityLabel);
            addCompLine(maxQuantityValue);
        }

        gbc.gridx = 1;
        row = 0;
        addCompLine(balanceLabel);
        addCompLine(balanceValue);
        addCompLine(quantityLabel);
        addCompLine(quantityField);
        addCompLine(totalLabel);
        addCompLine(priceTotalField);
        addCompLine(addButton);
        addCompLine(backButton);

        addButton.addActionListener(e -> {
            String stockName = (String) stockNameField.getSelectedItem();
            String quantityText = quantityField.getText();

            Stock stock = null;
            for (Stock s : this.stock) {
                if (s.getSymbol().equals(stockName)) {
                    stock = s;
                }
            }

            double stockPrice = stock.getPrice();

            if (stockName.equals("")) {
                JOptionPane.showMessageDialog(this, "Please select a stock.");
            }

            double withdrawableBalance = account.getBalance();
            double total;

            int quantity = 0;
            if (quantityText.equals("")) {
                JOptionPane.showMessageDialog(this, "Please enter a valid quantity.");
            } else {
                quantity = Integer.parseInt(quantityText);
                total = stockPrice * quantity;
                if (quantity <= 0) {
                    JOptionPane.showMessageDialog(this, "Please enter a positive quantity.");
                } else if (total > withdrawableBalance) {
                    JOptionPane.showMessageDialog(this, "Insufficient balance.");
                } else {
                    System.out.println("Buy Stock: " + stockName + " Quantity: " + quantityText);
                    bankController.buyStocks((DematAccount)account, stockName, quantity);
                    bankController.openAccountInformationPage(account);
                }
            }
        });
    }
}
