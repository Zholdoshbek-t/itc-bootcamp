package classwork.lambda.internalfunctions;

import java.util.function.Predicate;

public class PredicateExample {
    public static void main(String[] args) {
        Predicate<Integer> positive = n -> n >= 0;
        Predicate<Integer> even = n -> n % 2 == 0;
        Predicate<Integer> positiveAndEven = positive.and(even);
        Predicate<Integer> positiveOrEven = positive.or(even);
        System.out.println(positive.negate().test(-10));
        System.out.println(positiveAndEven.test(9));
        System.out.println(positiveOrEven.test(9));
//        Predicate<Integer> adultAge = age -> age >= 18;
//        System.out.println(adultAge.test(20));
//        System.out.println(adultAge.test(15));
//
//        Predicate<User> adult = user -> user.getAge() >= 18;
//        User u = new User(17);
//        if (adult.test(u)) {
//            System.out.println("User is adult");
//        } else {
//            System.out.println("User is not adult");
//        }
    }

    static class User {

        int age;

        User(int age) {
            this.age = age;
        }

        int getAge() {
            return age;
        }
    }
}
