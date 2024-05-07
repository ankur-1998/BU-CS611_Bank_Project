package bank_app.View;
import javax.swing.*;
// import java.awt.event.*;
import bank_app.*;


// This class will be used to display the ATM interface
// This class is an abstract class
// It follows the View of MVC design pattern
public abstract class ATMPage extends JPanel {

    BankController bankController = BankController.getInstance();
    Bank bank = Bank.getInstance();

}
