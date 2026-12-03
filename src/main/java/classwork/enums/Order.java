package classwork.enums;

public class Order {

    private OrderStatus status;

    public Order() {
        this.status = OrderStatus.NEW;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void changeStatus(OrderStatus newStatus) {
        this.status = newStatus;
    }

    public void printStatus() {
        System.out.println(status.getDescription());
    }
}
