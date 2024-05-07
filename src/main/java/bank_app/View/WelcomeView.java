package bank_app.View;

import bank_app.*;

import javax.swing.*;
import java.awt.*;

public class WelcomeView extends ATMPage {
    
    // This class will be used to display the welcome screen
    public WelcomeView() {

        System.out.println("WelcomeView created");
        super.setLayout(new BorderLayout()); // Set BorderLayout for the frame

        super.setLayout(new GridBagLayout()); // Set GridBagLayout for the super

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(5, 5, 5, 5); // Padding around each component

        // Add Welcome Label
        gbc.gridx = 0;
        gbc.gridy = 0;

        JLabel welcomeLabel = new JLabel("Welcome to the Bank");
        super.add(welcomeLabel, gbc);

        // Add Login button
        gbc.gridx = 0;
        gbc.gridy = 1;
        JButton jbtLogin = new JButton("Login");
        super.add(jbtLogin, gbc);

        // Add Create Account button
        gbc.gridx = 0;
        gbc.gridy = 2;
        JButton jbtCreateAccount = new JButton("Create Account");
        super.add(jbtCreateAccount, gbc);

        // Add Exit button
        gbc.gridx = 0;
        gbc.gridy = 3;
        JButton jbtExit = new JButton("Exit");
        super.add(jbtExit, gbc);

        // Associate events to each button action -

        // Login button
        jbtLogin.addActionListener(e -> {
            System.out.println("Login button clicked");
            bankController.openLoginView();
        });

        // Create Account button
        jbtCreateAccount.addActionListener(e -> {
            System.out.println("Create Account button clicked");
            bankController.signUpPage();
        });

        // Exit button
        jbtExit.addActionListener(e -> {
            System.out.println("Exit button clicked");
            Exit exit = new Exit();
        });
        
    }
    
}
