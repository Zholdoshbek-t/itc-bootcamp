package classwork.old;

public class Rectangle {

    double width;
    double height;

    double getArea() {
        return width * height;
    }

    double getPerimeter() {
        return 2 * (width + height);
    }

    void printInfo() {
        System.out.println("Ширина = " + width);
        System.out.println("Высота = " + height);
        System.out.println("Площадь = " + getArea());
        System.out.println("Периметр = " + getPerimeter());
    }
}
