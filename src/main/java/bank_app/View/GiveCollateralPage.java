package bank_app.view;

import bank_app.*;

import java.awt.*;
import javax.swing.*;

public class GiveCollateralPage extends ATMPage {

    private JLabel collateralLabel;
    private JTextField collateralField;
    private JButton collateralButton;
    private JButton backButton;
    private JComboBox<String> collateralType;

    public GiveCollateralPage(Customer customer) {
        collateralLabel = new JLabel("Enter the amount of collateral you would like to give:");
        collateralField = new JTextField(10);
        collateralButton = new JButton("Give Collateral");
        backButton = new JButton("Back");
        String[] collateralTypes = {"Gold", "Real Estate", "Bonds"};
        collateralType = new JComboBox<String>(collateralTypes);
        collateralButton.addActionListener(e -> {
            System.out.println("Collateral Type: " + collateralType.getSelectedItem());
            String collateralTypeText = (String)collateralType.getSelectedItem();
            String collateralAmount = collateralField.getText();
            double amount;
            try {
                amount = Double.parseDouble(collateralAmount);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Please enter a valid amount.");
                return;
            }
            if (amount <= 0) {
                JOptionPane.showMessageDialog(this, "Please enter a positive amount.");
                return;
            }
            bankController.giveCollateral(customer, collateralTypeText, amount);
            bankController.openCustomerOverviewPage();
        });

        backButton.addActionListener(e -> {
            bankController.openCustomerOverviewPage();
        });

        super.setLayout(new GridBagLayout());

        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;
        addCompLine(collateralLabel);
        addCompLine(collateralField);
        addCompLine(collateralType);
        addCompLine(collateralButton);
        addCompLine(backButton);
    }
    
}
