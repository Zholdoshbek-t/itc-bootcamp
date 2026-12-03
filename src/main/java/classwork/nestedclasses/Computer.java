package classwork.nestedclasses;

public class Computer {

    static class USB {

        String type;

        USB(String type) {
            this.type = type;
        }

        void print() {
            System.out.println("USB with type : " + type);
        }
    }

    public static void main(String[] args) {
        Computer.USB usb = new Computer.USB("USB-A");
        usb.print();
    }
}
