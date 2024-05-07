package bank_app;

import javax.swing.JPanel;

import bank_app.View.*;

// This class will be used to control the bank.
public final class BankController {

    ATMView atmView;
    Bank bank = Bank.getInstance();
    Profile currentProfile;

    // Make the constructor private to prevent instantiation
    private BankController() {
    }

    // Add singleton instance
    private static BankController instance = null;

    public static BankController getInstance() {
        if (instance == null) {
            instance = new BankController();
        }
        return instance;
    }

    public void startBank() {
        atmView = new ATMView();
        WelcomeView welcomeView = new WelcomeView();
        atmView.updatePanel(welcomeView);   
    }

    public void openLoginView() {
        ATMPage loginView = new LoginView();
        atmView.updatePanel(loginView);
    }

    public void login(String username, String password) {
        System.out.println("Logging in with username: " + username + " and password: " + password);
        LoginManager loginManager = new LoginManager();
        Profile loginSuccess = loginManager.login(username, password);

        if (loginSuccess!=null) {
            System.out.println("Login successful");
            currentProfile = loginSuccess;
        } else {
            System.out.println("Login failed");
            LoginView loginView = new LoginView();
            loginView.wrongLogin();
            atmView.updatePanel(loginView);
        }
    }

    public void signUpPage() {
        ATMPage newCustomerView = new NewCustomerView();
        atmView.updatePanel(newCustomerView);
    }

    public void signUp(CustomerData customerData, String username, String password) {
        System.out.println("Signing up with username: " + username + " and password: " + password);
        CustomerFactory customerFactory = new CustomerFactory();
        customerFactory.createCustomer(customerData, username, password);
        openLoginView();
    }

    public boolean checkUsername(String username) {
        for (Profile profile : bank.getProfiles()) {
            String profileUsername = profile.getUsername();
            if (profileUsername.equals(username)) {
                System.out.println("Username already exists");
                return false;
            }
        }
        return true;
    }

    public Customer getCurrentCustomer() {
        int userId = currentProfile.getUserId();
        Customer customer = bank.getCustomer(userId);
        return customer;
    }

}
