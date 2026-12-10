public class Account {

    private int accountNumber;
    private int balance;
    private int pin = -1;

    public Account() {
        balance = 0;
    }

    public Account(int accountNumber, int accountPin) {
        this.accountNumber = accountNumber;
        balance = 0;
        setPin(accountPin);
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public int getBalance() {
        return balance;
    }

    public void deposit(int amount) {
        if (amount > 0) {
            balance += amount;
        }
    }

    public boolean withdraw(int amount) {
        if (amount > 0 && balance >= amount) {
            balance -= amount;
            return true;
        }

        return false;
    }

    public void setPin(int accountPin) {
        if (accountPin >= 1000 && accountPin <= 9999) {
            pin = accountPin;
        }
    }

    public boolean verifyPin(int enteredPin) {
        return pin == enteredPin;
    }

    public void changePin(int oldPin, int newPin) {
        if (pin == oldPin && newPin >= 1000 && newPin <= 9999) {
            pin = newPin;
        }
    }
}