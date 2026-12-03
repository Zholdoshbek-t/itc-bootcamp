package classwork.lambda.internalfunctions;

import java.util.function.BinaryOperator;

public class BinaryExample {
    public static void main(String[] args) {
        BinaryOperator<Integer> sum = (a, b) -> a + b;
        Integer result = sum.apply(10, 20);
        System.out.println(result);
    }
}
