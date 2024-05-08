package bank_app.view;
import javax.swing.*;
import bank_app.*;
import java.awt.*;

// This class will be used to create a new customer.
public class NewCustomerView extends ATMPage{

    JLabel blankLabel;

    public NewCustomerView() {
        System.out.println("NewCustomerView created");

        int row = 0;

        super.setLayout(new GridBagLayout()); // Set GridBagLayout for the super

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(5, 4, 5, 4); // Padding around each component

        // Add Username Label and Text Field in one row
        gbc.gridx = 0;
        gbc.gridy = row;
        super.add(new JLabel("Username:"), gbc);

        gbc.gridx = 1;
        gbc.gridy = row++;
        JTextField jtfUsername = new JTextField(10);
        jtfUsername.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30)); // Set maximum height
        super.add(jtfUsername, gbc);

        // Add Password Label and Text Field in one row
        gbc.gridx = 0;
        gbc.gridy = row;
        super.add(new JLabel("Password:"), gbc);

        gbc.gridx = 1;
        gbc.gridy = row++;
        JTextField jtfPassword = new JPasswordField();
        jtfPassword.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30)); // Set maximum height
        super.add(jtfPassword, gbc);

        // Add Confirm Password Label and Text Field in one row
        gbc.gridx = 0;
        gbc.gridy = row;
        super.add(new JLabel("Confirm Password:"), gbc);

        gbc.gridx = 1;
        gbc.gridy = row++;
        JTextField jtfConfirmPassword = new JPasswordField();
        jtfConfirmPassword.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30)); // Set maximum height
        super.add(jtfConfirmPassword, gbc);

        // Name
        gbc.gridx = 0;
        gbc.gridy = row;
        super.add(new JLabel("Name:"), gbc);

        gbc.gridx = 1;
        gbc.gridy = row++;
        JTextField jtfName = new JTextField(10);
        jtfName.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30)); // Set maximum height
        super.add(jtfName, gbc);

        // Address
        gbc.gridx = 0;
        gbc.gridy = row;
        super.add(new JLabel("Address:"), gbc);

        gbc.gridx = 1;
        gbc.gridy = row++;
        JTextField jtfAddress = new JTextField(10);
        jtfAddress.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30)); // Set maximum height
        super.add(jtfAddress, gbc);

        // Phone
        gbc.gridx = 0;
        gbc.gridy = row;
        super.add(new JLabel("Phone:"), gbc);

        gbc.gridx = 1;
        gbc.gridy = row++;
        JTextField jtfPhone = new JTextField(10);
        jtfPhone.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30)); // Set maximum height
        super.add(jtfPhone, gbc);

        //Email
        gbc.gridx = 0;
        gbc.gridy = row;
        super.add(new JLabel("Email:"), gbc);

        gbc.gridx = 1;
        gbc.gridy = row++;
        JTextField jtfEmail = new JTextField(10);
        jtfEmail.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30)); // Set maximum height
        super.add(jtfEmail, gbc);

        // Add Login and Exit buttons below
        gbc.gridx = 0;
        gbc.gridy = row++;
        gbc.gridwidth = 2; // Span across 2 columns
        JButton SignUp = new JButton("Sign Up");

        // Add action listener to the login button
        SignUp.addActionListener(e -> {
            System.out.println("Sign Up button clicked");
            blankLabel.setText(""); // Clear the blank label
            // Get the username and password
            String username = jtfUsername.getText();
            String password = jtfPassword.getText();
            String name = jtfName.getText();
            String address = jtfAddress.getText();
            String phone = jtfPhone.getText();
            String email = jtfEmail.getText();
            String confirmPassword = jtfConfirmPassword.getText();

            boolean check = username.isEmpty() || password.isEmpty() || name.isEmpty() || address.isEmpty() || phone.isEmpty() || email.isEmpty() || confirmPassword.isEmpty();

            // Check if phone is a number
            try {
                Long.parseLong(phone);
            } catch (NumberFormatException ex) {
                System.out.println("Phone number must be a number");
                blankLabel.setText("Phone number must be a number");
                blankLabel.setForeground(Color.RED);
                return;
            }

            // Check if email is valid with email regex
            if (!email.matches("^[a-zA-Z0-9+_.-]+@[a-zA-Z0-9.-]+$")) {
                System.out.println("Invalid email");
                blankLabel.setText("Invalid email");
                blankLabel.setForeground(Color.RED);
                return;
            }

            // Check if password and confirm password match
            if (!password.equals(confirmPassword)) {
                System.out.println("Passwords do not match");
                blankLabel.setText("Passwords do not match");
                blankLabel.setForeground(Color.RED);
                return;
            }

            // Check if username and password are not empty
            if (check) {
                System.out.println("Fields cannot be empty");
                blankLabel.setText("Fields cannot be empty");
                blankLabel.setForeground(Color.RED);
                return;
            }

            check = bankController.checkUsername(username);

            if (!check) {
                System.out.println("Username already exists");
                blankLabel.setText("Username already exists");
                blankLabel.setForeground(Color.RED);
                return;
            }

            System.out.println("Username: " + username + " Password: " + password);

            CustomerData customerData = new CustomerData(name, address, phone, email, username, password);
            bankController.signUp(customerData, username, password);
        });

        super.add(SignUp, gbc);

        gbc.gridx = 0;
        gbc.gridy = row++;
        JButton jbtBack = new JButton("Back");
        jbtBack.addActionListener(e -> {
            System.out.println("Back button clicked");
            bankController.openWelcomePage();
        });
        super.add(jbtBack, gbc);

        blankLabel = new JLabel("");
        gbc.gridx = 0;
        gbc.gridy = row++;     
        super.add(blankLabel, gbc);
        

    }
}
