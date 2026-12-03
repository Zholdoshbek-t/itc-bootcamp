package classwork.threads;

public class MyThread extends Thread {

    @Override
    public void run() {
        System.out.println("Working... " + Thread.currentThread());
    }
}
