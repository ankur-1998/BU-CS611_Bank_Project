package view;

import javax.swing.*;
import java.awt.*;

public class LoginPanel extends JPanel {
    private JTextField userField;
    private JPasswordField passField;
    private JButton loginButton;
    private JFrame parentFrame;

    public LoginPanel(JFrame parent) {
        this.parentFrame = parent;
        setLayout(new GridLayout(3, 2)); // Simple grid layout

        add(new JLabel("Username:"));
        userField = new JTextField();
        add(userField);

        add(new JLabel("Password:"));
        passField = new JPasswordField();
        add(passField);

        loginButton = new JButton("Login");
        loginButton.addActionListener(e -> performLogin());
        add(loginButton);
    }

    private void performLogin() {
        String username = userField.getText();
        char[] password = passField.getPassword();
        // Authenticate and switch to dashboard panel if successful
        System.out.println("Authentication logic needed here");
    }
}

