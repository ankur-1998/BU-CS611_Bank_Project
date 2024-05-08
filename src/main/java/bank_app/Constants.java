package bank_app;

public final class Constants {

    public static final String BANK_SER_FILE = "./bank_app/data/bank.ser";
    public static final double MIN_BALANCE_FOR_DEMAT_OPEN = 5000;
    public static final double MIN_BALANCE_FOR_DEMAT_TRANS = 2500;
    public static final double SAVING_ACCOUNT_INTEREST_RATE = 0.02f;

    public static final double LOAN_ACCOUNT_INTEREST_RATE = 0.1f;
    public static final double LOAN_TO_COLLATERAL_RATIO = 0.5f;

    public static final double CURRENT_ACCOUNT_OPEN_FEE = 1000.0f;
    public static final double SAVING_ACCOUNT_OPEN_FEE = 500.0f;
    public static final double DEMAT_ACCOUNT_OPEN_FEE = 1000.0f;
    public static final double LOAN_ACCOUNT_OPEN_FEE = 1000.0f;

    public static final double DEMAT_ACCOUNT_TRANSACTION_FEE = 50.0f;

    public static final long DATE_THREAD_SLEEP_TIME = 120 * 1000;

    public static final String[] CURRENCY_NAMES = {"USD", "EUR", "INR"};
    public static final String[] CURRENCY_SYMBOLS = {"$", "€", "₹"};
    public static final double[] CURRENCY_EXCHANGE_RATES = {1.00f, 0.93f, 83.52f};

    public static final double USD_EXCHANGE_RATE = 1.00f;
    public static final double EUR_EXCHANGE_RATE = 0.93f;
    public static final double INR_EXCHANGE_RATE = 83.52f;

    public static final String START_AUDIO_FILE_PATH = "./bank_app/audio/start.wav";
    public static final String START_IMAGE_FILE_PATH = "./bank_app/images/start.jpg";


    
}
