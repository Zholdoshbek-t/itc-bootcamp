package classwork.abstractclasses;

public class Piano implements Soundable {

    @Override
    public void sound() {
        System.out.println("Playing Mozart");
    }
}
