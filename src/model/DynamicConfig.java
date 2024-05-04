package model;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class DynamicConfig {
    private Properties settings;

    public DynamicConfig() {
        this.settings = new Properties();
        try {
            loadSettings();
        } catch (IOException e) {
            System.err.println("Error loading configuration settings: " + e.getMessage());
        }
    }

    private void loadSettings() throws IOException {
        // Specify the path to your properties file
        String configFilePath = "path/to/your/config.properties";
        
        // Load the properties file
        try (InputStream input = new FileInputStream(configFilePath)) {
            settings.load(input);
            System.out.println("Configuration settings loaded successfully.");
        } catch (IOException ex) {
            System.err.println("Failed to load configuration settings: " + ex.getMessage());
            throw ex; // Re-throw the exception to handle it in the constructor or caller
        }
    }

    public void updateSetting(String key, String value) {
        settings.setProperty(key, value);
        System.out.println("Updated setting: " + key + " -> " + value);
    }

    public String getSetting(String key) {
        return settings.getProperty(key);
    }
}

