package model;

import java.util.ArrayList;
import java.util.List;

public class BankManager {
    private List<User> customers;

    public BankManager() {
        this.customers = new ArrayList<>();
    }

    // Adds a new customer to the bank
    public void addCustomer(User user) {
        if (!customerExists(user.getUserId())) {
            this.customers.add(user);
            System.out.println("New customer added: " + user.getName());
        } else {
            System.out.println("Customer already exists.");
        }
    }

    // Removes a customer from the bank
    public void removeCustomer(String customerId) {
        User foundUser = findCustomer(customerId);
        if (foundUser != null) {
            customers.remove(foundUser);
            System.out.println("Customer removed: " + foundUser.getName());
        } else {
            System.out.println("Customer not found.");
        }
    }

    // Updates customer information
    public void updateCustomerDetails(String customerId, String newName) {
        User user = findCustomer(customerId);
        if (user != null) {
            user.setName(newName);
            System.out.println("Customer details updated for: " + customerId);
        } else {
            System.out.println("Customer not found.");
        }
    }

    // Generates a daily transaction report
    public void generateDailyReport() {
        System.out.println("Daily transaction report generated.");
    }

    // Displays details of a specific customer
    public void viewCustomerDetails(String customerId) {
        User user = findCustomer(customerId);
        if (user != null) {
            System.out.println("Customer Details: " + user);
        } else {
            System.out.println("Customer not found.");
        }
    }

    // Lists all customers who owe the bank money
    public void viewAllDebtors() {
        System.out.println("Listing all customers who owe money:");
        customers.stream()
            .flatMap(user -> user.getAccounts().stream())
            .filter(account -> account instanceof LoanAccount && account.getBalance() > 0)
            .forEach(account -> System.out.println("Debtor: " + account.getAccountHolder().getName() + ", Balance: " + account.getBalance()));
    }

    // Method to update the interest rate for all savings accounts
    public void updateSavingsInterestRate(double newRate) {
        for (User user : customers) {
            for (BankAccount account : user.getAccounts()) {
                if (account instanceof SavingsAccount) {
                    ((SavingsAccount) account).setInterestRate(newRate);
                }
            }
        }
        System.out.println("Interest rates for all savings accounts updated to: " + newRate);
    }

    // Method to update the interest rate for all loan accounts
    public void updateLoanInterestRate(double newRate) {
        for (User user : customers) {
            for (BankAccount account : user.getAccounts()) {
                if (account instanceof LoanAccount) {
                    ((LoanAccount) account).setInterestRate(newRate);
                }
            }
        }
        System.out.println("Interest rates for all loan accounts updated to: " + newRate);
    }

    // Helper method to find a customer by ID
    private User findCustomer(String customerId) {
        return customers.stream()
            .filter(user -> user.getUserId().equals(customerId))
            .findFirst()
            .orElse(null);
    }

    // Helper method to check if a customer already exists
    private boolean customerExists(String customerId) {
        return findCustomer(customerId) != null;
    }
}
