package classwork.threads;

public class Notes {
    public static void main(String[] args) {
       Thread thread1 = new Thread(() -> {
           for (int i = 0; i < 5; i++) {
               System.out.println("Поток 1");
           }
       });
       Thread thread2 = new Thread(() -> {
           for (int i = 0; i < 5; i++) {
               System.out.println("Поток 2");
           }
       });
       Thread thread3 = new Thread(() -> {
           for (int i = 0; i < 5; i++) {
               System.out.println("Поток 3");
           }
       });

       thread1.start();
       thread2.start();
       thread3.start();
    }
}
