package classwork.abstractclasses;

public interface Soundable {

    void sound();

    default void play() {
        System.out.println("I'm playing");
    }
}
