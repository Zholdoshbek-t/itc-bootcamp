package classwork.abstractclasses;

public class Main {

    public static void main(String[] args) {

        Animal dog = new Dog("Dog", 2);
        Movable cat = new Cat("Cat", 3);
        Movable bird = new Bird();
        Soundable doctor = new Doctor();
        Soundable piano = new Piano();
        doctor.play();

        Soundable[] soundables = {
                doctor, piano
        };
        dog.move();
        dog.sound();
        cat.move();
        bird.move();

        for (Soundable soundable : soundables) {
            soundable.sound();
        }

        System.out.println("Total amount of animals : " + Animal.getAnimalsCount());
    }
}
