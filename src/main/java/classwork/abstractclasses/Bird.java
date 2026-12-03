package classwork.abstractclasses;

public class Bird extends Animal {


    @Override
    public void sound() {
        System.out.println("I'm a bird");
    }

    @Override
    public void move() {
        System.out.println("Bird is moving");
    }
}
