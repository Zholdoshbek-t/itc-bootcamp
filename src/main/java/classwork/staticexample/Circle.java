package classwork.staticexample;

public class Circle extends Shape {

    public Circle(double length) {
        super(length);
    }

    @Override
    public void printArea() {
        System.out.println("Circle area = " + (getLength() * 10));
    }
}
