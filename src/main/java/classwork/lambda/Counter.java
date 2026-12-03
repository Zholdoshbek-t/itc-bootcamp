package classwork.lambda;

public class Counter {

    private int count = 0;

    void increment() {
        Action action = () -> count++;
        action.execute();
    }

    void printCount() {
        System.out.println(count);
    }

    public static void main(String[] args) {
        Counter counter = new Counter();
        counter.increment();
        counter.increment();
        counter.increment();
        counter.increment();
        counter.printCount();
    }
}
