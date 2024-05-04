package model;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigurationManager {
    private static final String CONFIG_FILE_PATH = "config.properties";
    private Properties configProps;

    public ConfigurationManager() {
        configProps = new Properties();
        loadProperties();
    }

    // Load properties from the configuration file
    private void loadProperties() {
        try (FileInputStream fis = new FileInputStream(CONFIG_FILE_PATH)) {
            configProps.load(fis);
            System.out.println("Configuration properties loaded successfully.");
        } catch (IOException e) {
            System.err.println("Failed to load configuration properties: " + e.getMessage());
        }
    }

    // Save properties back to the configuration file
    public void saveProperties() {
        try (FileOutputStream fos = new FileOutputStream(CONFIG_FILE_PATH)) {
            configProps.store(fos, "Updated configuration properties");
            System.out.println("Configuration properties saved successfully.");
        } catch (IOException e) {
            System.err.println("Failed to save configuration properties: " + e.getMessage());
        }
    }

    // Get a property value by key
    public String getProperty(String key) {
        return configProps.getProperty(key);
    }

    // Set a property value by key
    public void setProperty(String key, String value) {
        configProps.setProperty(key, value);
    }
}
