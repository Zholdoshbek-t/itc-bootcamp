package classwork.generics;

public class Box<T> {

    private T value;

    public void setValue(T value) {
        this.value = value;
    }

    public T getValue() {
        return value;
    }
}

//public class Box {
//
//    private Object value;
//
//    public void setValue(Object value) {
//        this.value = value;
//    }
//
//    public Object getValue() {
//        return value;
//    }
//}
