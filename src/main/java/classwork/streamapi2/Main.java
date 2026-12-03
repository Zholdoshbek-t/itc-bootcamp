package classwork.streamapi2;

import java.util.DoubleSummaryStatistics;
import java.util.IntSummaryStatistics;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        List<Integer> nums = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        Integer sum = nums.stream()
                .reduce(0, (a, b) -> a + b);
        Integer alternativeSum = nums.stream()
                .mapToInt(n -> n)
                .sum();
        Integer multiply = nums.stream()
                .reduce(1, (a, b) -> a * b);
        System.out.println(sum);
        System.out.println(alternativeSum);
        System.out.println(multiply);


        List<User> users = List.of(
                new User(1, "Ariet", 10),
                new User(1, "Sanzhar", 40),
                new User(2, "Maksat", 50),
                new User(2, "Maksat", 30),
                new User(3, "Maksat", 22),
                new User(3, "Maksat", 4)
        );

        IntSummaryStatistics summaryStatistics = users.stream()
                .mapToInt(User::getAge)
                .summaryStatistics();
        System.out.println(summaryStatistics.getMax());
        System.out.println(summaryStatistics.getMin());

        double totalAge = users.stream()
                .mapToInt(
                        u -> u.getAge()
                )
                .average()
                .orElse(0);
        System.out.println(totalAge);

        Map<Integer, Double> avgAgesById = users.stream()
                .collect(
                        Collectors.groupingBy(
                                u -> u.getId(),
                                Collectors.averagingDouble(
                                        u -> u.getAge()
                                )
                        )
                );
        System.out.println(avgAgesById);

        DoubleSummaryStatistics statistics = users.stream()
                .collect(
                        Collectors.summarizingDouble(
                                u -> u.getAge()
                        )
                );
//        System.out.println(statistics.getMax());
//        System.out.println(statistics.getMin());
//        System.out.println(statistics.getAverage());
//        System.out.println(statistics.getSum());
//        System.out.println(statistics.getCount());

//        double average = users.stream()
//                .collect(
//                        Collectors.averagingInt(
//                                User::getAge
//                        )
//                );
//        System.out.println(average);

        Map<Boolean, List<User>> partition = users.stream()
                .collect(
                        Collectors.partitioningBy(
                                user -> user.getAge() >= 18
                        )
                );
//        System.out.println(partition);

//        Map<Integer, List<String>> namesByAge = users.stream()
//                .collect(
//                        Collectors.groupingBy(
//                                u -> u.getAge(),
//                                Collectors.mapping(
//                                        u -> u.getName(),
//                                        Collectors.toList()
//                                )
//                        )
//                );
//        System.out.println(namesByAge);

        String names = users.stream()
                .map(u -> u.getName()) // -> Stream<String>
                .collect(
                        Collectors.joining(
                                ", ",
                                "Start ",
                                " End"
                        )
                );
//        System.out.println(names);


        Map<Integer, User> idsNames = users.stream()
                .collect(
                        Collectors.toMap(
                                u -> u.getId(),
                                Function.identity(),
                                (oldValue, newValue) -> newValue
//                                u -> u
                        )
                );
//        System.out.println(idsNames);

        List<String> usersNames = users.stream()
//                .map(u -> u.getName())
                .map(User::getName)
                .toList();
//                .collect(Collectors.toList());

//        usersNames.add("Maksat");
//        usersNames.remove("Ariet");

//        System.out.println(usersNames);

        List<Integer> numbers = List.of(1, 2, 3, 4, 4, 1, 11, 23, 11);

//        Set<Integer> uniqueNumbers = numbers.stream()
//                .collect(Collectors.toSet());

//        LinkedHashSet<Integer> uniqueNumbers = numbers.stream()
//                        .collect(
//                                Collectors.toCollection(
//                                        LinkedHashSet::new
//                                )
//                        );
//
//        System.out.println("Unique numbers : " + uniqueNumbers);

//        Optional<Integer> min = numbers.stream()
//                .reduce(
//                        (a, b) -> {
//                            if (a < b) {
//                                return a;
//                            }
//                            return b;
//                        }
//                );
//
//        if (min.isPresent()) {
//            System.out.println("Min : " + min.get());
//        }

//        User user = null;
//        Optional<User> optionalUser = Optional.ofNullable(user);
//        if (optionalUser.isPresent()) {
//            User ourUser = optionalUser.get();
//            System.out.println("Name : " + ourUser.getName());
//        }
//        if (optionalUser.isEmpty()) {
//            System.out.println("No user was found");
//        }

//        int multiply = numbers.stream()
//                .reduce(
//                        1,
//                        (a, b) -> a * b
//                );

//        Optional<Integer> multiply = numbers.stream()
//                        .reduce((a, b) -> a * b);

        // Object может быть null

//        if (multiply.isPresent()) {
//            System.out.println("Сумма : " + multiply.get());
//        } else {
//            System.out.println("Empty");
//        }

    }

    static class User {

        int id;
        String name;
        int age;

        User(int id, String name, int age) {
            this.id = id;
            this.name = name;
            this.age = age;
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
        public String toString() {
            return name;
        }
    }
}
