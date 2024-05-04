package view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class NewAccountPanel extends JPanel {
    private JTextField firstNameField, lastNameField, mobileField, emailField, addressField;
    private JFormattedTextField dobField;
    private JButton submitButton, cancelButton;

    public NewAccountPanel() {
        setLayout(new GridLayout(7, 2, 10, 10)); // 7 rows for inputs and buttons, 2 columns

        // Add fields with labels
        add(new JLabel("First Name:"));
        firstNameField = new JTextField();
        add(firstNameField);

        add(new JLabel("Last Name:"));
        lastNameField = new JTextField();
        add(lastNameField);

        add(new JLabel("Date of Birth (YYYY-MM-DD):"));
        dobField = new JFormattedTextField(new java.text.SimpleDateFormat("yyyy-MM-dd"));
        add(dobField);

        add(new JLabel("Mobile Number:"));
        mobileField = new JTextField();
        add(mobileField);

        add(new JLabel("Email:"));
        emailField = new JTextField();
        add(emailField);

        add(new JLabel("Address:"));
        addressField = new JTextField();
        add(addressField);

        // Add buttons
        submitButton = new JButton("Submit");
        submitButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                submitForm();
            }
        });
        add(submitButton);

        cancelButton = new JButton("Cancel");
        cancelButton.addActionListener(e -> clearForm());
        add(cancelButton);
    }

    private void submitForm() {
        String firstName = firstNameField.getText();
        String lastName = lastNameField.getText();
        String dob = dobField.getText(); // Convert to date as needed
        String mobile = mobileField.getText();
        String email = emailField.getText();
        String address = addressField.getText();

        // Here, you would normally pass this data to the controller to create a new account
        System.out.println("Submitted with: " + firstName + ", " + lastName + ", " + dob + ", " + mobile + ", " + email + ", " + address);
    }

    private void clearForm() {
        // Clear all fields
        firstNameField.setText("");
        lastNameField.setText("");
        dobField.setText("");
        mobileField.setText("");
        emailField.setText("");
        addressField.setText("");
    }
}
