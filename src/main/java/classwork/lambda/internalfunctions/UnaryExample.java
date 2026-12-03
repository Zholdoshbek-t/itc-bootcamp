package classwork.lambda.internalfunctions;

import java.util.function.Function;
import java.util.function.UnaryOperator;

public class UnaryExample {
    public static void main(String[] args) {
        UnaryOperator<Integer> square = n -> n * n;
//         Function<Integer, Integer> square = n -> n * n;
        System.out.println(square.apply(10));
    }
}
