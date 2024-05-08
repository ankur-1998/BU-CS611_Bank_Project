package bank_app.view;

import bank_app.*;
import javax.swing.*;
import java.awt.*;

import java.util.List;
import java.util.HashMap;
import java.util.Set;


// This class will ask for a date using drop down and get all Transactions for that date and print that
// The dates are stored as keys in Bank.transactionsMap HashMap
public class ManagerTransactionsView extends ATMPage implements DateObserver {

    private JComboBox<String> dateComboBox;
    private JButton viewButton = new JButton("View");
    private JButton backButton = new JButton("Back");
    private JLabel[] transactionsLabel;
    private HashMap<String, List<Transaction>> transactionsMap;

    private JPanel transactionsPanel = new JPanel();

    private void panelFunction(){
        transactionsMap = bank.getTransactionsMap();
        Set<String> datesDates = transactionsMap.keySet();
        String[] dates = new String[datesDates.size()];
        int i = 0;
        for (String d : datesDates) {
            System.out.println("Date: " + d.toString());
            List<Transaction> transactions = transactionsMap.get(d);
            for (Transaction t : transactions) {
                System.out.println("Transaction: " + t.toString());
            }
            dates[i] = d.toString();
            i++;
        }
        dateComboBox = new JComboBox<String>(dates);

        viewButton.addActionListener(e -> {
            transactionsMap = bank.getTransactionsMap();
            
            String selectedDate = (String) dateComboBox.getSelectedItem();
            System.out.println("Selected Date: " + selectedDate);
            List<Transaction> transactions_t;

            // Set<String> datesDates_t = transactionsMap.keySet();
            // String[] dates_t = new String[datesDates_t.size()];
            // int i_t = 0;
            // for (String d : datesDates_t) {
            //     System.out.println("Date: " + d.toString());
            //     transactions_t = transactionsMap.get(d);
            //     for (Transaction t : transactions_t) {
            //         System.out.println("Transaction: " + t.toString());
            //     }
            //     dates_t[i_t] = d.toString();
            //     i_t++;
            // }
            transactions_t = transactionsMap.get(selectedDate);
            for (Transaction t : transactions_t) {
                System.out.println("Transaction: " + t.toString());
            }
            if (transactions_t == null) {
                System.out.println("No transactions for this date");
                this.transactionsPanel.removeAll();
                this.transactionsPanel.revalidate();
                return;
            }
            System.out.println("Found transactions : " + transactions_t.size());
            transactionsLabel = new JLabel[transactions_t.size()];
            this.transactionsPanel.removeAll();
            GridBagConstraints gbc = new GridBagConstraints();
            gbc.fill = GridBagConstraints.HORIZONTAL;
            gbc.insets = new Insets(5, 4, 5, 4);

            row = 0;
            gbc.gridx = 1;
            this.transactionsPanel.add(new JLabel("Transactions:"), gbc);
            for (int j = 0; j < transactions_t.size(); j++) {
                Transaction t = transactions_t.get(j);
                transactionsLabel[j] = new JLabel(t.toString());
                gbc.gridy = j+1;
                this.transactionsPanel.add(transactionsLabel[j], gbc);
            }
            this.transactionsPanel.revalidate();
            this.transactionsPanel.repaint();
            super.revalidate();
            super.repaint();
        });

        backButton.addActionListener(e -> {
            bankController.openManagerOverviewPage();
        });

        super.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(10, 10, 10, 10);

        gbc.gridx = 0;
        row = 0;

        this.transactionsPanel.setLayout(new GridBagLayout());

        addCompLine(new JLabel("Select Date:"));
        addCompLine(dateComboBox);
        addCompLine(viewButton);
        addCompLine(this.transactionsPanel);
        addCompLine(backButton);
    }

    public ManagerTransactionsView() {
        panelFunction();
    }

    public void updateDate() {
        panelFunction();
    }
}