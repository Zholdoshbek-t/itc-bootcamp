package classwork.date;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

public class LocalDateTimePractice {
    public static void main(String[] args) {
        LocalDateTime now = LocalDateTime.now();
        System.out.println(now);
        System.out.println(
                now
                        .plusYears(1)
                        .plusMonths(1)
                        .plusDays(1)
                        .plusHours(1)
                        .plusMinutes(1)
                        .plusSeconds(1)
//                        .minusYears(1) и тд
        );


//        LocalDate nowDate = now.toLocalDate();
//        LocalTime nowTime = now.toLocalTime();
//        System.out.println(nowDate);
//        System.out.println(nowTime);

//        LocalDate date = LocalDate.of(2026, 12, 31);
//        LocalTime time = LocalTime.of(22, 22);
//        LocalDateTime endOfYear = LocalDateTime.of(date, time);
//        LocalDateTime endOfYear = LocalDateTime.of(
//                2026, 12, 31, 9, 0
//        );
//        System.out.println(endOfYear);
    }
}
