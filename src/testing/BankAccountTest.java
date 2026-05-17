package testing;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
public class BankAccountTest {

    // Test account creation with valid balance
    @Test
    void testAccountCreation() {
        BankAccount account = new BankAccount(1000);
        assertEquals(1000, account.getBalance());
    }

    //  Test deposit increases balance
    @Test
    void testDeposit() {
        BankAccount account = new BankAccount(1000);
        account.deposit(500);
        assertEquals(1500, account.getBalance());
    }

    //  Test withdraw reduces balance
    @Test
    void testWithdraw() {
        BankAccount account = new BankAccount(1000);
        account.withdraw(400);
        assertEquals(600, account.getBalance());
    }

    //  Test getBalance returns correct value
    @Test
    void testGetBalance() {
        BankAccount account = new BankAccount(750);
        assertEquals(750, account.getBalance());
    }

    // Creating account with negative balance
    @Test
    void testCreateAccountWithNegativeBalance() {
        assertThrows(IllegalArgumentException.class, () -> {
            new BankAccount(-100);
        });
    }
    // Depositing negative amount
    @Test
    void testDepositNegativeAmount() {
        BankAccount account = new BankAccount(1000);

        assertThrows(IllegalArgumentException.class, () -> {
            account.deposit(-500);
        });
    }
    // Withdrawing more than balance
    @Test
    void testWithdrawMoreThanBalance() {
        BankAccount account = new BankAccount(1000);

        assertThrows(IllegalArgumentException.class, () -> {
            account.withdraw(1500);
        });
    }
    // Withdrawing negative amount
    @Test
    void testWithdrawNegativeAmount() {
        BankAccount account = new BankAccount(1000);

        assertThrows(IllegalArgumentException.class, () -> {
            account.withdraw(-200);
        });
    }
}

