package classwork.date;

import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;

public class ZonePractice {
    public static void main(String[] args) {
        ZoneId moscow = ZoneId.of("Europe/Moscow");
        ZoneId london = ZoneId.of("Europe/London");
        ZonedDateTime now = ZonedDateTime.now();
        ZonedDateTime moscowTime = ZonedDateTime.now(moscow);
        ZonedDateTime londonTime = ZonedDateTime.now(london);
        System.out.println(now);
        System.out.println(moscowTime);
        System.out.println(londonTime);

        Instant instant = Instant.now();
        System.out.println(instant.atZone(moscow));
        System.out.println(instant.atZone(london));
    }
}
