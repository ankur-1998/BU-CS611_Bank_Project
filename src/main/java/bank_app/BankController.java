package bank_app;

import java.util.*;

import bank_app.view.*;

import java.io.Serializable;

// This class will be used to control the bank.
public final class BankController implements Serializable{

    ATMView atmView;
    Bank bank = Bank.getInstance();
    Profile currentProfile;

    // Make the constructor private to prevent instantiation
    private BankController() {
        DataManager dataManager = new DataManager();
        dataManager.SaveLoginProfiles(bank.getProfiles());
        CurDate.getInstance().startTime();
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
            if (loginSuccess.getUsername().equals("admin")) {
                openManagerOverviewPage();
                return;
            }
            openCustomerOverviewPage();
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
        List<Profile> profiles = bank.getProfiles();
        System.out.println("profile size: " + profiles.size());
        for (Profile profile : profiles) {
            String profileUsername = profile.getUsername();
            System.out.println("Checking username: " + profileUsername);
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

    public void openCustomerOverviewPage() {
        CustomerOverviewPage customerOverviewPage = new CustomerOverviewPage();
        atmView.updatePanel(customerOverviewPage);
    }

    public int openAccount(String accountType) {
        AccountFactory accountFactory = new AccountFactory();
        Customer customer = getCurrentCustomer();        
        int ret_value = accountFactory.createAccount(accountType, customer);
        return ret_value;
    }

    public void deposit(Account account, double amount) {
        account.deposit(amount);
    }

    public void withdraw(Account account, double amount) {
        account.withdraw(amount);
        System.out.println("Withdrawing amount: " + amount);
    }

    public int transfer(Account fromAccount, Account toAccount, double amount) {
        double getMoney = fromAccount.transferToAccount(amount, toAccount);
        if (getMoney == 0) {
            System.out.println("Amount exceeds withdrawal limit");
            return 1;
        }
        System.out.println("Transferring amount: " + amount);
        toAccount.transferFromAccount(getMoney, fromAccount);
        return 0;
    }

    public void openDepositPage(Account account) {
        DepositPage depositPage = new DepositPage(account);
        atmView.updatePanel(depositPage);
    }

    public void openWithdrawPage(Account account) {
        WithdrawPage withdrawPage = new WithdrawPage(account);
        atmView.updatePanel(withdrawPage);
    }

    public void openAccountInformationPage(Account account) {
        AccountInformationPage accountInformationPage = new AccountInformationPage(account);
        atmView.updatePanel(accountInformationPage);
    }

    public void openTransferPage(Account fromAccount) {
        TransferPage transferPage = new TransferPage(fromAccount);
        atmView.updatePanel(transferPage);
    }

    public void openWelcomePage() {
        WelcomeView welcomeView = new WelcomeView();
        atmView.updatePanel(welcomeView);
    }

    public void showCollateralPage(Customer customer) {
        ViewCollateralPage collateralPage = new ViewCollateralPage(customer);
        atmView.updatePanel(collateralPage);
    }

    public void openGiveCollateralPage(Customer customer) {
        GiveCollateralPage giveCollateralPage = new GiveCollateralPage(customer);
        atmView.updatePanel(giveCollateralPage);
    }

    public void openNewLoanAccountPage(Customer customer) {
        NewLoanAccountPage loanAccountPage = new NewLoanAccountPage(customer);
        atmView.updatePanel(loanAccountPage);
    }

    public void giveCollateral(Customer customer, String collateralType, double collateralValue) {
        // customer.setCollateral(collateral);
        Collateral collateral = new Collateral(collateralType, collateralValue);
        customer.setCollateral(collateral);
    }

    public void openViewAndCreateStocksPage() {
        ViewAndCreateStocksPage viewAndCreateStocksPage = new ViewAndCreateStocksPage();
        atmView.updatePanel(viewAndCreateStocksPage);
    }

    public void openManagerOverviewPage() {
        ManagerOverviewPage managerOverviewPage = new ManagerOverviewPage();
        atmView.updatePanel(managerOverviewPage);
    }

    public void openBuyStocksPage(Account account) {
        BuyStocksPage buyOrSellStocksPage = new BuyStocksPage(account);
        atmView.updatePanel(buyOrSellStocksPage);
    }

    public void openManagerTransactionsViewPage() {
        ManagerTransactionsView managerTransactionsViewPage = new ManagerTransactionsView();
        atmView.updatePanel(managerTransactionsViewPage);
    }

    public void openManagerCustomerViewPage() {
        ManagerCustomerView managerCustomerViewPage = new ManagerCustomerView();
        atmView.updatePanel(managerCustomerViewPage);
    }

    public void signOut() {
        currentProfile = null;
        openWelcomePage();
    }

    public void openViewStocksPage(DematAccount account) {
        ViewStocksPage viewStocksPage = new ViewStocksPage(account);
        atmView.updatePanel(viewStocksPage);
    }

    public void openSellStocksPage(DematAccount account) {
        SellStocksPage sellStocksPage = new SellStocksPage(account);
        atmView.updatePanel(sellStocksPage);
    }

    public void openViewPositionsPage(DematAccount account) {
        ViewPositionsPage viewPositionsPage = new ViewPositionsPage(account);
        atmView.updatePanel(viewPositionsPage);
    }

    
    public int buyStocks(DematAccount account, String stockSymbol, int quantity) {
        int ret_value = 0;
        
        Stock stock = bank.getStock(stockSymbol);
        if (stock == null) {
            System.out.println("Stock not found");
            return 1;
        }
        StockAsset stockAsset = new StockAsset(stock, quantity);
        account.deductStockCost(stock.getPrice() * quantity);
        account.addStockAsset(stockAsset);
        return ret_value;
    }

    public int sellStocks(DematAccount account, String stockSymbol, int quantity) {
        int ret_value = 0;
        StockAsset stockAsset = account.getStockAssets(stockSymbol);
        if (stockAsset == null) {
            System.out.println("Stock not found");
            return 1;
        }
        if (stockAsset.getQuantity() < quantity) {
            System.out.println("Not enough stocks to sell");
            return 1;
        }
        StockAsset sellStockAsset = new StockAsset(stockAsset.getStock(), quantity);
        account.removeStockAsset(sellStockAsset);
        account.addStockCost(stockAsset.getStock().getPrice() * quantity);
        return ret_value;
    }

    public TransactionIterator getTodayTransactions() {
        Date today = CurDate.getInstance();
        List<Transaction> transactions = bank.getTransactions(today);
        TransactionIterator transactionIterator = new TransactionIterator(transactions);
        return transactionIterator;
    }
}
