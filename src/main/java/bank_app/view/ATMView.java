package bank_app.view;
import bank_app.*;
import javax.swing.*;
import java.awt.event.*;
import java.awt.*;


// This class will be used to display the ATM interface
// This class is an abstract class
// It follows the View of MVC design pattern
public class ATMView extends JFrame implements DateObserver {

    ATMPage currentPage;

    public ATMView() {
        super("ATM");
        setSize(800, 600);
        // call my function when exit button is clicked
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                Exit.exit();
            }
        });        
        CurDate.getInstance().addObserver(this);
        setVisible(true);
    }

    public JPanel datePanel() {
        // Create a JPanel to hold the date
        Date date = CurDate.getInstance();
        JPanel datePanel = new JPanel();
        datePanel.setLayout(new FlowLayout(FlowLayout.RIGHT));
        JLabel dateLabel = new JLabel("Date: " + date.toString());
        datePanel.add(dateLabel);
        return datePanel;
    }

    public void updatePanel(ATMPage page) {
        currentPage = page;
        getContentPane().removeAll();
        // Add the Jpanel currentPage to the center of the JFrame
        getContentPane().add(currentPage, BorderLayout.CENTER);
        // Add the datePanel to the south of the JFrame
        getContentPane().add(datePanel(), BorderLayout.SOUTH);
        revalidate();
        repaint();
    }

    public void updateDate() {
        // Update the date on the JFrame
        System.out.println("Updating date on ATMView");
        getContentPane().remove(1);
        getContentPane().add(currentPage, BorderLayout.CENTER);
        getContentPane().add(datePanel(), BorderLayout.SOUTH);
        revalidate();
        repaint();
    }
}
