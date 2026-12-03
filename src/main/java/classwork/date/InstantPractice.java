package classwork.date;

import java.time.Duration;
import java.time.Instant;

public class InstantPractice {
    public static void main(String[] args) throws InterruptedException {
        Instant now = Instant.now();
        System.out.println(now.getEpochSecond());
        System.out.println(now.toEpochMilli());
//        Instant start = Instant.now();
//
//        // какой-то код или метод
//        Thread.sleep(3000);
//
//        Instant end = Instant.now();
//
//        Duration duration = Duration.between(start, end);
//
//        System.out.println(duration.toMillis());
    }
}
