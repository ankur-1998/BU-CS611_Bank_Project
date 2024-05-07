package bank_app.view;

import bank_app.*;
import javax.swing.*;
import java.awt.*;

import java.util.List;
import java.util.ArrayList;

public class ViewAndCreateStocksPage extends ATMPage{
    
    private List<Stock> stock = bank.getStocksList();
    private String[] stockSymbols;
    private JLabel stockPricesLabel = new JLabel("Stock Prices: ");
    private List<JLabel> stockLables = new ArrayList<JLabel>();
    private JLabel stockLabel = new JLabel("Stock:");
    private JTextField stockNameField = new JTextField(10);
    private JLabel priceLabel = new JLabel("Price:");
    private JTextField priceField = new JTextField(10);
    private JButton addButton = new JButton("Add Stock");
    private JButton backButton = new JButton("Back");


    public ViewAndCreateStocksPage() {        

        backButton.addActionListener(e -> {
            bankController.openCustomerOverviewPage();
        });

        super.setLayout(new GridBagLayout());
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(5, 4, 5, 4);

        if (stock != null) {
            stockSymbols = new String[stock.size()];
            for (Stock s : stock) {
                stockLables.add(new JLabel(s.getSymbol() + " " + s.getPrice()));
                stockSymbols[stock.indexOf(s)] = s.getSymbol();
            }
            gbc.gridx = 0;
            row = 0;
            addCompLine(stockPricesLabel);
            for (JLabel l : stockLables) {
                addCompLine(l);
            }
        }

        gbc.gridx = 1;
        row = 0;
        addCompLine(stockLabel);
        addCompLine(stockNameField);
        addCompLine(priceLabel);
        addCompLine(priceField);
        addCompLine(addButton);
        addCompLine(backButton);

        addButton.addActionListener(e -> {
            String stockName = stockNameField.getText();
            double price = Double.parseDouble(priceField.getText());
            Stock newStock = new Stock(stockName, price);
            bank.addStock(newStock);
            bankController.openViewAndCreateStocksPage();
        });

    }
}
