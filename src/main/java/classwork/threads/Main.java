package classwork.threads;

public class Main {
    public static void main(String[] args) throws InterruptedException {
//        Thread thread = Thread.currentThread();
//        System.out.println(thread.getName());

//        Thread thread = new Thread();
//        Thread thread1 = new Thread();
//        System.out.println(thread.getName());
//        System.out.println(thread1.getName());

//        Runnable task = () -> System.out.println("Запущен поток : " + Thread.currentThread().getName());
//        Thread thread = new Thread(task);
//        thread.start();
//        thread.run();

//        System.out.println("Программа запущена в потоке : " + Thread.currentThread().getName());

//        MyThread myThread = new MyThread();
//        myThread.start();

//        Thread a = new Thread(() -> {
////            System.out.println("Working!");
//            try {
//                Thread.sleep(2000);
//            } catch (InterruptedException e) {
//                System.out.println("Thread interrupted!");
//            }
//            System.out.println("Worker is done!");
////            for (int i = 0; i < 5; i++) {
////                System.out.println("A : " + i);
////            }
//        });
//        Thread b = new Thread(() -> {
//            try {
//                Thread.sleep(2000);
//            } catch (InterruptedException e) {
//                System.out.println("Thread interrupted!");
//            }
//            for (int i = 0; i < 5; i++) {
//                System.out.println("B : " + i);
//            }
//        });
//        b.start();
//        b.join();
//        a.start();
////        a.join();
//        a.join();
////        Thread.sleep(1000);
////        a.interrupt();
//        System.out.println("Main finished!");
////        b.start();

//        Thread thread = new Thread(
//                () -> System.out.println("Working : " + Thread.currentThread().getName()),
//                "My-Worker-0"
//        );
////        thread.setName("My-Worker-0");
//        thread.start();
//        Thread thread2 = new Thread(
//                () -> System.out.println("Working : " + Thread.currentThread().getName()),
//                "My-Worker-1"
//        );
////        thread2.start();
//        System.out.println(thread.getId());
//        System.out.println(thread2.getId());

//        Runnable task = () -> {
//            try {
//                Thread.sleep(1000);
//            } catch (InterruptedException e) {
//                throw new RuntimeException(e);
//            }
//            System.out.println("Closing DB connections");
//        };
//        Thread dbThread = new Thread(task);
//        System.out.println(dbThread.getState());
////        dbThread.setDaemon(true);
//        dbThread.start();
//        System.out.println(dbThread.getState());
//        System.out.println("Main done");
//        Thread.sleep(1000);
//        System.out.println(dbThread.getState());

        Counter counter = new Counter(); // хранится в Heap и является Shared object
        Thread a = new Thread(() -> {
            for (int i = 0; i < 10000; i++) {
                counter.increment();
            }
        });
        Thread b = new Thread(() -> {
            for (int i = 0; i < 10000; i++) {
                counter.increment();
            }
        });
        a.start();
        b.start();
        // Heap Stack в Java

        // Race Condition

        Thread.sleep(10000);
        counter.print();
    }
}
