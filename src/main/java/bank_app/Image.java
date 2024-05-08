package bank_app;

import javax.swing.*;
import java.awt.*;
import java.awt.image.*;
import javax.imageio.ImageIO;
import java.io.File;
import java.io.IOException;

public class Image extends JLabel {
    
    public Image(String path) {
        BufferedImage myPicture;
        try {
            myPicture = ImageIO.read(new File(path));
            this.setIcon(new ImageIcon(myPicture));
            System.out.println("Image loaded successfully");
        } catch (IOException e) {
            System.out.println("Error: Image not found or path is incorrect.");
            e.printStackTrace();
        }
    }
    
}
