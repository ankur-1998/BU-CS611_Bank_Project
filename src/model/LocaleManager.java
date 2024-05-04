package model;

import java.util.Locale;
import java.util.ResourceBundle;

public class LocaleManager {
    private ResourceBundle messages;

    public LocaleManager(Locale locale) {
        loadResourceBundle(locale);
    }

    private void loadResourceBundle(Locale locale) {
        // Assuming the base name of the resource bundle is 'Messages'
        // ResourceBundle files should be named Messages_en_US.properties, Messages_de_DE.properties, etc.
        messages = ResourceBundle.getBundle("Messages", locale);
    }

    public String getMessage(String key) {
        return messages.getString(key);
    }

    // Optional: Method to change the locale dynamically
    public void changeLocale(Locale newLocale) {
        loadResourceBundle(newLocale);
        System.out.println("Locale changed to " + newLocale.toString());
    }
}
