package classwork.threads2;

public class BankAccount {

    private int balance = 1000;

    synchronized void withdraw(int amount) throws InterruptedException {
//        System.out.println(Thread.currentThread().getName());
        if (balance >= amount) {
//            Thread.sleep(2000);
            balance -= amount;
        }
    }

    void print() {
        System.out.println("Balance : " + balance);
    }
}
