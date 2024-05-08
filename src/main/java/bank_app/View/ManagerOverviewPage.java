package bank_app.view;

import javax.swing.*;
import java.awt.*;

public class ManagerOverviewPage extends ATMPage {
 

    private JButton backButton;
    private JButton viewOrAddStocksButton;
    private JButton viewTransactionsButton;

    public ManagerOverviewPage() {        

        backButton = new JButton("Sign Out");
        viewOrAddStocksButton = new JButton("View or Add Stocks");
        viewTransactionsButton = new JButton("View all Transactions");

        backButton.addActionListener(e -> {
            bankController.signOut();
        });

        viewOrAddStocksButton.addActionListener(e -> {
            bankController.openViewAndCreateStocksPage();
        });

        viewTransactionsButton.addActionListener(e -> {
            bankController.openManagerTransactionsViewPage();
        });

        super.setLayout(new GridBagLayout());
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(5, 4, 5, 4);

        gbc.gridx = 0;
        row = 0;

        addCompLine(new JLabel("Manager Overview"));
        addCompLine(viewOrAddStocksButton);
        addCompLine(viewTransactionsButton);
        addCompLine(backButton);

    }

}
