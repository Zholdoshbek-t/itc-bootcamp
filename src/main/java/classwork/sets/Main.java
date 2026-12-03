package classwork.sets;

import java.util.Comparator;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

public class Main {
    public static void main(String[] args) {
        Set<Integer> a = new HashSet<>(List.of(10, 20, 30, 40));
        Set<Integer> b = new HashSet<>(List.of(8, 12, 23, 41));
        Set<Integer> collectedSets = new HashSet<>();
        collectedSets.addAll(a);
        collectedSets.addAll(b);
        System.out.println("Объединение : " + collectedSets);

        Set<Integer> importantNumbers = new HashSet<>(Set.of(20, 30, 12, 23));
        collectedSets.retainAll(importantNumbers);
        System.out.println("Пересечение : " + collectedSets);

        int aSum = 0;
        for (Integer n: a) {
            aSum += n;
        }
        int bSum = 0;
        for (Integer n: b) {
            bSum += n;
        }
        System.out.println("Разность : " + (aSum - bSum));
        finish();

        User u1 = new User(1, "Zair");
        User u2 = new User(2, "Anna");
        User u5 = new User(5, "Tim");
        User u3 = new User(3, "Bob");
        Set<User> users = new TreeSet<>(
                Comparator.comparing(User::getName)
        );
        users.add(u1);
        users.add(u2);
        users.add(u3);
        users.add(u5);
        users.forEach(user -> System.out.println(user.id + " : " + user.name));
//        users.forEach(user -> System.out.println(user.name));
        finish();

        Set<Integer> nums = new TreeSet<>();
        nums.add(1);
        nums.add(12);
        nums.add(13);
        nums.add(8);
        nums.add(4);
        System.out.println(nums);
        finish();


//        Set<String> names = new LinkedHashSet<>();
//        names.add("C");
//        names.add("A");
//        names.add("B");
//        User u1 = new User(1, "Anna");
//        User u2 = new User(1, "Bob");
//        System.out.println(u1 == u2);
//        System.out.println(u1.equals(u2));
//
//        Set<User> users = new HashSet<>();
//        users.add(u1);
//        users.add(u2);
//        System.out.println(users.size());

//        System.exit(0);

        List<String> popularNames = List.of("Max", "Sam", "Bob");
        List<String> retainNames = List.of("Nargiza");

        Set<Integer> numbers = Set.of(1, 2, 3, 4);
        System.out.println(numbers);
//        finish();

        Set<String> names = new HashSet<>(
                Set.of("Tilek", "Asan")
        );
        names.add("Sanzhar");
        names.add("Sanzhar");
        names.add("Ariet");
        names.add("Ariet");
        names.add("Nargiza");
        names.add("Nargiza");
        names.addAll(popularNames);

        for (String name : names) {
            System.out.println(name);
        }
        names.forEach(name -> System.out.println(name));

        System.out.println(names);
        names.remove("Ariet");
//        names.removeAll(popularNames);
        names.retainAll(retainNames);
        System.out.println(names);
        boolean containsSanzhar = names.contains("Sanzhar");
        System.out.println("Contains Sanzhar : " + containsSanzhar);
        names.clear();
        System.out.println("Empty : " + names.isEmpty());
        System.out.println("Size : " + names.size());
    }

    static void finish() {
        System.exit(0);
    }
}
