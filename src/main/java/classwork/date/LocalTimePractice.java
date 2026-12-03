package classwork.date;

import java.time.LocalTime;

public class LocalTimePractice {
    public static void main(String[] args) {
        LocalTime now = LocalTime.now();
        LocalTime nowAfterHour = now.plusHours(1);

        System.out.println(now.isBefore(nowAfterHour));
        System.out.println(now.isAfter(nowAfterHour));

//        System.out.println(now);
//        System.out.println(now.getHour());
//        System.out.println(now.getMinute());
//        System.out.println(now.getSecond());
//        System.out.println(now.getNano());
//        System.out.println(
//                now.plusHours(1).plusMinutes(10).plusSeconds(20)
//        );
//        System.out.println(
//                now.minusHours(1).minusMinutes(10).minusSeconds(20)
//        );
//        LocalTime lesson = LocalTime.of(18, 30, 10);
//        System.out.println(lesson);
    }
}
