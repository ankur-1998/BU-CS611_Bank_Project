package model;

import java.util.HashMap;
import java.util.Map;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;

public class AuthenticationManager {
    private Map<String, String> userCredentials; // stores usernames and password hashes

    public AuthenticationManager() {
        this.userCredentials = new HashMap<>();
    }

    // Register a new user with a username and password
    public boolean registerUser(String username, String password) {
        if (username == null || password == null || userCredentials.containsKey(username)) {
            return false; // Username is null, password is null or user already exists
        }
        String hashedPassword = hashPassword(password);
        userCredentials.put(username, hashedPassword);
        return true;
    }

    // Verify login credentials
    public boolean login(String username, String password) {
        String storedPasswordHash = userCredentials.get(username);
        if (storedPasswordHash == null) {
            return false; // User not found
        }
        String hashedPassword = hashPassword(password);
        return storedPasswordHash.equals(hashedPassword);
    }

    // Hash a password using SHA-256
    private String hashPassword(String password) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hash = digest.digest(password.getBytes());
            return Base64.getEncoder().encodeToString(hash);
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("Failed to hash password", e);
        }
    }
}

