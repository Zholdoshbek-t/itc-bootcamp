package classwork.date;

import java.time.LocalDate;
import java.time.Month;

public class LocalDatePractice {
    public static void main(String[] args) {
        LocalDate today = LocalDate.now();
//        LocalDate tomorrow = today.plusDays(1);

//        System.out.println(today.lengthOfMonth());
//        System.out.println(today.lengthOfYear());

//        System.out.println(today.isAfter(tomorrow));
//        System.out.println(today.isBefore(tomorrow));
//        System.out.println(today.isEqual(LocalDate.now()));

//        LocalDate leapYear = LocalDate.of(2024, 1, 1);
//        System.out.println("Leap year ? " + leapYear.isLeapYear());

//        System.out.println(today.withYear(2030));
//        System.out.println(today.withMonth(12));
//        System.out.println(today.withDayOfMonth(30));
//
//        System.out.println(today.withYear(2016).withMonth(12).withDayOfMonth(31));

//        LocalDate todayAfter10Days = today.plusDays(10);

//        System.out.println(today);
//        System.out.println(todayAfter10Days);
//        System.out.println(today.plusMonths(1));
//        System.out.println(today.plusWeeks(1));
//        System.out.println(today.plusYears(2));
//        System.out.println(today.minusDays(10));
//        System.out.println(today.minusWeeks(1));
//        System.out.println(today.minusMonths(1));
//        System.out.println(today.minusYears(1));

//        System.out.println(today);
//        System.out.println(today.getYear());
//        System.out.println(today.getMonth());
//        System.out.println(today.getMonthValue());
//        System.out.println(today.getDayOfMonth());
//        System.out.println(today.getDayOfWeek());
//        System.out.println(today.getDayOfYear());

        LocalDate birthday = LocalDate.of(2000, 1, 1);
        LocalDate birthday2 = LocalDate.of(2000, Month.JANUARY, 1);
//        System.out.println(birthday);
//        System.out.println(birthday2);
    }
}
