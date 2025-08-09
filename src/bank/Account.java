package bank;

/** Abstract base class for accounts
 * @Author: Team Red 
 * @version: 2.0
 *  */
public abstract class Account {
    private final String accountNumber;
    protected double balance;
    private final Customer owner;

    protected Account(String accountNumber, Customer owner, double openingBalance) {
        if (accountNumber == null || accountNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("accountNumber is required");
        }
        if (owner == null) {
            throw new IllegalArgumentException("owner is required");
        }
        if (openingBalance < 0) {
            throw new IllegalArgumentException("openingBalance cannot be negative");
        }
        this.accountNumber = accountNumber.trim();
        this.owner = owner;
        this.balance = openingBalance;
    }

    public String getAccountNumber() { return accountNumber; }
    public Customer getOwner() { return owner; }
    public double getBalance() { return balance; }

    public void deposit(double amount) {
        if (amount <= 0) throw new IllegalArgumentException("Deposit must be > 0");
        balance += amount;
        onTransaction();
    }

    /** Withdraw and return the amount actually taken. */
    public abstract double withdraw(double amount);

    /** Hook for subclasses to track monthly transactions. */
    protected void onTransaction() {}

    /** Apply end-of-month interest, fees, resets. */
    public abstract void applyMonthlyUpdate();

    public abstract String getType();

    @Override
    public String toString() {
        return getType() + "{acct=" + accountNumber + ", owner=" + owner.getName() + ", balance=" + String.format("%.2f", balance) + "}";
    }
}
