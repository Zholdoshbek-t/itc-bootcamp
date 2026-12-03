package classwork.abstractclasses;

public class Dog extends Animal {

    public Dog(String name, int age) {
        super(name, age);
    }

    public Dog() {

    }

    @Override
    public void sound() {
        System.out.println("Woof woof!");
    }

    @Override
    public void move() {
        System.out.println("Dog is moving");
    }
}
