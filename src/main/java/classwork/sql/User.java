package classwork.sql;

public class User {

    long id;
    String name;
    String email;

    User (long id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }

    @Override
    public String toString() {
        return String.format("[%d | %s | %s]", id, name, email);
    }
}
