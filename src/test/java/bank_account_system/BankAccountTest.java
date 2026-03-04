package bank_account_system;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

class BankAccountTest {

    @Test
    void testValidConstructor() {
        BankAccount account = new BankAccount("A001", "Dilnaz", 100);
        assertEquals(100, account.getBalance());
    }

    @Test
    void testNegativeInitialBalanceThrows() {
        assertThrows(IllegalArgumentException.class, () -> new BankAccount("A002", "Sana", -50));
    }

    // Deposit Tests
    @ParameterizedTest
    @CsvSource({"50,150","100,200"})
    void testDeposit(double depositAmount, double expectedBalance) {
        BankAccount account = new BankAccount("A001", "Dilnaz", 100);
        account.deposit(depositAmount);
        assertEquals(expectedBalance, account.getBalance());
    }

    @ParameterizedTest
    @ValueSource(doubles = {0.0, -10.0, -100})
    void testInvalidDeposit(double amount) {
        BankAccount account = new BankAccount("A001", "Dilnaz", 100);
        assertThrows(IllegalArgumentException.class, () -> account.deposit(amount));
    }

    // Withdraw Tests
    @ParameterizedTest
    @CsvSource({"50,50","100,0"})
    void testWithdraw(double withdrawAmount, double expectedBalance) {
        BankAccount account = new BankAccount("A001", "Dilnaz", 100);
        account.withdraw(withdrawAmount);
        assertEquals(expectedBalance, account.getBalance());
    }

    @ParameterizedTest
    @ValueSource(doubles = {0.0, -10.0, 200})
    void testInvalidWithdraw(double amount) {
        BankAccount account = new BankAccount("A001", "Dilnaz", 100);
        assertThrows(IllegalArgumentException.class, () -> account.withdraw(amount));
    }
}