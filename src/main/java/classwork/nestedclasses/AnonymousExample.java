package classwork.nestedclasses;

public class AnonymousExample {
    public static void main(String[] args) {
        double iphonePrice = 1399;
        Discount regularDiscount = new Discount() {
            @Override
            public double calculate(double price) {
                return price;
            }
        };
        System.out.println("Regular price : " + regularDiscount.calculate(iphonePrice));

        Discount vipDiscount = new Discount() {
            @Override
            public double calculate(double price) {
                return price * 0.9;
            }
        };
        System.out.println("VIP price : " + vipDiscount.calculate(iphonePrice));

        System.exit(0);

        Printable printable = new Printable() {

            @Override
            public void print() {
                System.out.println("Наша собственная реализация!!!");
            }
        };

        printable.print();

        Printable printableInEnglish = new Printable() {
            @Override
            public void print() {
                System.out.println("Our realization");
            }
        };
        printableInEnglish.print();

        Greeting kyrgyzGreeting = new Greeting() {
            @Override
            public void sayHello() {
                System.out.println("Салам досум");
            }
        };
        kyrgyzGreeting.sayHello();

        Greeting germanGreeting = new Greeting() {
            @Override
            public void sayHello() {
                System.out.println("Guten Nacht");
            }
        };
        germanGreeting.sayHello();


    }
}
