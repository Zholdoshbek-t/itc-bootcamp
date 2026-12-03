package classwork.lambda.internalfunctions;

import java.util.function.Function;

public class FunctionExample {
    public static void main(String[] args) {
        Function<String, Integer> length = text -> text.length();
        Integer result = length.apply("Java");
        System.out.println(result);

        Function<User, String> getName = user -> user.getName();
//        String name = getName.apply(new User("Ariet"));
        System.out.println(getName.apply(new User("Ariet")));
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
