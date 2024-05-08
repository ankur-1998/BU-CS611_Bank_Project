package bank_app.view;

import bank_app.*;
import javax.swing.*;
import java.awt.*;

import java.util.*;

public class ViewPositionsPage extends ATMPage {
    
        private HashMap<String, StockAsset> unrealisedStockAssets;
        private HashMap<String, StockAsset> realisedStockAssets;
        private String[] unrealisedStockSymbols;
        private String[] realisedStockSymbols;
        private JLabel unrealisedStockLabel = new JLabel("Unrealised Stock:");
        private JLabel realisedStockLabel = new JLabel("Realised Stock:");
        private JLabel[] unrealisedStockLabels;
        private JLabel[] realisedStockLabels;
        private JButton backButton = new JButton("Back");
    
        public ViewPositionsPage(DematAccount dematAccount) {

            this.unrealisedStockAssets = dematAccount.getUnrealisedStockAssets();
            this.realisedStockAssets = dematAccount.getRealisedStockAssets();

            this.unrealisedStockSymbols = unrealisedStockAssets.keySet().toArray(new String[unrealisedStockAssets.size()]);
            this.realisedStockSymbols = realisedStockAssets.keySet().toArray(new String[realisedStockAssets.size()]);

            this.unrealisedStockLabels = new JLabel[unrealisedStockSymbols.length];
            this.realisedStockLabels = new JLabel[realisedStockSymbols.length];

            super.setLayout(new GridBagLayout());
            GridBagConstraints gbc = new GridBagConstraints();
            gbc.fill = GridBagConstraints.HORIZONTAL;
            gbc.insets = new Insets(10, 10, 10, 10);

            row = 0;
            gbc.gridx = 0;
            addCompLine(unrealisedStockLabel);

            for (int i = 0; i < unrealisedStockSymbols.length; i++) {
                StockAsset stockAsset = unrealisedStockAssets.get(unrealisedStockSymbols[i]);
                double cost = stockAsset.getCost();
                int quantity = stockAsset.getQuantity();
                double currentPrice = stockAsset.getStock().getPrice();
                double currentCost = currentPrice * quantity;
                double gain = (1 - currentCost/cost) * 100;
                unrealisedStockLabels[i] = new JLabel(stockAsset.getStockSymbol() + " : " + stockAsset.getQuantity() + " : " + gain);
                addCompLine(unrealisedStockLabels[i]);
            }

            row = 0;
            gbc.gridx = 1;

            // Get max of unrealisedStockSymbols and realisedStockSymbols
            int max = Math.max(unrealisedStockSymbols.length, realisedStockSymbols.length) + 1;
            for (int i = 0; i < max; i++) {
                JLabel BlankLabel = new JLabel("  |  ");
                addCompLine(BlankLabel);
            }            

            row = 0;
            gbc.gridx = 2;
            addCompLine(realisedStockLabel);
            for (int i = 0; i < realisedStockSymbols.length; i++) {
                StockAsset stockAsset = realisedStockAssets.get(realisedStockSymbols[i]);
                double cost = stockAsset.getCost();
                int quantity = stockAsset.getQuantity();
                double currentPrice = stockAsset.getStock().getPrice();
                double currentCost = currentPrice * quantity;
                double gain = (1 - currentCost/cost) * 100;
                realisedStockLabels[i] = new JLabel(stockAsset.getStockSymbol() + " : " + stockAsset.getQuantity() + " : " + gain);
                addCompLine(realisedStockLabels[i]);
            }     
            
            // Add back button in the center
            gbc.gridx = 1;
            gbc.gridy = row;
            backButton.addActionListener(e -> {
                bankController.openCustomerOverviewPage();
            });
            addCompLine(backButton);

            
        }
}
