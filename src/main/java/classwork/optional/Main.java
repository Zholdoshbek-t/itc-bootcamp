package classwork.optional;

import classwork.sets.User;

import java.util.Optional;

public class Main {
    public static void main(String[] args) {
        String name = findUserById(1)
                .filter(u -> u.getAge() >= 21)
                .map(u -> u.getName())
                .orElse("Unknown");
        System.out.println(name);

        User guestUser = new User(-999, "Default User");
//        User user = findUserById(1).orElse(defaultUser);
//        System.out.println(user.getName());

//        String name = findUserById(1)
//                .map(u -> u.getName())
//                .orElse("Default");
//        System.out.println(name);

//        User user = findUserById(1)
//                .orElseGet(() -> createGuestUser());
//        System.out.println(user.getName());

//        User user = findUserById(1)
//                .orElseThrow(() -> new RuntimeException("User was not found"));
//        System.out.println(user.getName());

        Optional<User> user = findUserById(1);
//        Optional<String> name = user.map(User::getName);

//        if (name.isEmpty()) {
//            System.out.println("No name");
//        } else {
//            System.out.println(name.get());
//        }

//        String name = user
//                .map(u -> u.getName())
//                .orElse("Noname");
//        System.out.println(name);

//        Optional<Optional<Address>> address = findUserById(1)
//                .map(u -> findAddressByUser(u));
//        Optional<Address> address = findUserById(1)
//                .flatMap(u -> findAddressByUser(u));


//        Optional<User> user = findUserById(1);
//        user.ifPresent(u -> {
//            System.out.println(u.getName());
//        });
//        user.ifPresentOrElse(
//                u -> System.out.println(u.getName()),
//                () -> System.out.println("User not found")
//        );
//        if (user.isPresent()) {
//            System.out.println("User exists");
//            User ourUser = user.get();
//            System.out.println(ourUser.getName());
//        } else {
//            User user1 = user.get();
//            System.out.println("User is empty");
//        }
//        if (user != null) {
//            System.out.println(user.getName());
//        } else {
//            System.out.println("User not found");
//        }
        User existingUser = new User(1, "Aidar");
//        Optional<User> optionalUser = Optional.of(existingUser);
//        Optional<User> optionalUser = Optional.ofNullable(existingUser);
//        Optional<User> empty = Optional.empty();
    }

    static User findUserByName(String name) {
        // работа с бд
        // найдено
        // return user;
        // не найдено
        return null;
    }

    static Optional<User> findUserById(int id) {
        // найдено
//        return Optional.of(user);
        // не найдено
//        return Optional.empty();
        User existingUser = new User(1, "Aidar");
        return Optional.ofNullable(existingUser);
    }

    static User createGuestUser() {
        System.out.println("Creating guest user...");
        return new User(100, "Guest");
    }

    static Optional<Address> findAddressByUser(User user) {
        return null;
    }

    static class Address {
        // ...
    }
}
