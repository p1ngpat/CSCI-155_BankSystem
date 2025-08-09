package bank;

import java.util.List;

/** Admin (= end-of-month) processing across all accounts.
 * @Author: Team Red 
 * @version: 2.0
 */
public class BankManager {
    public void admin(List<Account> accounts) {
        if (accounts == null) return;
        for (int i = 0; i < accounts.size(); i++) {
            Account a = accounts.get(i);
            a.applyMonthlyUpdate();
        }
        System.out.println("End-of-month processing completed for " + accounts.size() + " accounts.");
    }
}
