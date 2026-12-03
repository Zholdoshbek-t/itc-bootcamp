package classwork.lambda.internalfunctions;

import java.util.function.BiConsumer;

public class BiConsumerExample {
    public static void main(String[] args) {
        BiConsumer<String, Integer> userInfo = (name, age) -> System.out.println(name + " : " + age);
        userInfo.accept("Samat", 24);
    }
}
