package classwork.nestedclasses;

public class Shop {

    public void printReceipt(String product, double price) {
        String prefix = "[INFO] ";
        int count = 10;
        class Receipt {
            public void print() {
                System.out.printf(prefix + "{Product : %s, price : %f}\n", product, price);
                System.out.println("Count : " + count);
            }
        }

        Receipt receipt = new Receipt();
        receipt.print();
    }

    public static void main(String[] args) {
        Shop shop = new Shop();
        shop.printReceipt("Iphone 18", 1300.99);
    }
}
