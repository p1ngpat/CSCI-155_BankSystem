package bank;

/** Checking: first 2 transactions free, then $3 each at month-end; no overdraft.
 * @Author: Team Red 
 * @version: 2.0
 *  */
public class CheckingAccount extends Account {
    private static final int FREE_TX = 2;
    private static final double TX_FEE = 3.0;
    private int txCount = 0;

    public CheckingAccount(String accountNumber, Customer owner, double openingBalance) {
        super(accountNumber, owner, openingBalance);
    }

    @Override
    protected void onTransaction() { txCount++; }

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
        int extra = txCount - FREE_TX;
        if (extra > 0) {
            double fees = extra * TX_FEE;
            if (fees > balance) balance = 0.0; else balance -= fees;
        }
        txCount = 0;
    }

    @Override
    public String getType() { return "Checking"; }
}
