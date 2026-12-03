package classwork.lambda;

import java.util.List;
import java.util.function.Consumer;

public class Main {

    static int lengthOfAllNames = 0;

    public static void main(String[] args) {
//        List<User> users = List.of(
//                new User("Tilek"),
//                new User("Ariet"),
//                new User("Sanzhar")
//        );

//        users.forEach(user -> System.out.println(user.getName()));
//        users.forEach(User::printName);

        List<String> names = List.of("Tilek", "Ariet", "Sanzhar");
//        for (String name : names) {
//            System.out.println(name);
//        }
//        names.forEach(name -> System.out.println(name));
        names.forEach(System.out::println);



//        names.forEach(name -> {
//            lengthOfAllNames += name.length();
//        });
//        System.out.println("Names length is equal to " + lengthOfAllNames);

//        String prefix = "[INFO] "; // effectively final
//        Consumer<String> printer = t -> System.out.println(prefix + t);
//        prefix = "[ERROR]"; Нельзя менять переменную
//        printer.accept("My Logs");


//        Action action = () -> System.out.println("Done");
//        action.execute();
//
//        Printer printer = text -> System.out.println(text);
//        printer.print("My text");
//
////        Calculator calculator = (a, b) -> a + b;
//        Calculator calculator = (a, b) -> {
////            int result = a + b;
//            return a + b;
//        };
//        int result = calculator.calculate(10, 20);
//        System.out.println("Result : " + result);
//
//        Calculator divider = (a, b) -> {
//            if (b == 0) {
//                throw new IllegalArgumentException("Нельзя делить на 0");
//            }
//            return a / b;
//        };
//        System.out.println(divider.calculate(10, 0));

//        Greeting greeting = new EnglishGreeting();
//        greeting.sayHello();
//
//        Greeting germanGreeting = new Greeting() {
//            @Override
//            public void sayHello() {
//                System.out.println("Hallo!!");
//            }
//        };
//        germanGreeting.sayHello();
//
//        Greeting kyrgyzGreeting = () -> System.out.println("Салам!!");
//        kyrgyzGreeting.sayHello();

//        process(
//                "Java",
//                t -> System.out.println(t.toUpperCase())
//        );
    }

    static void process(String text, Printer printer) {
        printer.print(text);
    }

    static class User {

        String name;

        User(String name) {
            this.name = name;
        }

        String getName() {
            return name;
        }

        static void printName(User user) {
            System.out.println("Name is " + user.getName());
        }
    }
}
