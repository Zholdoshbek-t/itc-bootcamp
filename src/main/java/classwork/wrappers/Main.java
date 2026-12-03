package classwork.wrappers;

import java.util.Objects;

public class Main {
    public static void main(String[] args) {
        Integer a = 10;
        Integer b = Integer.valueOf(20);
        Integer c = Integer.valueOf("4023");
        System.out.println(a + b);

        // Autoboxing
        int number = 10;
        Integer wrappedNumber = number; // Integer wrappedNumber = Integer.valueOf(number);
        // Unboxing
        int unwrappedNumber = wrappedNumber; // int unwrappedNumber = wrappedNumber.intValue();

        Double nullD = null;
        double d = 0;
        System.out.println(nullD);
        System.out.println(d);
//        double d = nullD;
//        System.out.println(d);

        String text = "1a23";
//        int n = Integer.parseInt(text);
//        System.out.println(n + 10);

        Integer a1 = 100;
        Integer a2 = 100;
        System.out.println(a1.equals(a2));
        System.out.println(a1.intValue() == a2.intValue());
        Integer b1 = 1000;
        Integer b2 = 1000;
        System.out.println(b1.equals(b2));
        System.out.println(b1.intValue() == b2.intValue());
    }
}
