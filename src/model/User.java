package model;

import java.util.ArrayList;
import java.util.List;

public class User {
    private String userId;
    private String name;
    private String email; // Added email for contact purposes
    private List<BankAccount> accounts;

    public User(String userId, String name, String email) {
        this.userId = userId;
        this.name = name;
        this.email = email;
        this.accounts = new ArrayList<>();
    }

    // Getters and setters for user properties
    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public List<BankAccount> getAccounts() {
        return accounts;
    }

    // Method to add an account to the user
    public void addAccount(BankAccount account) {
        accounts.add(account);
    }

    // Method to remove an account from the user
    public boolean removeAccount(BankAccount account) {
        return accounts.remove(account);
    }

    @Override
    public String toString() {
        return "User{" +
               "userId='" + userId + '\'' +
               ", name='" + name + '\'' +
               ", email='" + email + '\'' +
               ", accounts=" + accounts.size() +
               '}';
    }
}
