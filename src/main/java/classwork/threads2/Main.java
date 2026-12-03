package classwork.threads2;

public class Main {
    public static void main(String[] args) throws InterruptedException {
//        Counter counter = new Counter();
//
//        Runnable incrementingTask = () -> {
//            for (int i = 0; i < 10000; i++) {
//                counter.increment();
//            }
//        };
//
//        Thread a = new Thread(incrementingTask);
//        Thread b = new Thread(incrementingTask);
//
//        a.start();
//        b.start();
//
//        Thread.sleep(5000);
//
//        counter.print();

//        BankAccount bankAccount = new BankAccount();
//
//        Runnable bankAccountTask = () -> {
//            try {
//                bankAccount.withdraw(700);
//            } catch (InterruptedException e) {
//                throw new RuntimeException(e);
//            }
//        };
//
//        Thread c = new Thread(bankAccountTask);
//        Thread d = new Thread(bankAccountTask);
//        Thread e = new Thread(bankAccountTask);
//        c.start();
//        d.start();
//        e.start();
//
//        Thread.sleep(4000);
//
//        bankAccount.print();

        Deadlock deadlock = new Deadlock();
        Runnable taskA = () -> {
            try {
                deadlock.first();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        };
        Runnable taskB = () -> {
            try {
                deadlock.second();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        };
        Thread a = new Thread(taskA);
        Thread b = new Thread(taskB);
        a.start();
        b.start();
    }
}
