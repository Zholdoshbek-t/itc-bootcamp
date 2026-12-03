package classwork.threads2;

public class Deadlock {

    private Object lock1 = new Object();
    private Object lock2 = new Object();

    void first() throws InterruptedException {
        System.out.println(Thread.currentThread().getName());
        synchronized (lock1) {
            Thread.sleep(2000);
            System.out.println("WAITING FOR LOCK2");
            synchronized (lock2) {
                System.out.println("FIRST");
            }
        }
    }

    void second() throws InterruptedException {
        System.out.println(Thread.currentThread().getName());
        synchronized (lock1) {
            Thread.sleep(2000);
            System.out.println("WAITING FOR LOCK1");
            synchronized (lock2) {
                System.out.println("SECOND");
            }
        }
    }
}
