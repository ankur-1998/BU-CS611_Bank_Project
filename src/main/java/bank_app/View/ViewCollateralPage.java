package bank_app.view;

import bank_app.*;

import javax.swing.*;
import java.awt.*;


public class ViewCollateralPage extends ATMPage {

    private JLabel collateralLabel;
    private JTextField collateralType;
    private JTextField collateralValue;
    private JButton backButton;

    public ViewCollateralPage(Customer customer) {

        Collateral collateral = customer.getCollateral();

        String type = collateral.getType();
        double value = collateral.getValue();

        collateralLabel = new JLabel("Collateral Type:");
        collateralType = new JTextField(type, 10);
        collateralValue = new JTextField(String.valueOf(value), 10);
        backButton = new JButton("Back");

        backButton.addActionListener(e -> {
            bankController.openCustomerOverviewPage();
        });

        super.setLayout(new GridBagLayout());
        gbc.fill = GridBagConstraints.HORIZONTAL;

        addCompLine(collateralLabel);
        addCompLine(collateralType);
        addCompLine(collateralValue);
        addCompLine(backButton);
    }


    
}
