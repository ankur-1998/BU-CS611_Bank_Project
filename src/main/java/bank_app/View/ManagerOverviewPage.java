package bank_app.view;

import bank_app.*;
import javax.swing.*;
import java.awt.*;

import java.util.List;
import java.util.ArrayList;

public class ManagerOverviewPage extends ATMPage {
 

    private JButton backButton;
    private JButton viewOrAddStocksButton;

    public ManagerOverviewPage() {        

        backButton = new JButton("Sign Out");
        viewOrAddStocksButton = new JButton("View or Add Stocks");

        backButton.addActionListener(e -> {
            bankController.signOut();
        });

        viewOrAddStocksButton.addActionListener(e -> {
            bankController.openViewAndCreateStocksPage();
        });

        super.setLayout(new GridBagLayout());
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(5, 4, 5, 4);

        gbc.gridx = 0;
        row = 0;

        addCompLine(new JLabel("Manager Overview"));
        addCompLine(viewOrAddStocksButton);
        addCompLine(backButton);

    }

}
