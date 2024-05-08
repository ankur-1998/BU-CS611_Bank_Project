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
- [x] Cannot Deposit in Demat Account
- [x] Transfer Money between Accounts
- [x] Demat Account withdraw when buying stocks
- [x] Manager No same stock name
- [x] Fee
- [x] DateObserver(Interest Calculation)
- [x] Positions in Stocks
- [x] Manager Transaction View
- [x] Manager Lookup Customer View
- [x] Currency Conversion in Deposit and Withdraw



## Not Priority
- [ ] Form Validation(Testing Required)
- [ ] Manager Edit stock price(Random Stock Price already implemented)
- [ ] Manager Remove/Disable Stock
- [ ] Close Account
- [ ] Repay Loan
- [ ] Multiple Loans
- [ ] Change collateral


## Rules
- 5000 minimum balance in savings account to open a demat account
- Anyone can open a savings or checking account
- 2500 minimum balance in savings account to buy stocks
- Need Collateral to open a loan account
- Manager can view all accounts and transactions
- Manager can add new stocks
- Negetive balance exist in all accounts only if the Bank withdraws money


## Patterns
- [x] Singleton - Bank
- [x] Factory - CustomerFactory
- [x] Abstract Factory - AccountFactory
- [x] Observer - DateObserver
- [x] Proxy - BankProxy
- [X] MVC - ATMView
- [X] Iterator - TransactionIterator
- [X] Prototype - Date

## Bonus
1. Auto Change Date
2. Random Stock Price Automatic Change
3. Lots of Design Patterns
4. Image in GUI
5. Audio in GUI