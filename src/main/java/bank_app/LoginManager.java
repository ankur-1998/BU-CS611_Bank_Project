package bank_app;

import java.util.*;

public class LoginManager {
    
    List<Profile> profiles;
    Bank bank = Bank.getInstance();

    public LoginManager(){
        profiles = bank.getProfiles();
    }

    public Profile login(String username, String password){
        for(Profile profile : this.profiles){
            if(profile.username.equals(username) && profile.password.equals(password)){
                return profile;
            }
        }
        return null;
    }
}
