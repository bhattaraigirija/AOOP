package UnitOne;
class BankAccount {
    int balance=10000;
    synchronized void withdraw(int money) {
        if (balance >= money) {
            System.out.println(Thread.currentThread().getName() + " withdrawing " + money);
            balance -= money;
            System.out.println("Remaining balance: " + balance);
        } else {
            System.out.println("Insufficient balance for " + Thread.currentThread().getName());
        }
    }
}

public class ThreadSync {
    public static  void main(String[] args) {
        BankAccount bankAccount = new BankAccount();
        Thread t1 = new Thread(() -> bankAccount.withdraw(10000));
        Thread t2 = new Thread(() -> bankAccount.withdraw(5000));

        t1.start();
        t2.start();
    }
}
