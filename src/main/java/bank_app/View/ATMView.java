package bank_app.View;
import bank_app.*;
import javax.swing.*;
import java.awt.event.*;

// This class will be used to display the ATM interface
// This class is an abstract class
// It follows the View of MVC design pattern
public class ATMView extends JFrame {

    ATMPage currentPage;

    public ATMView() {
        super("ATM");
        setSize(800, 600);
        // call my function when exit button is clicked
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                Exit exit = new Exit();
            }
        });        

        setVisible(true);
    }

    public void updatePanel(ATMPage page) {
        currentPage = page;
        getContentPane().removeAll();
        add(currentPage);
        revalidate();
        repaint();
    }
}
