package bank_app.view;

import bank_app.*;
import javax.swing.*;
import java.awt.*;

import java.util.List;
import java.util.ArrayList;
import java.util.HashMap;

public class ViewStocksPage extends ATMPage {
    

    private JButton backButton;
    private List<JLabel> stockLabels = new ArrayList<>();
    

    public ViewStocksPage(DematAccount account) {

        HashMap<String, StockAsset> stockAssets = account.getStockAssets();

        int i = 0;
        for (String stockSymbol : stockAssets.keySet()) {
            i+=1;
            StockAsset stockAsset = stockAssets.get(stockSymbol);
            stockLabels.add(new JLabel(stockSymbol + ": " + stockAsset.getQuantity()));
        }

        backButton = new JButton("Back");

        backButton.addActionListener(e -> {
            bankController.openAccountInformationPage(account);
        });


        super.setLayout(new GridBagLayout());
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(5, 4, 5, 4);

        gbc.gridx = 0;
        row = 0;

        addCompLine(new JLabel("List of Stocks"));
        for (JLabel stockLabel : stockLabels) {
            addCompLine(stockLabel);
        }
        addCompLine(backButton);

    }
    
}
