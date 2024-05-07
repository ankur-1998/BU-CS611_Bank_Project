package bank_app.view;
import javax.swing.*;
import bank_app.*;
import java.awt.*;
// This class will be used to control the login view.
public class LoginView extends ATMPage {

    BankController bankController;
    JLabel blankLabel;

    public LoginView() {
        System.out.println("LoginView created");
        bankController = BankController.getInstance();

        super.setLayout(new GridBagLayout()); // Set GridBagLayout for the super

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(5, 4, 5, 4); // Padding around each component

        // Add Username Label and Text Field in one row
        gbc.gridx = 0;
        gbc.gridy = 1;
        super.add(new JLabel("Username:"), gbc);

        gbc.gridx = 1;
        gbc.gridy = 1;
        JTextField jtfUsername = new JTextField(10);
        jtfUsername.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30)); // Set maximum height
        super.add(jtfUsername, gbc);

        // Add Password Label and Text Field in one row
        gbc.gridx = 0;
        gbc.gridy = 2;
        super.add(new JLabel("Password:"), gbc);

        gbc.gridx = 1;
        gbc.gridy = 2;
        JTextField jtfPassword = new JPasswordField();
        jtfPassword.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30)); // Set maximum height
        super.add(jtfPassword, gbc);

        // Add Login and Exit buttons below
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2; // Span across 2 columns
        JButton jbtLogin = new JButton("Login");

        // Add action listener to the login button
        jbtLogin.addActionListener(e -> {
            System.out.println("Login button clicked");
            blankLabel.setText(""); // Clear the blank label
            // Get the username and password
            String username = jtfUsername.getText();
            String password = jtfPassword.getText();

            // Check if username and password are not empty
            if (username.isEmpty() || password.isEmpty()) {
                System.out.println("Username and Password cannot be empty");
                // Update the blank label with an error message
                blankLabel.setText("Username or Password cannot be empty");
                // Set the color of the label to red
                blankLabel.setForeground(Color.RED);
                return;
            }

            System.out.println("Username: " + username + " Password: " + password);
            bankController.login(username, password);
        });

        super.add(jbtLogin, gbc);

        gbc.gridx = 0;
        gbc.gridy = 4;
        JButton jbtBack = new JButton("Back");
        super.add(jbtBack, gbc);

        jbtBack.addActionListener(e -> {
            System.out.println("Back button clicked");
            bankController.openWelcomePage();
        });

        blankLabel = new JLabel("");
        gbc.gridx = 0;
        gbc.gridy = 5;     
        super.add(blankLabel, gbc);
    }

    public void wrongLogin() {
        blankLabel.setText("Wrong username or password");
        blankLabel.setForeground(Color.RED);
    }
}