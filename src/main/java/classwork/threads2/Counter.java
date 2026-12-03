package classwork.threads2;

public class Counter {

    private int value = 0;

    public synchronized void increment() {
        value++;
    }

    public void print() {
        System.out.println("Value : " + value);
    }
}
