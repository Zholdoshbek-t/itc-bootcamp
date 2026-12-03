package classwork.staticexample;

public class Main {

    public static void main(String[] args) {
        Shape[] shapes = {
                new Circle(12),
                new Triangle(54)
        };

        for (Shape shape : shapes) {
            shape.printArea();
        }

        Person p1 = new Person("Samat", 24);
        Person.printTotalStudentsAmount();
        Person p2 = new Person("Maksat", 25);
        Person.printTotalStudentsAmount();
        Person p3 = new Person("Maksat", 25);
        Person.printTotalStudentsAmount();

        System.out.println(p1);
        System.out.println(p2);
        p1.intro();
        p2.intro();
    }
}
