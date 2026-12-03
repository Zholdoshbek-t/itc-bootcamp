package classwork.date;

import java.time.LocalDate;
import java.time.Period;

public class PeriodPractice {
    public static void main(String[] args) {
        LocalDate start = LocalDate.of(2022, 1, 1);
        LocalDate end = LocalDate.of(2024, 5, 5);
        Period period = Period.between(start, end);
        System.out.println(Period.ofDays(1));
        System.out.println(Period.ofMonths(3));
        System.out.println(Period.ofYears(1));
        System.out.println(period.plus(Period.ofMonths(6)).getMonths());
//        System.out.println(period.getDays());
//        System.out.println(period.getMonths());
//        System.out.println(period.getYears());

        LocalDate birthday = LocalDate.of(2000, 7, 1);
        int age = Period.between(
                birthday,
                LocalDate.now()
        ).getYears();
        System.out.println(age);
    }
}
