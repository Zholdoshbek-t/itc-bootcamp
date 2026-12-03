package classwork.nestedclasses;

public class House {

    private String address;
    private String name;

    House(String address) {
        this.address = address;
        this.name = address;
    }

    class Room {

        private String name;

        Room(String name) {
            this.name = name;
        }

        void print() {
            System.out.println(name);
            System.out.println(this.name);
            System.out.println(House.this.name); // Outer.this
        }

        void printInfo() {
            System.out.println(name + " находится в доме : " + address);
        }
    }

    public static void main(String[] args) {
        House house = new House("Чуй 222");
        House house2 = new House("Малдыбаева 1");
        House.Room kitchen = house.new Room("Кухня");
        House.Room bedroom = house2.new Room("Спальня");
        kitchen.print();
//        bedroom.printInfo();
    }
}
