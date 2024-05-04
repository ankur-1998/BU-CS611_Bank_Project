package model;

import java.io.*;
import java.nio.file.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class DataBackupManager {
    private String backupDirectoryPath;

    public DataBackupManager(String backupDirectoryPath) {
        this.backupDirectoryPath = backupDirectoryPath;
        ensureBackupDirectoryExists();
    }

    // Ensure the backup directory exists
    private void ensureBackupDirectoryExists() {
        try {
            Files.createDirectories(Paths.get(backupDirectoryPath));
            System.out.println("Backup directory checked/created.");
        } catch (IOException e) {
            System.err.println("Failed to create backup directory: " + e.getMessage());
        }
    }

    // Method to perform data backup
    public void backupData() {
        // Example: Backing up a hypothetical data file
        String dataFilePath = "path/to/your/datafile.txt"; // Specify the path of actual data file
        String backupFileName = getBackupFileName();
        Path source = Paths.get(dataFilePath);
        Path destination = Paths.get(backupDirectoryPath, backupFileName);

        try {
            Files.copy(source, destination, StandardCopyOption.REPLACE_EXISTING);
            System.out.println("Data backed up successfully to " + destination.toString());
        } catch (IOException e) {
            System.err.println("Failed to backup data: " + e.getMessage());
        }
    }

    // Method to restore data
    public void restoreData(String backupFileName) {
        Path source = Paths.get(backupDirectoryPath, backupFileName);
        Path destination = Paths.get("path/to/your/datafile.txt"); // Restore to original location

        try {
            Files.copy(source, destination, StandardCopyOption.REPLACE_EXISTING);
            System.out.println("Data restored successfully from " + source.toString());
        } catch (IOException e) {
            System.err.println("Failed to restore data: " + e.getMessage());
        }
    }

    // Helper method to generate a backup file name based on date and time
    private String getBackupFileName() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMddHHmmss");
        return "backup_" + LocalDateTime.now().format(formatter) + ".txt";
    }
}
