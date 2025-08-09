package bank;

import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

/** Console UI with safe-input prompts 
 * @Author: Team Red 
 * @Version: 2.1
 */
public class BankApp {
    private final Scanner in = new Scanner(System.in);
    private final List<Account> accounts = new ArrayList<Account>();
    private final BankManager manager = new BankManager();

    public static void main(String[] args) {
        new BankApp().run();
    }
/*
 * Main loop of the application
 * Display the menu, reads the user's choice 
 * calls appropriate methods
 */
    private void run() {
        boolean running = true;
        while (running) {
            printMenu();
            String choice = in.nextLine().trim();
            if (choice.equals("1")) create("Checking");
            else if (choice.equals("2")) create("Gold");
            else if (choice.equals("3")) create("Regular");
            else if (choice.equals("4")) deposit();
            else if (choice.equals("5")) withdraw();
            else if (choice.equals("6")) display();
            else if (choice.equals("7")) remove();
            else if (choice.equals("8")) admin();
            else if (choice.equals("9")) stats();
            else if (choice.equals("10")) { System.out.println("Goodbye."); running = false; }
            else System.out.println("Invalid choice. Try 1-10.");
        }
    }
// Prints the main menu options to console
    private void printMenu() {
        System.out.println();
        System.out.println("=== Simple Banking System ===");
        System.out.println("1) Create a Checking account");
        System.out.println("2) Create a Gold account");
        System.out.println("3) Create a Regular account");
        System.out.println("4) Deposit to an account");
        System.out.println("5) Withdraw from an account");
        System.out.println("6) Display account information");
        System.out.println("7) Remove an account");
        System.out.println("8) Apply end-of-month updates (admin)");
        System.out.println("9) Display bank statistics");
        System.out.println("10) Exit");
        System.out.print("> ");
    }

    /* ---- Helpers for safe input ----
     * Prompts user for non-empty string    
   */
    private String promptNonEmpty(String label) {
        while (true) {
            System.out.print(label);
            String s = in.nextLine();
            if (s != null) s = s.trim();
            if (s != null && s.length() > 0) return s;
            System.out.println("Please enter a non-empty value.");
        }
    }
// prompts user for valid double value 
    private double promptDouble(String label) {
        while (true) {
            System.out.print(label);
            String s = in.nextLine().trim();
            try {
                return Double.parseDouble(s);
            } catch (NumberFormatException ex) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
// prompts user for a non-negative double value
    private double promptNonNegativeDouble(String label) {
        while (true) {
            double v = promptDouble(label);
            if (v >= 0.0) return v;
            System.out.println("Please enter a non-negative number.");
        }
    }
// finds account in the list by its account number
    private Account findByNumber(String acct) {
        String key = normalizeAcct(acct);
        for (int i = 0; i < accounts.size(); i++) {
            Account a = accounts.get(i);
            if (normalizeAcct(a.getAccountNumber()).equals(key)) return a;
        }
        return null;
    }

    // prevent account duplication (case/whitespace-insensitive)
    private boolean existsAccountNumber(String acct) {
        String key = normalizeAcct(acct);
        for (int i = 0; i < accounts.size(); i++) {
            if (normalizeAcct(accounts.get(i).getAccountNumber()).equals(key)) {
                return true;
            }
        }
        return false;
    }
// whitespace trimming and upper-case converter 
    private String normalizeAcct(String s) {
        return (s == null) ? "" : s.trim().toUpperCase();
    }

    // ---- Menu actions ----
    private void create(String type) {
        // 1) Ask for customer details FIRST
        String cid = promptNonEmpty("Customer ID: ");
        String cname = promptNonEmpty("Customer name: ");
        Customer owner = new Customer(cid, cname);

        // 2) Enforce unique account number
        String acct;
        while (true) {
            acct = normalizeAcct(promptNonEmpty("New account number: "));
            if (!existsAccountNumber(acct)) break;
            System.out.println("That account number already exists. Please choose another.");
        }

        double opening = promptNonNegativeDouble("Opening balance: ");

        Account a;
        if (type.equals("Checking")) a = new CheckingAccount(acct, owner, opening);
        else if (type.equals("Gold")) a = new GoldAccount(acct, owner, opening);
        else a = new RegularAccount(acct, owner, opening);

        accounts.add(a);
        System.out.println(type + " account created: " + a);
    }
//Method for transaction deposits 
    private void deposit() {
        String acct = promptNonEmpty("Account number: ");
        Account a = findByNumber(acct);
        if (a == null) { System.out.println("Account not found."); return; }
        double amt = promptDouble("Amount to deposit: ");
        try {
            a.deposit(amt);
            System.out.printf("New balance: %.2f%n", a.getBalance());
        } catch (IllegalArgumentException ex) {
            System.out.println("Error: " + ex.getMessage());
        }
    }
//Method for withdrawal transactions 
    private void withdraw() {
        String acct = promptNonEmpty("Account number: ");
        Account a = findByNumber(acct);
        if (a == null) { System.out.println("Account not found."); return; }
        double amt = promptDouble("Amount to withdraw: ");
        try {
            double taken = a.withdraw(amt);
            System.out.printf("Dispensed: %.2f | New balance: %.2f%n", taken, a.getBalance());
        } catch (IllegalArgumentException ex) {
            System.out.println("Error: " + ex.getMessage());
        }
    }
//Method for account details 
    private void display() {
        String acct = promptNonEmpty("Account number: ");
        Account a = findByNumber(acct);
        if (a == null) { System.out.println("Account not found."); return; }
        System.out.println(a);
        System.out.println("Owner: " + a.getOwner());
    }
//Method to remoce account from the system
    private void remove() {
        String acct = promptNonEmpty("Account number to remove: ");
        String key = normalizeAcct(acct);
        for (int i = 0; i < accounts.size(); i++) {
            if (normalizeAcct(accounts.get(i).getAccountNumber()).equals(key)) {
                Account removed = accounts.remove(i);
                System.out.println("Removed: " + removed);
                return;
            }
        }
        System.out.println("Account not found.");
    }

    // Calls BankManager to perform end-of-month processing 
    private void admin() {
        manager.admin(accounts);
    }

    //displays bank statistics
    private void stats() {
        double total = 0.0;
        int zeroCount = 0;
        double maxBal = Double.NEGATIVE_INFINITY;
        Account maxAcct = null;

        for (int i = 0; i < accounts.size(); i++) {
            Account a = accounts.get(i);
            double b = a.getBalance();
            total += b;
            if (b == 0.0) zeroCount++;
            if (b > maxBal) { maxBal = b; maxAcct = a; }
        }

        double avg = accounts.isEmpty() ? 0.0 : total / accounts.size();

        System.out.println("=== Bank Statistics ===");
        System.out.printf("Total of all accounts: %.2f%n", total);
        System.out.printf("Zero-balance accounts: %d%n", zeroCount);
        System.out.printf("Average balance: %.2f%n", avg);
        if (maxAcct != null) {
            System.out.printf("Largest balance: %s (%s) -> %.2f%n",
                maxAcct.getAccountNumber(), maxAcct.getOwner().getName(), maxBal);
        } else {
            System.out.println("No accounts available.");
        }
    }
}
