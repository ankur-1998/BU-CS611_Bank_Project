package bank_app.view;

import bank_app.*;

import java.awt.*;
import javax.swing.*;

public class NewLoanAccountPage extends ATMPage {

    private JLabel loanAmountLabel;
    private JTextField loanAmount;
    private JLabel collateralTypeLabel;
    private JLabel collateralType;
    private JLabel collateralValueLabel;
    private JLabel collateralValue;
    private JLabel maxLoanAmountLabel;
    private JButton backButton;
    private JButton submitButton;

    public NewLoanAccountPage(Customer customer) {

        Collateral collateral = customer.getCollateral();

        loanAmountLabel = new JLabel("Loan Amount:");
        loanAmount = new JTextField(10);
        collateralTypeLabel = new JLabel("Collateral Type:");
        collateralType = new JLabel(collateral.getType());
        collateralValueLabel = new JLabel("Collateral Value:");
        collateralValue = new JLabel(String.valueOf(collateral.getValue()));
        maxLoanAmountLabel = new JLabel("Max Loan Amount: " + customer.getLoanLimit());
        backButton = new JButton("Back");
        submitButton = new JButton("Submit");

        backButton.addActionListener(e -> {
            bankController.openCustomerOverviewPage();
        });

        submitButton.addActionListener(e -> {
            String amountText = loanAmount.getText();
            double amount = 0;
            try {
                amount = Double.parseDouble(amountText);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Please enter a valid amount.");
                return;
            }
            if (amount > customer.getLoanLimit()) {
                JOptionPane.showMessageDialog(this, "Loan amount exceeds limit.");
                return;
            }
            if (amount <= 0) {
                JOptionPane.showMessageDialog(this, "Loan amount must be greater than 0.");
                return;
            }
            int ret = customer.getLoan(amount);
            if (ret == 0) {
                JOptionPane.showMessageDialog(this, "Loan request successful.");
            } else if (ret == 1) {
                JOptionPane.showMessageDialog(this, "Loan request failed. Collateral value is insufficient.");
            }
            bankController.openCustomerOverviewPage();
        });

        super.setLayout(new GridBagLayout());
        gbc.fill = GridBagConstraints.HORIZONTAL;

        addCompLine(loanAmountLabel);
        addCompLine(loanAmount);
        addCompLine(collateralTypeLabel);
        addCompLine(collateralType);
        addCompLine(collateralValueLabel);
        addCompLine(collateralValue);
        addCompLine(maxLoanAmountLabel);
        addCompLine(backButton);
        addCompLine(submitButton);
    }
    
}
