package bank_app;


// This is an abstract factory class that creates customers.
public class CustomerFactory {

    Bank bank = Bank.getInstance();
    
    public int createCustomer(CustomerData customerData, String username, String password) {
        int newProfileId = bank.getProfiles().size();
        Profile profile = new Profile(username, password, newProfileId);
        Customer customer = new Customer(customerData, newProfileId);
        bank.addCustomer(customer);
        bank.addProfile(profile);
        return newProfileId;
    }   
}

