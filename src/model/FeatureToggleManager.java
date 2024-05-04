package model;

import java.io.FileOutputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

public class FeatureToggleManager {
    private Map<String, Boolean> featureToggles;
    private String configFile = "path/to/feature-toggles.properties";

    public FeatureToggleManager() {
        this.featureToggles = new HashMap<>();
        loadFeatureToggles();
    }

    private void loadFeatureToggles() {
        Properties props = new Properties();
        try (FileInputStream fis = new FileInputStream(configFile)) {
            props.load(fis);
            props.forEach((key, value) -> featureToggles.put((String) key, Boolean.parseBoolean((String) value)));
            System.out.println("Feature toggles loaded successfully.");
        } catch (IOException e) {
            System.err.println("Failed to load feature toggles from configuration file: " + e.getMessage());
        }
    }

    public boolean isFeatureEnabled(String featureName) {
        return featureToggles.getOrDefault(featureName, false);
    }

    public void setFeatureToggle(String featureName, boolean isEnabled) {
        featureToggles.put(featureName, isEnabled);
        System.out.println("Feature toggle for " + featureName + " set to " + isEnabled);
    }

    // Corrected method to save changes back to the properties file
    public void saveFeatureToggles() {
        Properties props = new Properties();
        featureToggles.forEach((key, value) -> props.put(key, value.toString()));
        try (FileOutputStream fos = new FileOutputStream(configFile)) {
            props.store(fos, "Updated feature toggles");
            System.out.println("Feature toggles saved successfully.");
        } catch (IOException e) {
            System.err.println("Failed to save feature toggles: " + e.getMessage());
        }
    }
}
