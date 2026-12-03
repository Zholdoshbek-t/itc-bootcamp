package classwork.abstractclasses;

public class Doctor implements Soundable {

    @Override
    public void play() {
        System.out.println("Doctor has no time on play");
    }

    @Override
    public void sound() {
        System.out.println("I'm a doctor");
    }
}
