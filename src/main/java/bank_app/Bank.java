package bank_app;
import java.io.Serializable;

import java.util.*;
// This is a singleton class that represents a bank.
public class Bank implements Serializable {

    private static final long serialVersionUID = 1L;
    
    // Singleton constructor
    private static Bank instance = null;
    private List<Profile> profiles = new ArrayList<Profile>();
    // Create hashmap to store customer data
    private HashMap<Integer, Customer> customersMap = new HashMap<Integer, Customer>();

    private Bank() {
        DataManager dataManager = new DataManager();
        profiles = dataManager.GetLoginProfiles();
        this.setProfileList(profiles);
    }

    public static Bank getInstance() {
        if (instance == null) {
            // Check if the bank object has been serialized before
            DataManager dataManager = new DataManager();
            Bank bank = dataManager.loadBankObject();
            if (bank != null) {
                System.out.println("Bank object loaded from file.");
                instance = bank;
            } else {
                System.out.println("Creating new bank object.");
                instance = new Bank();
            }
        }
        return instance;
    }

    public void setProfileList(List<Profile> profiles) {
        this.profiles = profiles;
    }

    public List<Profile> getProfiles() {
        return profiles;
    }

    public void addProfile(Profile profile) {
        profiles.add(profile);
    }

    public void addCustomer(Customer customer) {
        customersMap.put(customer.customerId, customer);
    }

    public Customer getCustomer(int customerId) {
        return customersMap.get(customerId);
    }

    public HashMap<Integer, Customer> getCustomersMap() {
        return customersMap;
    }
}
