package bank;

/** Regular: 6% interest on positive balances + $10 monthly maintenance; no overdraft. 
 * @Author: Team Red 
 * @version: 2.0
 * */
public class RegularAccount extends Account {
    private static final double MONTHLY_INTEREST = 0.06;
    private static final double MAINT_FEE = 10.0;

    public RegularAccount(String accountNumber, Customer owner, double openingBalance) {
        super(accountNumber, owner, openingBalance);
    }

    @Override
    public double withdraw(double amount) {
        if (amount <= 0) throw new IllegalArgumentException("Withdrawal must be > 0");
        double taken = Math.min(amount, balance);
        balance -= taken;
        onTransaction();
        return taken;
    }

    @Override
    public void applyMonthlyUpdate() {
        if (balance > 0) balance = balance * (1.0 + MONTHLY_INTEREST);
        if (MAINT_FEE > balance) balance = 0.0; else balance -= MAINT_FEE;
    }

    @Override
    public String getType() { return "Regular"; }
}
