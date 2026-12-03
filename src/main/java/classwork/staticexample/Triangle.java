package classwork.staticexample;

public class Triangle extends Shape {

    public Triangle(double length) {
        super(length);
    }

    @Override
    public void printArea() {
        System.out.println("Triangle area = " + (getLength() * getLength()));
    }
}
