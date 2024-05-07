package bank_app;

public class Exit {
    public Exit() {
    }

    public static void exit(){
        Bank bank = Bank.getInstance();
        
        DataManager dataManager = new DataManager();
        dataManager.saveBankObject(bank);

        System.exit(0);
    }
}
