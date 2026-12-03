package classwork.threads3;

import java.util.concurrent.atomic.AtomicInteger;

public class Counter {

    private AtomicInteger value = new AtomicInteger(0);
    // CAS - Compare-And-Set
    public void increment() {
        value.incrementAndGet();
    }

    public void print() {
        System.out.println("Value : " + value.get());
    }
}
