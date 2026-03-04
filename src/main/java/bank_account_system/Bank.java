package bank_account_system;

import java.util.ArrayList;
import java.util.List;

public class Bank {
    private List<BankAccount> accounts = new ArrayList<>();

    public void addAccount(BankAccount account) {
        accounts.add(account);
    }

    public double getTotalAssets() {
        return accounts.stream().mapToDouble(BankAccount:: getBalance).sum();
    }

    public void transfer(BankAccount from, BankAccount to, double amount) {
        if (from == null || to == null) {
            throw new IllegalArgumentException("Accounts cannot be null");
        }
        from.withdraw(amount);
        to.deposit(amount);
    }

    public List<BankAccount> getAccounts() {
        return accounts;
    }
}