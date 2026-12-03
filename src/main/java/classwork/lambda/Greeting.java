package classwork.lambda;

@FunctionalInterface
public interface Greeting {

    void sayHello();

    default void sayBye() {
        System.out.println("Bye!!");
    }

    static void info() {
        System.out.println("Greeting");
    }
}
