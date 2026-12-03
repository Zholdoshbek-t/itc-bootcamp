package classwork.lambda.internalfunctions;

import java.util.function.Consumer;

public class ConsumerExample {
    public static void main(String[] args) {
        Consumer<String> printer = text -> System.out.println(text);
        Consumer<String> andThen = printer.andThen(text -> System.out.println("And then " + text));
        andThen.accept("TEXT");
//        printer.accept("Consumer text");

        Consumer<User> printUser = user -> System.out.println("User's name is " + user.getName());
        printUser.accept(new User("Tilek"));
    }

    static class User {

        String name;

        User(String name) {
            this.name = name;
        }

        String getName() {
            return name;
        }
    }
}
