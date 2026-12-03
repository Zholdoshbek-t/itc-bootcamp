package classwork.nestedclasses;

public class Car {

    private static int totalCars = 100;
    private String model = "Camry";

    static class Engine {
        void start(Car car) {
            System.out.println(totalCars);
            System.out.println(car.model);
            System.out.println("Engine started");
        }
    }

    public static void main(String[] args) {
        Car car = new Car();
        Car.Engine engine = new Car.Engine();
        engine.start(car);
    }
}
