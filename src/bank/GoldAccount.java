package bank;

/** Gold: 5% monthly interest on positive balances; overdraft allowed.
 * @Author: Team Red 
 * @version: 2.0
 *  */
public class GoldAccount extends Account {
    private static final double MONTHLY_INTEREST = 0.05;

    public GoldAccount(String accountNumber, Customer owner, double openingBalance) {
        super(accountNumber, owner, openingBalance);
    }

    @Override
    public double withdraw(double amount) {
        if (amount <= 0) throw new IllegalArgumentException("Withdrawal must be > 0");
        balance -= amount; // overdraft allowed
        onTransaction();
        return amount;
    }

    @Override
    public void applyMonthlyUpdate() {
        if (balance > 0) balance = balance * (1.0 + MONTHLY_INTEREST);
    }

    @Override
    public String getType() { return "Gold"; }
}
