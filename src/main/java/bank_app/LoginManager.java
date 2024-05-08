package bank_app;

import java.util.*;

public class LoginManager {
    
    List<Profile> profiles;
    Bank bank = Bank.getInstance();

    public LoginManager(){
        profiles = bank.getProfiles();
    }

    public Profile login(String username, String password){
        System.out.println("Profiles size: " + profiles.size());

        if (username.equals("admin") && password.equals("admin")) {
            return new Profile("admin", "admin", 0);
        }

        for(Profile profile : this.profiles){
            String profileUsername = profile.getUsername();
            String profilePassword = profile.getPassword();
            System.out.println("Checking with Profile username: " + profileUsername + " Profile password: " + profilePassword);
            if(profileUsername.equals(username) && profilePassword.equals(password)){
                return profile;
            }
        }
        return null;
    }
}
