package classwork.lambda;

public class UserService {

    private String name = "Service";

    void test() {
        Action action = () -> System.out.println(this.name);
        action.execute();
    }

    public static void main(String[] args) {
        UserService userService = new UserService();
        userService.test();
    }
}
