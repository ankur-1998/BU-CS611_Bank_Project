package bank_app;

import java.io.Serializable;

public class Profile implements Serializable {
    private String username;
    private String password;
    private int userId;
    User user;

    public Profile(String username, String password, int userId) {
        this.username = username;
        this.password = password;
        this.userId = userId;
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
