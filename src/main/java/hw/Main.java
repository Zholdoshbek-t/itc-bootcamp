package hw;

import javax.print.attribute.standard.RequestingUserName;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.BrokenBarrierException;

import static java.lang.Thread.currentThread;

public class Main {
    public static void main(String[] args) {
        // Practice #1: Hello Threads
//        Thread w1 = new Thread(() -> {
//            for (int i = 0; i < 5; i++)
//                System.out.println(Thread.currentThread().getName());
//            }
//        );
//        Thread w2 = new Thread(() -> {
//            for (int i = 0; i < 5; i++)
//                System.out.println(Thread.currentThread().getName());
//        }
//        );
//        Thread w3 = new Thread(() -> {
//            for (int i = 0; i < 5; i++)
//                System.out.println(Thread.currentThread().getName());
//        }
//        );
//        w1.setName("Worker-1");
//        w2.setName("Worker-2");
//        w3.setName("Worker-3");
//
//        w1.start();
//        w2.start();
//        w3.start();
        // Practice #2: Countdown
//        Runnable r1 = new Runnable() {
//            @Override
//            public void run() {
//                for (int i = 5; i > 0; i--) {
//                    System.out.println(i);
//                    try {
//                        Thread.sleep(1000);
//                    } catch (InterruptedException e) {
//                        System.out.println(e);
//                    }
//                }
//            }
//        };
//        Thread runThread = new Thread(r1);
//        runThread.start();
        // Practice #3: join
//        Thread worker = new Thread() {
//            public void run() {
//                try {
//                    Thread.sleep(2000);
//                    System.out.println("file loaded");
//                } catch (InterruptedException e) {
//                    System.out.println(e);
//                }
//            }
//        };
//        try {
//            worker.start();
//            worker.join();
//        } catch (InterruptedException e) {
//            System.out.println(e);
//        }
//        System.out.println("Continuing program...");
        // Practice #4: start vs run
//        Runnable r1 = new Runnable() {
//            @Override
//            public void run() {
//                System.out.println(currentThread().getName());
//            }
//        };
//        r1.run();
//        Thread t1 = new Thread(r1);
//        t1.start();
//        // Runnable работает внутри метода main, поэтому выводится название 'main';
//        // Thread создаёт новый отдельный поток, поэтому выводится название 'Thread-0'

        // HW
        Runnable downloadable = new Runnable() {
            @Override
            public void run() {
                System.out.printf("%s: ", currentThread().getName());
                for (int i = 20; i <= 100; i += 20) {
                    System.out.printf("%d%% ", i);
                    try {
                        Thread.sleep(500);
                    } catch (InterruptedException e) {
                        System.out.println(e);
                    }
                }
                System.out.println();
            }
        };
        List<Thread> threads = new ArrayList<>();
        for (int i = 0; i < 3; i++) {
            threads.add(new Thread(downloadable));
        }
        threads.forEach( (t) -> {
            t.start();
            try {
                t.join();
            } catch (InterruptedException e) {
                System.out.println(e);
            }
        });
        System.out.println("All downloads completed");
    }
}
