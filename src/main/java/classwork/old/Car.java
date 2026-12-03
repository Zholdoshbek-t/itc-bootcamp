package classwork.old;

public class Car {

    String brand;
    String model;
    int year;
    int mileage;

    void printCarInfo() {
        System.out.println(brand + " " + model + ", " + year);
        System.out.println("Пробег : " + mileage + " км");
        System.out.println();
    }

    void drive(int mileageDriven) {
//        mileage = mileage + mileageDriven;
        mileage += mileageDriven;
    }
}
