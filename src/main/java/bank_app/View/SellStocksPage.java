package bank_app.view;

import bank_app.*;
import javax.swing.*;
import java.awt.*;

import java.util.List;
import java.util.ArrayList;
import java.util.HashMap;

public class SellStocksPage extends ATMPage {

    HashMap<String, StockAsset> stockAssets;
    private String[] stockSymbols;
    private JLabel stockLabel = new JLabel("Stock:");
    private JComboBox<String> stockNameField;
    private JLabel priceLabel = new JLabel("Price:");
    private JLabel priceTotalField = new JLabel("0");
    private JLabel pricePerStockField = new JLabel("0");
    private JLabel totalLabel = new JLabel("Total:");
    private JLabel maxQuantityLabel = new JLabel("Max Quantity:");
    private JLabel maxQuantityValue = new JLabel("0");
    private JLabel quantityLabel = new JLabel("Quantity:");
    private JTextField quantityField = new JTextField(10);
    private JButton sellButton = new JButton("Sell Stock");
    private JButton backButton = new JButton("Back");
    private JLabel balanceLabel = new JLabel("Available Balance:");
    private JLabel balanceValue;


    public SellStocksPage(DematAccount account) {
        stockAssets = account.getStockAssets();

        balanceValue = new JLabel(Double.toString(account.getBalance()));

        backButton.addActionListener(e -> {
            bankController.openAccountInformationPage(account);
        });

        super.setLayout(new GridBagLayout());
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(5, 4, 5, 4);

        if (stockAssets != null) {
            stockSymbols = new String[stockAssets.size() + 1];
            stockSymbols[0] = "";
            int i = 1;
            for (String stockSymbol : stockAssets.keySet()) {
                stockSymbols[i] = stockSymbol;
                i++;
            }
            stockNameField = new JComboBox<String>(stockSymbols);
            stockNameField.addActionListener(e -> {
                String stockName = (String) stockNameField.getSelectedItem();

                if (stockName.equals("")) {
                    pricePerStockField.setText("0");
                    maxQuantityValue.setText("0");
                    priceTotalField.setText("0");
                    return;
                }
                StockAsset stockAsset = stockAssets.get(stockName);
                Stock stock = stockAsset.getStock();

                double stockPrice = stock.getPrice();
                int stockQuantity = stockAsset.getQuantity();

                maxQuantityValue.setText(Integer.toString(stockQuantity));
                pricePerStockField.setText(Double.toString(stockPrice));


                String quantityText = quantityField.getText();
                int quantity;
                try {
                    quantity = Integer.parseInt(quantityText);
                } catch (NumberFormatException ex) {
                    quantity = 0;
                }

                double total = stockPrice * quantity;
                priceTotalField.setText(Double.toString(total));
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
        addCompLine(sellButton);
        addCompLine(backButton);

        sellButton.addActionListener(e -> {
            String stockName = (String) stockNameField.getSelectedItem();
            String quantityText = quantityField.getText();

            if (stockName.equals("")) {
                JOptionPane.showMessageDialog(this, "Please select a stock.");
                return;
            }

            // Stock stock = null;
            // for (String stockSymbol : stockAssets.keySet()) {
            //     if (stockSymbol.equals(stockName)) {
            //         stock = stockAssets.get(stockSymbol).getStock();
            //     }
            // }

            int stockQuantity = stockAssets.get(stockName).getQuantity();

            int quantity = 0;
            if (quantityText.equals("")) {
                JOptionPane.showMessageDialog(this, "Please enter a valid quantity.");
            } else {
                quantity = Integer.parseInt(quantityText);

                if (quantity <= 0) {
                    JOptionPane.showMessageDialog(this, "Please enter a positive quantity.");
                } else if (quantity > stockQuantity) {
                    JOptionPane.showMessageDialog(this, "Insufficient stock quantity.");
                } else {
                    System.out.println("Sell Stock: " + stockName + " Quantity: " + quantityText);
                    bankController.sellStocks((DematAccount)account, stockName, quantity);
                    bankController.openAccountInformationPage(account);
                }
            }
        });
    }
}
