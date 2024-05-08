package bank_app.view;

import bank_app.*;
import bank_app.Date;
import javax.swing.*;
import java.awt.*;

import java.util.List;
import java.util.HashMap;


// This class will ask for a date using drop down and get all Transactions for that date and print that
// The dates are stored as keys in Bank.transactionsMap HashMap
public class ManagerTransactionsView extends ATMPage {

    private JComboBox<String> dateComboBox;
    private JButton viewButton = new JButton("View");
    private JButton backButton = new JButton("Back");
    private JLabel[] transactionsLabel;
    private HashMap<Date, List<Transaction>> transactionsMap;

    public ManagerTransactionsView() {
        transactionsMap = bank.getTransactionsMap();
        String[] dates = transactionsMap.keySet().stream().map(Date::toString).toArray(String[]::new);
        dateComboBox = new JComboBox<String>(dates);

        viewButton.addActionListener(e -> {
            Date selectedDate = Date.fromString((String) dateComboBox.getSelectedItem());
            List<Transaction> transactions = transactionsMap.get(selectedDate);
            transactionsLabel = new JLabel[transactions.size()];
            super.setLayout(new GridBagLayout());
            GridBagConstraints gbc = new GridBagConstraints();
            gbc.fill = GridBagConstraints.HORIZONTAL;
            gbc.insets = new Insets(10, 10, 10, 10);

            row = 0;
            gbc.gridx = 0;

            addCompLine(new JLabel("Transactions for " + selectedDate.toString()));
            for (int i = 0; i < transactions.size(); i++) {
                Transaction t = transactions.get(i);
                transactionsLabel[i] = new JLabel(t.toString());
                addCompLine(transactionsLabel[i]);
            }
            addCompLine(backButton);
        });

    }
}