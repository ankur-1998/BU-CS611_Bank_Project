package view;

import javax.swing.*;
import java.awt.*;

public class BankApplicationFrame extends JFrame {
    private CardLayout cardLayout;
    private JPanel mainPanel;

    public BankApplicationFrame() {
        setTitle("Bank Application");
        setSize(800, 600); // Set the initial size of the frame
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Center the window on screen

        // Set up the card layout to switch between different panels
        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        // Add the login panel initially
        mainPanel.add(new LoginPanel(this), "Login");
        mainPanel.add(new NewAccountPanel(), "NewAccount");

        // Set up the menu
        setupMenu();

        // Add the main panel to the frame
        add(mainPanel);
    }

    private void setupMenu() {
        JMenuBar menuBar = new JMenuBar();
        JMenu accountMenu = new JMenu("Account");
        JMenuItem newAccountItem = new JMenuItem("Create New Account");
        newAccountItem.addActionListener(e -> showNewAccountPanel());
        accountMenu.add(newAccountItem);

        menuBar.add(accountMenu);
        setJMenuBar(menuBar);
    }

    public void showNewAccountPanel() {
        cardLayout.show(mainPanel, "NewAccount");
    }

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            new BankApplicationFrame().setVisible(true);
        });
    }
}
