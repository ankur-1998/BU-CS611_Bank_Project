# CS 611 - Final Project
## Bank ATM
---------------------------------------------------------------------------
Name Akshaya Bali, Ankur Ankit, Abhishek Varshney
Email abali@bu.edu, anankit@bu.edu, avarshn@bu.edu

## Manager
id: admin
password: admin

## Files
---------------------------------------------------------------------------
Account.java - This is an abstract class that represents an account.

AccountFactory.java - This is an abstract factory class that creates accounts - savings account, checking account, loan account, securities/demat account

AccountOpenFee.java - This class represents the Account Opening Fees

Audio.java - This class handles reading and playing of audio files

AudioPlayer.java - This class allows adding, removing, and playing audio files by their identifiers.

Bank.java - Represents a bank

BankController.java - This class will be used to control the bank. It has methods to start the bank, handle login, signup etc.

CheckingAccount.java - This class represents a checking account.

Collateral.java - This class represents a collateral that can be used to secure a loan.

Constants.java - This is a utility class that stores all the configurations of the bank system at one place such minimum balance required to open an account, interest rates.

CurDate.java - The class extends the Date class and provides functionality to observe and update the current date. It also starts a thread to increment the date periodically.

Currency.java - This class represents currency.

CurrencyFactory.java - This is a factory class which creates different currencies (USD, INR, EUR)

Customer.java - This class represents a customer of the bank

CustomerData.java - This class stores the customer-related data such as name, password, address, contact number, and email which are collected during the bank's signup process

CustomerFactory.java - This is an abstract factory class that creates customer and its profile (username and password)

DataManager.java - This class will be used to manage (loading and saving) the data of the bank.

Date.java - This class is used to represent a date. It has day, month and year as its attributes.

DateObserver.java - All classes that need to be notified of a date change should implement this interface.

DematAccount.java - This class represents a securities/demat(dematerialized) account which deals with buying and selling of stocks

DepositTransaction.java - This class is used to represent a deposit transaction.

EUR.java - This class represents euro.

Exit.java - This class handles exit operation

Fee.java - This class represents a fee that is charged to an account.

FeeTransaction.java - This class represents the transactions related to bank service charges

Image.java - This class provides functionality for loading and displaying images from file paths

INR.java - This class represents Indian rupee.

Interest.java - This class represents the interest.

InterestTransaction.java - This class represents the interests on the savings account and loan account

Loanable.java - This interface defines methods which are required to decide if something is eligible for getting loans (eligible borrower).

LoanAccount.java - This class represents a loan account.

LoginManager.java - This class manages the Login operation to Bank system using credentials (username 
and password) 

Main.java - This class is used as a launcher of program to run the bank.java

Profile.java - This represents user profiles in the banking application. It stores information such as username, password, and user ID

Prototype.java - Classes that implement this interface provide their own implementation of the clone method to create copies of objects.

SavingAccount.java - This class represents a saving account.

Stock.java - This class is used to represent a stock.

StockAsset.java - This class represents a stock asset consisting of a stock and its quantity.

StockTransaction.java - This class is used to represent a stock transaction.

Transaction.java - This class is used to represent a transaction.

TransactionIterator.java - This class provides an iterator for iterating over a list of transactions.

TransferTransaction - This class represents the transactions which take place between different accounts

USD.java - This represents the US dollar.

WithdrawTransaction.java - This interface defines methods for objects that can be withdrawn from such as bank accounts.

Withdrawable.java - This class is used to represent a withdraw transaction.


** data folder **
bank.ser - This file saves all the Bank related data in byte stream. This file can be deserialized when starting the program.
userProfiles.csv - It saves the profile of the users (the user's username, password, and userId)

** audio folder **
Contains audio files, used to play while navigating the UI

** View folder **
ATMPage.java - This is an abstract class will be used to display the ATM interface. It follows the View of MVC design pattern

ATMView.java - This handles the ATM UI.

AccountInformationPage.java - This handles the displaying of account information of the customer.

BuyStocksPage.java - This handles UI for buying of stocks

CustomerOverviewPage.java - This handles the Customer Overview page.

DepositPage.java - This handles the deposit UI.

GiveCollateralPage.java - This handles the Collateral UI

LoginView.java - This handles the Login UI.

ManagerCustomerView.java - This handles the page where the manager can view customer information.

ManagerOverviewPage.java - This handles the Manager Overview page (View/Add Stocks, View Transactions).

ManagerTransactionsView.java - This class handles UI for View Transactions on basis of dates.

NewCustomerView.java - This handles UI for creating a new customer (Signing up).

NewLoanAccountPage.java - This handles the UI for applying for loan.

SellStocksPage.java - This handles the UI for selling of stocks.

TransferPage.java - This handles the Transfer Transactions.

ViewAndCreateStocksPage.java - This handles the UI for viewing and creating of stocks by the manager.

ViewCollateralPage.java - This handles the UI for viewing the collateral given by the customer.

ViewPositionsPage.java - This helps in viewing realized and unrealized stocks

ViewStocksPage.java - This handles the UI for viewing stocks owned by the customer.

WelcomeView.java - This class will be used to display the welcome screen.

WithdrawPage.java - This handles the UI for Withdraw Transactions.

## Notes
---------------------------------------------------------------------------
Cool Features :


1. Transfer money within accounts with different users.

2. The GUI is easy to use for the user.

3. The data created is persistent. So, if the system goes down and restarts, the data entered should be saved.

4. Auto changing date for calculating interests on accounts.

5. Manager lookup its customers details

6. Manager can look transactions on the basis of date

7. Currency conversion in Deposit and Withdraw

8. Data Validation is ensured in Login Form, Depositing, Withdrawing and opening new Securities/Demat Account.

- Minimum 5000 balance is required in savings account to open a Securities/Demat account

- Minimum 2500 balance in savings account to buy stocks

- Need Collateral to open a loan account

9. Added Images and Audio in UI

10. Design Patterns used - Singleton, Factory method, Abstract Factory, Observer, Proxy, Model View Controller, Iterator, Prototype


## Citations
---------------------------------------------------------------------------
To generate UML diagrams using IntelliJ IDE
- https://www.jetbrains.com/help/idea/class-diagram.html

Prototype Design Pattern - Creational Pattern
- https://www.geeksforgeeks.org/prototype-design-pattern/

MVC Design Pattern - Software architecture pattern
- https://www.geeksforgeeks.org/mvc-design-pattern/

## How to compile and run
---------------------------------------------------------------------------
1. Navigate to the directory "java" after unzipping the files
2. Run the following instructions:
javac bank_app/Main.java
java bank_app/Main