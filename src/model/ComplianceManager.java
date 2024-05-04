package model;

import java.util.ArrayList;
import java.util.List;

public class ComplianceManager {
    private List<String> auditLogs;

    public ComplianceManager() {
        this.auditLogs = new ArrayList<>();
    }

    // Method to log compliance-related actions
    public void logAction(String action) {
        auditLogs.add(action);
        System.out.println("Action logged for compliance: " + action);
    }

    // Method to get the audit log
    public List<String> getAuditLogs() {
        return new ArrayList<>(auditLogs);  // Return a copy to prevent modification
    }

    // Method to display all audit logs
    public void printAuditLogs() {
        if (auditLogs.isEmpty()) {
            System.out.println("No audit logs available.");
        } else {
            System.out.println("Audit Log:");
            auditLogs.forEach(log -> System.out.println(log));
        }
    }
}
