package classwork.enums;

public class Main {
    public static void main(String[] args) {
        Order order = new Order();
        order.printStatus();
        order.changeStatus(OrderStatus.IN_PROGRESS);
        order.printStatus();
        order.changeStatus(OrderStatus.SUCCESS);
        order.printStatus();

//        switch (order.getStatus()) {
//            case NEW -> System.out.println("New order");
//            case IN_PROGRESS -> System.out.println("In progress");
//            case SUCCESS -> System.out.println("Success");
//            case FAILED -> System.out.println("Failed(");
//        }

//        if (OrderStatus.SUCCESS == order.getStatus()) {
//            System.out.println("Good");
//        } else if (OrderStatus.FAILED == order.getStatus()) {
//            System.out.println("Very bad");
//        }

//        OrderStatus[] orderStatuses = OrderStatus.values();
//        for (OrderStatus orderStatus : orderStatuses) {
//            System.out.println(orderStatus.name());
//            System.out.println(orderStatus.ordinal());
//        }
//
//        System.out.println(OrderStatus.NEW.name());
//        System.out.println(OrderStatus.NEW.ordinal());
    }
}
