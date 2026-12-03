package classwork.threads3;

import java.util.concurrent.atomic.AtomicInteger;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        // Lock-free
        AtomicInteger val = new AtomicInteger(15);
        boolean changed = val.compareAndSet(15, 10);
        System.out.println(changed);
        System.out.println(val.get());

        Counter counter = new Counter();
        Runnable task = () -> {
            for (int i = 0; i < 100000; i++) {
                counter.increment();
            }
        };
        Thread a = new Thread(task);
        Thread b = new Thread(task);
        a.start();
        b.start();
        Thread.sleep(4000);
        counter.print();
    }
}
