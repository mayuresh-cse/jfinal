
class BankAccount {
    double balance = 1000;

    // Synchronized deposit
    synchronized void deposit(double amount) {
        balance += amount;
        System.out.println(Thread.currentThread().getName() +
                " deposited Rs." + amount +
                " | Balance: " + balance);
    }

    // Synchronized withdrawal
    synchronized void withdraw(double amount) {
        if (balance >= amount) {
            balance -= amount;

            System.out.println(Thread.currentThread().getName() +
                    " withdrew Rs." + amount +
                    " | Balance: " + balance);
        } else {
            System.out.println(Thread.currentThread().getName() +
                    " - Insufficient Balance!");
        }
    }

    void depositWithoutSync(double amount) {
        double temp = balance;
        Thread.yield();
        balance = temp + amount;
    }

    void withdrawWithoutSync(double amount) {
        double temp = balance;
        Thread.yield();

        if (temp >= amount) {
            balance = temp - amount;
        }
    }
}

class Customer extends Thread {
    BankAccount account;
    boolean sync;

    Customer(BankAccount account, String name, boolean sync) {
        super(name);
        this.account = account;
        this.sync = sync;
    }

    public void run() {
        for (int i = 0; i < 5; i++) {
            if (sync) {
                account.deposit(100);
                account.withdraw(50);
            } else {
                account.depositWithoutSync(100);
                account.withdrawWithoutSync(50);
            }
        }
    }
}

public class BankingSimulator {
    public static void main(String[] args)
            throws InterruptedException {

        // Synchronized simulation
        BankAccount account1 = new BankAccount();

        System.out.println("--- WITH SYNCHRONIZATION ---");

        Customer c1 = new Customer(account1, "Customer-1", true);
        Customer c2 = new Customer(account1, "Customer-2", true);
        Customer c3 = new Customer(account1, "Customer-3", true);

        c1.start();
        c2.start();
        c3.start();

        c1.join();
        c2.join();
        c3.join();

        System.out.println("Final Balance: Rs." +
                           account1.balance);

        // Unsynchronized simulation
        BankAccount account2 = new BankAccount();

        System.out.println("\n--- WITHOUT SYNCHRONIZATION ---");

        Customer c4 = new Customer(account2, "Customer-4", false);
        Customer c5 = new Customer(account2, "Customer-5", false);
        Customer c6 = new Customer(account2, "Customer-6", false);

        c4.start();
        c5.start();
        c6.start();

        c4.join();
        c5.join();
        c6.join();

        System.out.println("Final Balance: Rs." +
                           account2.balance);
    }
}
