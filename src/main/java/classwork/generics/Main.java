package classwork.generics;

import classwork.enums.OrderStatus;

public class Main {
    public static void main(String[] args) {
        Box<Boolean> boxStr = new Box<>();
        Box<OrderStatus> boxOrderStatus = new Box<>();
        boxOrderStatus.setValue(OrderStatus.NEW);
        boxStr.setValue(true);
        Boolean value = boxStr.getValue();

        Pair<Integer, String> nameAgeSamat = new Pair<>(23, "Samat");
        Pair<String, Integer> nameAgeMaks = new Pair<>("Maks", 22);
        nameAgeSamat.print();
        nameAgeMaks.print();

        BoxNumber<Integer> a = new BoxNumber<>(123);
        BoxNumber<Double> b = new BoxNumber<>(32.0);
        a.printDoubleValue();
        b.printDoubleValue();

        // Wildcard -> ?
        Box<?> wildcardBox = new Box<>();

//        System.out.println("Code compiled");
//        Box box1 = new Box();
//        box1.setValue("Text");
//        int boxInt = (int) box1.getValue();
//        System.out.println(boxInt);
//        box1.setValue("sdfd");
//        String boxString = (String) box1.getValue();
//        System.out.println(boxString);
//        box1.setValue(true);
//        boolean boxBoolean = (boolean) box1.getValue();
//        System.out.println(boxBoolean);
//        box1.setValue(OrderStatus.NEW);
//        OrderStatus boxOrderStatus = (OrderStatus) box1.getValue();
//        System.out.println(boxOrderStatus);

        print(123);
        print(true);
        print("TTTT");

        System.out.println(getFirst(123, 321));
        System.out.println(getFirst("BCC", "AAA"));
    }

    public static <V> void print(V value) {
        System.out.println(value);
    }

    public static <V> V getFirst(V first, V second) {
        return first;
    }
}
