import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class BankTest {

    @Test
    public void newBank_hasNoAccountTest() {

        Bank gtbBank = new Bank();

        assertEquals(0, gtbBank.getNumberOfAccounts());
    }

    @Test
    public void createdAccount_accountCountIsOne() {

        Bank gtbBank = new Bank();

        gtbBank.register("Aliyah", 1234);

        assertEquals(1, gtbBank.getNumberOfAccounts());
    }

    @Test
    public void createdAccount_checkBalanceIsZero() {

        Bank gtbBank = new Bank();

        int accountNumber = gtbBank.register("Elrexzy", 1234);

        int balance = gtbBank.checkBalanceFor(accountNumber, 1234);

        assertEquals(0, balance);
    }

    @Test
    public void createdAccount_deposit5k_withdraw2k_balanceIs3k() {

        Bank gtbBank = new Bank();

        int accountNumber = gtbBank.register("Elrexzy", 1234);

        gtbBank.deposit(accountNumber, 5000);

        gtbBank.withdraw(accountNumber, 2000, 1234);

        int balance = gtbBank.checkBalanceFor(accountNumber, 1234);

        assertEquals(3000, balance);
    }

    @Test
    public void createdTwoAccounts_transfer1k_senderHas4k_receiverHas1k() {

        Bank gtbBank = new Bank();

        int sender = gtbBank.register("Elrexzy", 1234);

        int receiver = gtbBank.register("GreaterLight", 5678);

        gtbBank.deposit(sender, 5000);

        gtbBank.transfer(sender, receiver, 1000, 1234);

        int senderBalance = gtbBank.checkBalanceFor(sender, 1234);

        int receiverBalance = gtbBank.checkBalanceFor(receiver, 5678);

        assertEquals(4000, senderBalance);
        assertEquals(1000, receiverBalance);
    }

    @Test
    public void transferWithWrongPin_doesNotTransferMoney() {

        Bank gtbBank = new Bank();

        int sender = gtbBank.register("Elrexzy", 1234);

        int receiver = gtbBank.register("GreaterLight", 5678);

        gtbBank.deposit(sender, 5000);

        gtbBank.transfer(sender, receiver, 1000, 4321);

        assertEquals(5000, gtbBank.checkBalanceFor(sender, 1234));

        assertEquals(0, gtbBank.checkBalanceFor(receiver, 5678));
    }
}