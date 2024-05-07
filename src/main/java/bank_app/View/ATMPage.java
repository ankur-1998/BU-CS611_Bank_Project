package bank_app.view;
import javax.swing.*;
// import java.awt.event.*;
import java.awt.*;
import bank_app.*;


// This class will be used to display the ATM interface
// This class is an abstract class
// It follows the View of MVC design pattern
public abstract class ATMPage extends JPanel {

    BankController bankController = BankController.getInstance();
    Bank bank = Bank.getInstance();
    GridBagConstraints gbc = new GridBagConstraints();

    int row = 0;

    protected void addCompLine(Component component){
        gbc.gridy = row;
        super.add(component, gbc);
        row++;
    }

    protected void addComp(Component component){
        gbc.gridy = row;
        super.add(component, gbc);
    }

}
