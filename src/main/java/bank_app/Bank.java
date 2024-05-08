package bank_app;
import java.io.Serializable;

import java.util.*;
// This is a singleton class that represents a bank.
public class Bank implements Serializable {

    private static final long serialVersionUID = 1L;
    
    private static Bank instance = null;
    private List<Profile> profiles = new ArrayList<Profile>();
    private HashMap<Integer, Customer> customersMap = new HashMap<Integer, Customer>();
    private HashMap<Integer, Account> accountsMap = new HashMap<Integer, Account>();
    private HashMap<String, List<Transaction>> transactionsMap = new HashMap<String, List<Transaction>>();
    private List<Stock> stocksList = new ArrayList<Stock>();

    private Bank() {
        DataManager dataManager = new DataManager();
        profiles = dataManager.GetLoginProfiles();
        System.out.println("Bank object created.");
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

    public void addAccount(Account account, int accountNumber) {
        accountsMap.put(accountNumber, account);
    }

    public Account getAccount(int accountNumber) {
        return accountsMap.get(accountNumber);
    }

    public HashMap<Integer, Account> getAccountsMap() {
        return accountsMap;
    }

    public void addTransaction(Transaction transaction) {
        String transactionDate = transaction.getDate().toString();
        List<Transaction> transactions = transactionsMap.get(transactionDate);
        if (transactions == null) {
            transactions = new ArrayList<Transaction>();
            transactionsMap.put(transactionDate, transactions);
        }
        transactions.add(transaction);
    }

    public List<Transaction> getTransactions(Date transactionDate) {
        String transactionDateString = transactionDate.toString();
        return transactionsMap.get(transactionDateString);
    }

    public HashMap<String, List<Transaction>> getTransactionsMap() {
        return transactionsMap;
    }

    public List<Stock> getStocksList() {
        return stocksList;
    }

    public Stock getStock(String stockSymbol) {
        for (Stock stock : stocksList) {
            if (stock.getSymbol().equals(stockSymbol)) {
                return stock;
            }
        }
        return null;
    }

    public void addStock(Stock stock) {
        stocksList.add(stock);
    }
}
