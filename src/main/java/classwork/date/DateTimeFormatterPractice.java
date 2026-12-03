package classwork.date;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class DateTimeFormatterPractice {
    public static void main(String[] args) {
        LocalDate now = LocalDate.now();
//        System.out.println(now);

        DateTimeFormatter localFormatter = DateTimeFormatter.ofPattern("dd.MM.yyyy");
        DateTimeFormatter localFormatter2 = DateTimeFormatter.ofPattern("dd.MM.yy HH:mm");
        // yyyy -> year
        // MM   -> month
        // dd   -> day of the month
        // HH   -> hour
        // mm   -> minute
        // ss   -> second
//        String result = localFormatter.format(now);
//        System.out.println(result);
//        System.out.println(localFormatter2.format(LocalDateTime.now()));

        String text = "12.11.2026";
//        LocalDate parsed = LocalDate.parse("2026-12-11");
        LocalDate parsed = LocalDate.parse(text, localFormatter);
        System.out.println(parsed);
    }
}
