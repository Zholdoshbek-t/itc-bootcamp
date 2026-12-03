package classwork.threads;

public class Counter {

    private int value = 0;

    public void increment() {
//        value++;
        value = value + 1;
    }

    public void print() {
        System.out.println("Value : " + value);
    }
}
