package classwork.sets;

import java.util.Objects;

//public class User implements Comparable<User> {
public class User {

    int id;
    String name;
    int age;

    public User(int id, String name) {
        this.id = id;
        this.name = name;
        this.age = 20;
    }

    public int getAge() {
        return age;
    }

    int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof User other)) return false;
//        User other = (User) obj;
        return id == other.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

//    @Override
//    public int compareTo(User o) {
//        return Integer.compare(id, o.id);
//    }
}
