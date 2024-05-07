# Manager
id: admin
password: admin

# Progress

- [x] Class Structure
- [x] Creating New files
- [x] Implement DateObserver
- [x] Deposit
- [x] Withdraw
- [x] GUI
- [x] GUI Page Change Behaviour
- [x] Loan Account open
- [x] Collateral
- [x] Manager Stock View and Add
- [x] Stocks
- [x] Buy Stocks
- [x] Sell Stocks
- [x] Transactions List
- [x] Withdraw From Loan and Demat Account
- [ ] Currency Conversion in Deposit and Withdraw
- [ ] Manager Transaction View
- [ ] Transfer Money between Accounts
- [ ] DateObserver
- [ ] Form Validation(Testing Required)
- [ ] Manager Lookup Customer View
- [ ] Fee
- [ ] Cannot Deposit in Demat Account
- [ ] Positions in Stocks


**Manager**
- [ ] Get daily report on transactions for that day
- [ ] Look up a particular user transactions or all customers transactions
- [ ] Change price of existing stock
- [ ] Don't allow Bank manager to add the same stock name again
- [ ] Remove/Disable an existing stock, but the manager does it then the people who are holding that stock can still sell it (not sure what price you should take for selling - maybe price when manager disabled that stock)
- [ ] Implement Fee on withdrawal transactions, opening and closing a bank account
- [ ] Simulate Date in the transaction / or allow the manager to change the date for the bank system manually - This will help in calculating interests accordingly
- [ ] Pay interest on savings account
- [ ] Charge interest on loan amount

**User**
- [ ] Deposit Multiple Currencies - atleast three
- [ ] Balance of Stock account didn't change after buying a stock and even selling it
- [ ] In the Trading account, the Customer can see their current open positions, Realized and unrealized profits
- [ ] In User Login, Phone text field - Add a logic that only numbers can be added in the Phone text field
- [ ] Should we provide feature to user to close an account?
- [ ] Repay the loan - Update Loan Amount
- [ ] Multiple Loans not possible
- [ ] Change collateral - Only one collateral at a time


## Rules
- 5000 minimum balance in savings account to open a demat account
- Anyone can open a savings or checking account
- 2500 minimum balance in savings account to buy stocks
- Need Collateral to open a loan account
- Manager can view all accounts and transactions
- Manager can add new stocks


## Patterns
- [x] Singleton
- [x] Factory
- [x] Abstract Factory
- [ ] Observer
- [x] Strategy
- [x] Proxy
- [X] MVC
- [X] Iterator
