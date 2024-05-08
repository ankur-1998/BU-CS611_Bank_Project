package bank_app.view;

import bank_app.*;

import javax.swing.*;
import java.awt.*;


public class ViewCollateralPage extends ATMPage {

    private JLabel collateralLabel;
    private JLabel collateralValue;
    private JButton backButton;

    public ViewCollateralPage(Customer customer) {

        Collateral collateral = customer.getCollateral();

        String type = collateral.getType();
        double value = collateral.getValue();

        collateralLabel = new JLabel("Collateral Type:" + type, 10);
        collateralValue = new JLabel("Collateral Value:" + String.valueOf(value), 10);
        backButton = new JButton("Back");

        backButton.addActionListener(e -> {
            bankController.openCustomerOverviewPage();
        });

        super.setLayout(new GridBagLayout());
        gbc.fill = GridBagConstraints.HORIZONTAL;

        addCompLine(collateralLabel);
        addCompLine(collateralValue);
        addCompLine(backButton);
    }


    
}
