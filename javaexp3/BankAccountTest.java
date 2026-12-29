package javaexp3;

public class BankAccountTest {

    public static void main(String[] args) {

        BankAccount account = new BankAccount("Kyasa Hasini", 10000);

        account.deposit(5000);
        check(account.getBalance() == 15000, "Deposit");

        account.withdraw(3000);
        check(account.getBalance() == 12000, "Withdrawal");

        expectInvalid(() -> account.withdraw(20000));
        check(account.getBalance() == 12000, "Overdraft rejected");

        expectInvalid(() -> account.deposit(-500));
        check(account.getBalance() == 12000, "Negative deposit rejected");

        expectInvalid(() -> account.withdraw(-100));
        check(account.getBalance() == 12000, "Negative withdrawal rejected");

        expectInvalid(() -> new BankAccount("Test", -100));
        check(true, "Negative initial balance rejected");

        account.withdraw(12000);
        check(account.getBalance() == 0, "Zero balance allowed");
    }

    static void check(boolean condition, String test) {
        if (!condition) {
            throw new AssertionError(test + " FAILED");
        }

        System.out.println(test + " PASSED");
    }

    static void expectInvalid(Runnable action) {
        try {
            action.run();
        } catch (IllegalArgumentException e) {
            return;
        }

        throw new AssertionError("Expected invalid amount to be rejected");
    }
}
