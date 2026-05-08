package playground.time;

import java.sql.Date;
import java.time.*;
import java.time.temporal.TemporalAccessor;
import java.time.temporal.TemporalAdjuster;
import java.time.temporal.TemporalAdjusters;
import java.util.stream.IntStream;

public class Trickster {
    public static void main(String[] args) {
        var zone = ZoneId.of("Europe/Warsaw");

        var start = ZonedDateTime.of(2025, 9, 29, 2, 0, 0, 0, zone);
        var end   = ZonedDateTime.of(2025, 9, 30, 0, 0, 0, 0, zone);

        var period = Period.between(start.toLocalDate(), end.toLocalDate());
        var duration = Duration.between(start, end);

        System.out.println("Period: "
                + period.getDays() + " day(s)");
        System.out.println("Duration: "
                + duration.toHours() + " hours");

        var now = LocalDate.now();
        var monday = now.with(TemporalAdjusters.firstInMonth(DayOfWeek.MONDAY));

        var aDate = LocalDate.of(2005, 3, 2);
        aDate.plusDays(100).minusWeeks(3);
        assert aDate.getYear() == 2005;
        assert aDate.getMonth().equals(Month.MARCH);
        assert aDate.getDayOfMonth() == 2;

        var date = Date.valueOf(aDate);
        var fullCircle = date.toLocalDate().atStartOfDay().toInstant(ZoneOffset.UTC).atZone(ZoneId.of("Europe/Warsaw")).toLocalDate();
        var fullCircleDate = Date.valueOf(fullCircle);
        assert date.equals(fullCircleDate);
    }
}
