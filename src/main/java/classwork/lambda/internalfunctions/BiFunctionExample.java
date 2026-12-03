package classwork.lambda.internalfunctions;

import java.util.function.BiFunction;

public class BiFunctionExample {
    public static void main(String[] args) {
        BiFunction<Integer, Integer, Integer> multiply = (a, b) -> a * b;
        Integer result = multiply.apply(11, 11);
        System.out.println(result);
    }
}
