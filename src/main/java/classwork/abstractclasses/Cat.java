package classwork.abstractclasses;

public class Cat extends Animal {

    public Cat(String name, int age) {
        super(name, age);
    }

    public Cat() {

    }

    @Override
    public void sound() {
        System.out.println("Meow meow!");
    }

    @Override
    public void move() {
        System.out.println("Cat is moving");
    }
}
