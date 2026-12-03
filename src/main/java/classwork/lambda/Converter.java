package classwork.lambda;

@FunctionalInterface
public interface Converter<T, R> {

    R convert(T value);

    public static void main(String[] args) {
        Converter<String, Integer> length = str -> str.length();
        int sanzharsNameLength = length.convert("Sanzhar");
        System.out.println("Length of the name Sanzhar is equal to " + sanzharsNameLength);
    }
}
