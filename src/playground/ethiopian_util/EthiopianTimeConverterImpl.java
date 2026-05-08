package playground.ethiopian_util;

import static playground.ethiopian_util.EthiopianPeriod.NIGHT;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class EthiopianTimeConverterImpl implements EthiopianTimeConverter {

    private final EthiopianTimeConfig config;

    @Override public LocalDateTime toLocalDateTime(EthiopianDateTime et) {
        LocalDate date = convertEthiopianToGregorianDate(et.year(), et.month(), et.day());

        int westernHour = et.hour() % 12 + 6;
        if (et.period() == NIGHT)
            westernHour = (westernHour + 12) % 24;

        return LocalDateTime.of(
            date,
            LocalTime.of(westernHour, et.minute(), et.second())
        );
    }

    @Override public EthiopianDateTime convertFromLocalDateTime(LocalDateTime dateTime) {
        int jdn = gregorianToJDN(
            dateTime.getYear(),
            dateTime.getMonthValue(),
            dateTime.getDayOfMonth()
        );

        EthiopianDate date = toEthiopianDate(jdn);
        EthiopianTime time = toEthiopianTime(dateTime.toLocalTime());

        return new EthiopianDateTime(
            date.year(),
            date.month(),
            date.day(),
            time.hour(),
            time.minute(),
            time.second(),
            time.period()
        );
    }

    private EthiopianTime toEthiopianTime(LocalTime time) {
        int hour = time.getHour();

        EthiopianPeriod period;
        int etHour;

        if (hour >= 6 && hour < 18) {
            period = EthiopianPeriod.DAY;
            etHour = hour - 6;
        } else {
            period = EthiopianPeriod.NIGHT;
            etHour = (hour + 6) % 12;
        }

        if (etHour == 0) etHour = 12;

        return new EthiopianTime(etHour, time.getMinute(), time.getSecond(), period);
    }

    private LocalDate convertEthiopianToGregorianDate(int year, int month, int day) {
        int jdn = ethiopianToJDN(year, month, day);
        return jdnToGregorian(jdn);
    }

    private int ethiopianToJDN(int year, int month, int day) {
        return (1723856
            + 365 * (year - 1)
            + (year / 4)
            + 30 * (month - 1)
            + day - 1);
    }

    private LocalDate jdnToGregorian(int jdn) {
        int j = jdn + 32044;
        int g = j / 146097;
        int dg = j % 146097;
        int c = (dg / 36524 + 1) * 3 / 4;
        int dc = dg - c * 36524;
        int b = dc / 1461;
        int db = dc % 1461;
        int a = (db / 365 + 1) * 3 / 4;
        int da = db - a * 365;

        int y = g * 400 + c * 100 + b * 4 + a;
        int m = (da * 5 + 308) / 153 - 2;
        int d = da - (m + 4) * 153 / 5 + 122;

        int year = y - 4800 + (m + 2) / 12;
        int month = (m + 2) % 12 + 1;
        int day = d + 1;

        return LocalDate.of(year, month, day);
    }

    private int gregorianToJDN(int year, int month, int day) {
        int a = (14 - month) / 12;
        int y = year + 4800 - a;
        int m = month + 12 * a - 3;

        return day
            + (153 * m + 2) / 5
            + 365 * y
            + y / 4
            - y / 100
            + y / 400
            - 32045;
    }

    private EthiopianDate toEthiopianDate(int jdn) {
        int r = (jdn - 1723856) % 1461;
        int n = r % 365 + 365 * (r / 1460);

        int year = 4 * ((jdn - 1723856) / 1461) + (r / 365) - (r / 1460);
        int month = n / 30 + 1;
        int day = n % 30 + 1;

        return new EthiopianDate(year, month, day);
    }
}
