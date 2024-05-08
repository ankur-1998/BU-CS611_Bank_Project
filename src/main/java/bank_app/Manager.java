package bank_app;


// This class will be used to manage the bank.
public class Manager extends User {
    // This is the constructor for the Manager class.
    private String username = "admin";
    private String password = "admin";


    public Manager() {
        this.type = "Manager";
    }

    public String getUsername() {
        return this.username;
    }

    public String getPassword() {
        return this.password;
    }
}
