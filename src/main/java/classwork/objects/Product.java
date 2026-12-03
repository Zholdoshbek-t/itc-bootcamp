package classwork.objects;

public class Product implements Cloneable {

    private String name;
    private int price;

    public Product(String name, int price) {
        this.name = name;
        this.price = price;
    }

    @Override
    public Product clone() {
        try {
            return  (Product) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    @Override
    public String toString() {
        return "Name: " + name + " Price: " + price;
    }
}
