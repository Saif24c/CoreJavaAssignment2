class InsufficientBalanceException extends Exception {
    public InsufficientBalanceException(String message) {
        super(message);
    }
}

class BankAccount {
    private int balance = 1000;

    public synchronized void deposit(int amount) {
        balance += amount;
        System.out.println(Thread.currentThread().getName() +
                " deposited: " + amount);
        System.out.println("Balance: " + balance);
    }

    public synchronized void withdraw(int amount)
            throws InsufficientBalanceException {

        if (amount > balance) {
            throw new InsufficientBalanceException(
                    "Insufficient Balance!");
        }

        balance -= amount;

        System.out.println(Thread.currentThread().getName() +
                " withdrew: " + amount);
        System.out.println("Balance: " + balance);
    }

    public synchronized void checkBalance() {
        System.out.println(Thread.currentThread().getName() +
                " checked balance: " + balance);
    }
}

class UserThread extends Thread {
    BankAccount account;

    public UserThread(BankAccount account, String name) {
        super(name);
        this.account = account;
    }

    public void run() {
        try {
            account.deposit(500);
            account.withdraw(700);
            account.checkBalance();
            account.withdraw(2000);
        }
        catch (InsufficientBalanceException e) {
            System.out.println(getName() + ": " + e.getMessage());
        }
    }
}

public class OnlineBankingSystem {
    public static void main(String[] args) {

        BankAccount account = new BankAccount();

        UserThread user1 = new UserThread(account, "User-1");
        UserThread user2 = new UserThread(account, "User-2");

        user1.start();
        user2.start();
    }
}