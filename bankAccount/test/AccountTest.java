import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class AccountTest {

    @Test
    public void iHaveAnAccount() {

        Account account = new Account();

        assertEquals(0, account.getBalance());
    }

    @Test
    public void checkBalanceIs5KAfterDepositing5K() {

        Account account = new Account();

        assertEquals(0, account.getBalance());

        account.deposit(5000);

        assertEquals(5000, account.getBalance());
    }

    @Test
    public void withdraw3KFromAccount() {

        Account account = new Account();

        account.deposit(5000);

        assertTrue(account.withdraw(2000));

        assertEquals(3000, account.getBalance());
    }

    @Test
    public void accountCannotWithdrawMoreThanItsBalance() {

        Account account = new Account();

        account.deposit(5000);

        assertFalse(account.withdraw(10000));

        assertEquals(5000, account.getBalance());
    }

    @Test
    public void accountCannotAcceptNegativeDeposit() {

        Account account = new Account();

        account.deposit(-5000);

        assertEquals(0, account.getBalance());
    }

    @Test
    public void accountPinHasBeenCreatedAndCanBeUsed() {

        Account account = new Account();

        account.setPin(1234);

        assertTrue(account.verifyPin(1234));
    }

    @Test
    public void accountCannotAcceptPinWithLessThanFourDigits() {

        Account account = new Account();

        account.setPin(123);

        assertFalse(account.verifyPin(123));
    }

    @Test
    public void accountCannotAcceptPinWithMoreThanFourDigits() {

        Account account = new Account();

        account.setPin(12345);

        assertFalse(account.verifyPin(12345));
    }

    @Test
    public void accountOwnerCanChangePin() {

        Account account = new Account();

        account.setPin(1234);

        account.changePin(1234, 5678);

        assertTrue(account.verifyPin(5678));

        assertFalse(account.verifyPin(1234));
    }

    @Test
    public void accountPinCannotChangeIfOldPinIsIncorrect() {

        Account account = new Account();

        account.setPin(1234);

        account.changePin(4321, 5678);

        assertTrue(account.verifyPin(1234));

        assertFalse(account.verifyPin(5678));
    }

    @Test
    public void accountPinCannotBeChangedToAnInvalidPin() {

        Account account = new Account();

        account.setPin(1234);

        account.changePin(1234, 123);

        assertTrue(account.verifyPin(1234));
    }

    @Test
    public void accountHasAnAccountNumber() {
        Account account = new Account(1001, 1234);
        assertEquals(1001, account.getAccountNumber());
    }
}