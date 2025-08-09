CSCI- Banking System (Restricted Imports)
-----------------------------------------
# Simple Banking System (CSCI-C155)

## Overview
This project is a console-based Java application that simulates a simple (unrealistic) bank system.  
It supports three account types — **Checking**, **Gold**, and **Regular** — and provides menu-driven functionality for bank operators.

The system is implemented using the following key classes:
- `bank.Customer` – represents the customer who owns an account.
- `bank.Account` – abstract superclass defining common fields and methods for all account types.
- `bank.CheckingAccount`, `bank.GoldAccount`, `bank.RegularAccount` – concrete subclasses implementing account-specific rules.
- `bank.BankManager` – contains the `admin(List<Account>)` method to perform end-of-month updates for all accounts.
- `bank.BankApp` – the main console UI class that uses `Scanner` to interact with the user and manages all account operations.

---

## UML Diagram (Text Outline)



Objects in the System

Customer

Fields: customerId, name
Purpose: Holds customer identity data.
Interactions: Aggregated into Account objects.

Account (abstract superclass)

Fields: accountNumber, balance, Customer owner
Purpose: Base class for all account types; defines common methods (deposit, withdraw, displayAccount, applyMonthlyUpdate abstract).
Interactions: Subclasses override applyMonthlyUpdate() to implement specific rules.

CheckingAccount (extends Account)

Purpose: Tracks transaction count for monthly fee calculation.
Overrides applyMonthlyUpdate() to deduct $3 per extra transaction after 2 free.

GoldAccount (extends Account)

Overrides applyMonthlyUpdate() to add 5% interest regardless of balance (overdraft allowed).

RegularAccount (extends Account)

Overrides applyMonthlyUpdate() to add 6% interest and deduct $10 maintenance fee; disallows overdraft.

Bank

Purpose: Maintains ArrayList<Account> for all accounts.

Implements:

Account creation, deposit, withdrawal
Removal of accounts
Statistics: total balance, average balance, zero-balance count, largest account
admin(): Member 4 feature — applies all monthly updates and prints a formatted admin report.

BankSystem

Purpose: Console-based UI for bank operator.
Interactions: Displays menu, handles user input, calls Bank methods.

Option 8 triggers admin().


---

## Menu Features
1. Create a Checking account  
2. Create a Gold account  
3. Create a Regular account  
4. Deposit to an account  
5. Withdraw from an account  
6. Display account information  
7. Remove an account  
8. Apply end-of-month updates (`BankManager.admin(...)`)  
9. Display bank statistics (total balance, zero-balance accounts, average balance, largest balance)  
10. Exit  

---

## Design & Implementation Assumptions
- Uniqueness checks for account numbers or customer IDs.
- Balances cannot go negative for Checking or Regular accounts; withdrawals are limited to available funds.
- Fees for Checking and Regular accounts will not create a negative balance — they stop at zero.
- Gold accounts can have negative balances (overdraft allowed).
- All input is validated with re-prompts for non-empty strings and numeric values.

---

## Known Bugs / Limitations
- No persistent storage (data is lost on program exit; extra credit not implemented).


---
 # Changes 
 -class name Bank > BankManager 
 -Class name BankSystem > BankApp

