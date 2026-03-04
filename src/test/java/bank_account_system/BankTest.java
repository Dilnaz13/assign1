package bank_account_system;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class BankTest {

    @Test
    void testAddAccountAndTotalAssets() {
        Bank bank = new Bank();
        BankAccount a1 = new BankAccount("A001", "Dilnaz", 100);
        BankAccount a2 = new BankAccount("A002", "Sana", 200);

        bank.addAccount(a1);
        bank.addAccount(a2);

        assertEquals(300, bank.getTotalAssets());
    }

    @ParameterizedTest
    @CsvSource({
            "500,100,true",
            "500,500,true",
            "500,500.01,false",
            "500,-50,false"
    })
    void testTransfer(double fromBalance, double transferAmount, boolean success) {
        Bank bank = new Bank();
        BankAccount from = new BankAccount("A001", "Dilnaz", fromBalance);
        BankAccount to = new BankAccount("A002", "Sana", 100);
        bank.addAccount(from);
        bank.addAccount(to);

        if (success) {
            bank.transfer(from, to, transferAmount);
            assertEquals(fromBalance - transferAmount, from.getBalance());
            assertEquals(100 + transferAmount, to.getBalance());
        } else {
            assertThrows(IllegalArgumentException.class, () -> bank.transfer(from, to, transferAmount));
            assertEquals(fromBalance, from.getBalance());
            assertEquals(100, to.getBalance());
        }
    }
}