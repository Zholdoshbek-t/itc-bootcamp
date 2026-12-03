package classwork.lambda.internalfunctions;

import java.util.function.Supplier;

public class SupplierExample {
    public static void main(String[] args) {
        Supplier<String> message = () -> "Hello Java";
        String getMessage = message.get();
        System.out.println(getMessage);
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
