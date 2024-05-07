package bank_app;

public class Profile {
    private String username;
    private String password;
    private int userId;
    User user;

    public Profile(String username, String password, int userId) {
        this.username = username;
        this.password = password;
        this.userId = userId;
        CustomerFactory customerFactory = new CustomerFactory();
        // this.user = customerFactory.createUser();
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public int getUserId() {
        return userId;
    }

}
