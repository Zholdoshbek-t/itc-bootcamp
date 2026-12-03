package classwork.threads4;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class Main {
    public static void main(String[] args) throws InterruptedException, ExecutionException, TimeoutException {
        System.out.println(Runtime.getRuntime().availableProcessors());
        ExecutorService executor = Executors.newFixedThreadPool(2);
//        Runnable task = () -> {
//            try {
//                System.out.println(Thread.currentThread().getName() + " executed task");
//                Thread.sleep(1000);
//            } catch (InterruptedException e) {
//                throw new RuntimeException(e);
//            }
//        };
//        executor.execute(task);
//        executor.execute(task);
//        executor.execute(task);
//        executor.execute(task);
//        System.out.println("Shutdown");
//        executor.shutdown();
//        System.out.println(executor.isShutdown());
//        boolean finished = executor.awaitTermination(4, TimeUnit.SECONDS);
//        System.out.println(finished);
//        Thread.sleep(3000);
//        System.out.println(executor.isTerminated());
//        List<Runnable> runnables = executor.shutdownNow();
//        System.out.println(runnables.size());
//        executor.execute(task); RejectedExecutionException

        Callable<Integer> callable = () -> {
//            throw new IllegalArgumentException("Smth went wrong");
            Thread.sleep(3000);
            return 10 + 20;
        };

//        List<Callable<Integer>> callables = List.of(() -> 10, () -> 20, () -> 30);
        List<Callable<Integer>> callables = List.of(callable, callable, callable);
//        List<Future<Integer>> futures = new ArrayList<>();
//
//        for (Callable<Integer> c : callables) {
//            Future<Integer> future = executor.submit(c);
//            futures.add(future);
//        }
        List<Future<Integer>> futures = executor.invokeAll(callables);
        System.out.println("FINISHED");
        System.out.println(futures.size());
        Integer any = executor.invokeAny(callables);
        System.out.println(any);
//        executor.submit(() -> System.out.println("Hello"));
//        Future<Integer> future = executor.submit(callable);
        executor.shutdown();
//        try {
//            System.out.println(future.get());
//        } catch (ExecutionException e) {
//            Throwable cause = e.getCause();
//            System.out.println(cause.getMessage());
//        }
//        System.out.println(future.get(2, TimeUnit.SECONDS));
//        System.out.println(future.isDone());
//        System.out.println("Callable finished");












    }
}
