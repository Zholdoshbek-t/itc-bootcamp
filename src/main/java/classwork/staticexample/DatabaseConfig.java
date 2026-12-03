package classwork.staticexample;

public class DatabaseConfig {

    static String url;

    static {
        url = "jdbc:postgresql://localhost/app";
        System.out.println("Class initialized");
    }

    public static void main(String[] args) {
    }
}
