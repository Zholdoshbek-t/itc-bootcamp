package classwork.enums;

public enum OrderStatus {

    NEW(1, "Order is new"),
    IN_PROGRESS(2, "Order is in progress"),
    SUCCESS(3, "Order is successful"),
    FAILED(4, "Order is failed");

    private final int number;
    private final String description;

    OrderStatus(int number, String description) {
        this.number = number;
        this.description = description;
    }

    public String getDescription() {
        return description;
    }

}
