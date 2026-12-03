package classwork.inheritance;

public class Child extends Parent {

    String name = "Child";

    void print() {
        System.out.println(name);
        System.out.println(super.name);
    }
}
