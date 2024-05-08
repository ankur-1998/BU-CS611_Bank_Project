package bank_app.view;

import bank_app.*;
import bank_app.Image;

import javax.swing.*;
import java.awt.*;
// ImageResizer



public class WelcomeView extends ATMPage {
    
    // This class will be used to display the welcome screen
    public WelcomeView() {

        System.out.println("WelcomeView created");

        super.setLayout(new GridBagLayout()); // Set GridBagLayout for the super


        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(5, 5, 5, 5); // Padding around each component

        gbc.gridx = 0;
        gbc.gridy = 0;

        // BufferedImage myPicture;
        // try {
        //     myPicture = ImageIO.read(new File(Constants.START_IMAGE_FILE_PATH));
        //     JLabel picLabel = new JLabel(new ImageIcon(myPicture));
        //     add(picLabel);
        //     System.out.println("Image loaded successfully");
        // } catch (IOException e) {
        //     System.out.println("Error: Image not found or path is incorrect.");
        //     e.printStackTrace();
        // }
        Image image = new Image(Constants.START_IMAGE_FILE_PATH);
        add(image);

        AudioPlayer audioPlayer = new AudioPlayer();
        audioPlayer.playAudio("start");

        // super.removeAll();

        // Add Welcome Label

        gbc.gridy = 1;

        JLabel welcomeLabel = new JLabel("Welcome to the Bank");
        super.add(welcomeLabel, gbc);

        // Add Login button

        gbc.gridy = 2;
        JButton jbtLogin = new JButton("Login");
        super.add(jbtLogin, gbc);

        // Add Create Account button

        gbc.gridy = 3;
        JButton jbtCreateAccount = new JButton("Create Account");
        super.add(jbtCreateAccount, gbc);

        // Add Exit button

        gbc.gridy = 4;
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
            Exit.exit();
        });
        
    }
    
}
