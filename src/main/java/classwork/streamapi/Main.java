package classwork.streamapi;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Main {

    static int id = 1;

    public static void main(String[] args) {
        List<String> names = List.of("Maks", "Anna", "Gordon", "Alex", "Bob");
        Stream<String> filter = names.stream().sorted();
        List<String> uniqueNames = names.stream()
                .sorted()
//                .distinct()
                .skip(2)
                .limit(2)
                .toList();
//        uniqueNames.add("Error");

        names.stream()
                .forEach(n -> System.out.println("FOR EACH : " + n));

        System.out.println("All names : " + names);
        System.out.println("Sorted names : " + uniqueNames);
//        System.out.println("Unique names : " + uniqueNames);

        List<User> myUsers = List.of(
                new User(5, "Anna", 12),
                new User(4, "Bob", 13),
                new User(2, "Maks", 20),
                new User(1, "Samat", 22),
                new User(7, "Helen", 40)
        );
        System.out.println("My users : " + myUsers);
        List<User> sortedUsers = myUsers.stream()
//                .peek(u -> System.out.println("Просто вывод : " + u.name)) // принимает Consumer
                .sorted()
                .distinct()
                .toList();
        System.out.println("My sorted users : " + sortedUsers);

        long count = myUsers.stream()
                .filter(u -> u.getId() > 2)
                .count();
        System.out.println("Users count whose id > 2 = " + count);

//        User first = myUsers.stream()
        myUsers.stream()
                .filter(u -> {
                    System.out.println("Обрабатывается пользователь : " + u);
                    return u.getAge() > 20;
                })
                .findFirst()
                .ifPresent(user -> System.out.println("Is present : " + user));
//                .orElse(new User("Tilek"));

//        System.out.println("Or else user : " + first);

//        if (first.isPresent()) {
//            System.out.println("First : " + first.get());
//        }
//        if (first.isEmpty()) {
//            System.out.println("First is empty");
//        }

//        first.isPresent();
//        first.isEmpty();

//        System.out.println("My unique users : " + uniqueUsers);

        boolean thereIsAdultUser = myUsers.stream()
//                .anyMatch(u -> u.getAge() >= 50);
//                .allMatch(u -> u.getAge() > 12);
                .noneMatch(u -> u.getAge() < 12);
        System.out.println(thereIsAdultUser);

        // min() / max()

        Integer max = List.of(1, 2, 3, 4, 5, 6, 7).stream()
                .max(Integer::compareTo)
                .orElse(Integer.MAX_VALUE);
//        if (max.isPresent()) {
//            System.out.println("MAX : " + max.get());
//        }
            System.out.println("MAX : " + max);

        Integer min = List.of(1, 2, 3, 4, 5, 6, 7).stream()
                .min(Integer::compareTo)
                .orElse(Integer.MIN_VALUE);
//        if (min.isPresent()) {
//            System.out.println("MIN : " + min.get());
//        }
        System.out.println("MIN : " + min);

        Stream<String> stream = names.stream();
        stream.forEach(System.out::println);

        long namesCount = names.stream().count();
        System.out.println(namesCount);

        System.exit(0);
        List<User> users = names.stream()
//                .filter(n -> n.length() > 3 && n.startsWith("Aky")) // принимает Predicate<T>
//                .filter(n -> n.startsWith("A"))
//                .filter(user -> user.getAge() >= 18)
                .map(n -> new User(n)) // принимает Function<T, R>
                .toList();
        List<String> usersNames = users.stream()
                .filter(user -> user.getName().length() > 4)
                .map(User::getName)
                .toList();
        System.out.println(users);
        System.out.println(usersNames);
        String[] namesArray = {"Anna", "Bob", "Samat"};

        Stream<String> namesStream = names.stream();
        Stream<String> namesStreamV2 = Stream.of("Anna", "Bob", "Alex");
        Stream<String> namesStreamV3 = Arrays.stream(namesArray);

        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6);
        List<Integer> result = numbers.stream()
                .filter(n -> n % 2 == 0)
                .map(n -> n * 10)
                .toList();

        List<Integer> evenNumbers = new ArrayList<>();
        numbers.forEach(number -> {
            if (number % 2 == 0) {
                evenNumbers.add(number * 10);
            }
        });
        System.out.println("Четные числа императивно : " + evenNumbers);
        System.out.println("Четные числа декларативно : " + result);
    }

    static class User implements Comparable<User> {

        private int id;
        private String name;
        private int age;

        User(int id, String name, int age) {
            this.id = id;
            this.name = name;
            this.age = age;
        }

        User(int id, String name) {
            this.id = id;
            this.name = name;
        }

        User(String name) {
            this.name = name;
        }

        int getId() {
            return id;
        }

        String getName() {
            return name;
        }

        int getAge() {
            return age;
        }

        @Override
        public int hashCode() {
            return Integer.hashCode(id);
        }

        @Override
        public boolean equals(Object obj) {
            User other = (User) obj;
            return id == other.id;
        }

        @Override
        public String toString() {
            return "User={%d, %s}".formatted(id, name);
        }

        @Override
        public int compareTo(User o) {
            return Integer.compare(id, o.id);
        }
    }
}
