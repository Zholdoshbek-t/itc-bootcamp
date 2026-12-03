package classwork.objects;

import java.util.Objects;

public class Main {
    public static void main(String[] args) throws CloneNotSupportedException {
        // == и equals

        Product product = new Product("Iphone", 1000);
        User u1 = new User(1, "Samat", 24, product);
        User u2 = u1.clone();

        System.out.println(u1);
        System.out.println(u2);
        System.out.println(u1 == u2);
        System.out.println(u1.getProduct() == u2.getProduct());
//        System.out.println(u1.getClass());
//        System.out.println(u1.getClass().getName());
//        System.out.println(u1.getClass().getSimpleName());

//        System.out.println(u1 == u2);
//        System.out.println(Objects.equals(u1, u2));
//        System.out.println(u1.hashCode());
//        System.out.println(u2.hashCode());
//        System.out.println(u1.hashCode() == u2.hashCode());
    }
}
