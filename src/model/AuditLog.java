package model;

import java.util.ArrayList;
import java.util.List;

public class AuditLog {
    private List<String> logs;

    public AuditLog() {
        this.logs = new ArrayList<>();
    }

    // Method to add a log entry
    public void addLog(String logEntry) {
        logs.add(logEntry);
        System.out.println("Log added: " + logEntry);
    }

    // Method to retrieve all log entries
    public List<String> getLogs() {
        return new ArrayList<>(logs);  // Return a copy to prevent external modification
    }

    // Method to clear all log entries
    public void clearLogs() {
        logs.clear();
        System.out.println("All log entries cleared.");
    }
}
