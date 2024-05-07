package bank_app;

import java.util.*;
import java.io.*;

// This class will be used to manage the data.
public class DataManager {

    public Bank loadBankObject() {
        String filename = Constants.BANK_SER_FILE;
        Bank bank = null;
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename))) {
            bank = (Bank) ois.readObject();
            System.out.println("Bank object deserialized successfully.");
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
        return bank;
    }

    public void saveBankObject(Bank bank) {
        String filename = Constants.BANK_SER_FILE;
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))) {
            oos.writeObject(bank);
            System.out.println("Bank object serialized successfully.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    public List<Profile> GetLoginProfiles(){

        File file = new File("./bank_app/data/userProfiles.csv");
        List<Profile> profiles = new ArrayList<>();
    
        try (Scanner scanner = new Scanner(file)) {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                String[] parts = line.split(",");
                if (parts.length == 2) { // Ensure the line has both username and password
                    String username = parts[0];
                    String password = parts[1];
                    String userId = parts[2];
                    int userIdInt = Integer.parseInt(userId);
                    Profile profile = new Profile(username, password, userIdInt);
                    profiles.add(profile);
                } else {
                    System.err.println("Invalid line format: " + line);
                }
            }
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
    
        return profiles;
    }

    public void SaveLoginProfiles(List<Profile> profiles) {
        System.out.println("Saving login profiles");
        try {
            FileWriter writer = new FileWriter("./bank_app/data/userProfiles.csv", false);
            for (Profile profile : profiles) {
                String username = profile.getUsername();
                String password = profile.getPassword();
                String userId = Integer.toString(profile.getUserId());
                writer.write(username + "," + password + "," + userId + "\n");
            }
            writer.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // public void SaveCustomerData(HashMap<Integer, Customer> customersMap) {
    //     // Create a new file for each customer
    //     for (Customer customer : customersMap.values()) {
    //         try {
    //             FileWriter writer = new FileWriter("./bank_app/data/customerData/" + customer.customerId + ".csv", false);
    //             CustomerData customerData = customer.getCustomerData();
    //             String name = customerData.getName();
    //             String email = customerData.getEmail();
    //             String phone = customerData.getPhone();
    //             String address = customerData.getAddress();

    //             writer.write(customer.customerData.name + "," + customer.customerData.address + "," + customer.customerData.phone + "\n");
    //             writer.close();
    //         } catch (IOException e) {
    //             e.printStackTrace();
    //         }
    //     }
        
        
        
    //     try {
    //         FileWriter writer = new FileWriter("./bank_app/data/customerData.csv", false);
    //         for (Customer customer : customersMap.values()) {
    //             writer.write(customer.customerId + "," + customer.customerData.name + "," + customer.customerData.address + "," + customer.customerData.phone + "\n");
    //         }
    //         writer.close();
    //     } catch (IOException e) {
    //         e.printStackTrace();
    //     }
    // }
}
