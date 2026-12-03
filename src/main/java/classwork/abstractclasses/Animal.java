package classwork.abstractclasses;

public abstract class Animal implements Soundable, Movable {

    private static int animalsCount;

    private String name;
    private int age;

    public Animal(String name, int age) {
        this.name = name;
        this.age = age;
        animalsCount++;
    }

    public Animal() {
        animalsCount++;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public static int getAnimalsCount() {
        return animalsCount;
    }
}
