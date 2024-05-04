package model;

import java.util.logging.Logger;
import java.util.logging.Level;
import java.util.logging.FileHandler;
import java.util.logging.ConsoleHandler;
import java.util.logging.SimpleFormatter;
import java.io.IOException;

public class EventLogger {
    private static final Logger LOGGER = Logger.getLogger(EventLogger.class.getName());
    private static FileHandler fileHandler;
    private static ConsoleHandler consoleHandler;

    static {
        setupLogger();
    }

    private static void setupLogger() {
        try {
            // Configure the Logger with handler and formatter
            fileHandler = new FileHandler("banking_app.log", true);
            consoleHandler = new ConsoleHandler();
            
            SimpleFormatter formatter = new SimpleFormatter();
            fileHandler.setFormatter(formatter);
            consoleHandler.setFormatter(formatter);

            LOGGER.addHandler(fileHandler);
            LOGGER.addHandler(consoleHandler);
            LOGGER.setLevel(Level.ALL);
            consoleHandler.setLevel(Level.INFO); // Customize console level if required

        } catch (IOException e) {
            LOGGER.log(Level.SEVERE, "Error setting up logger handlers", e);
        }
    }

    public static void log(Level level, String message) {
        LOGGER.log(level, message);
    }

    public static void info(String message) {
        log(Level.INFO, message);
    }

    public static void warning(String message) {
        log(Level.WARNING, message);
    }

    public static void severe(String message) {
        log(Level.SEVERE, message);
    }

    public static void debug(String message) {
        log(Level.FINE, message);
    }
}
