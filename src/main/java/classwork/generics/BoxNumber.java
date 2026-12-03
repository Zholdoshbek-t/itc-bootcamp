package classwork.generics;

public class BoxNumber<T extends Number> { // bounded type

    public T value;

    BoxNumber(T value) {
        this.value = value;
    }

    void printDoubleValue() {
        System.out.println(value.doubleValue());
    }
}
