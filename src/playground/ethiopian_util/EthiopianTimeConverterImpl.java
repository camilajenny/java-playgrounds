package playground.ethiopian_util;

import static playground.ethiopian_util.EthiopianPeriod.DAY;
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

        final var sunrise = getSunrise(date);
        final var sunset = getSunset(date);

        return LocalDateTime.of(date, et.period() == DAY ? sunrise : sunset)
            .plusHours(et.hour())
            .plusMinutes(et.minute())
            .plusSeconds(et.second());
    }

    @Override public EthiopianDateTime toEthiopianDateTime(LocalDateTime dateTime) {
        int jdn = gregorianToJDN(
            dateTime.getYear(),
            dateTime.getMonthValue(),
            dateTime.getDayOfMonth()
        );

        EthiopianDate date = toEthiopianDate(jdn);
        final var localTime = dateTime.toLocalTime();
        final var localDate = LocalDate.of(dateTime.getYear(), dateTime.getMonth().getValue(), dateTime.getDayOfMonth());
        final var sunrise = getSunrise(localDate);
        final var sunset = getSunset(localDate);

        if(localTime.isBefore(sunrise))
            date = date.previousDay();

        EthiopianTime time = toEthiopianTime(localTime, sunrise, sunset);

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

    private LocalTime getSunrise(LocalDate date) {
        if (!config.useRealSunrise()) {
            return LocalTime.of(6, 0);
        }

        LocalTime sunrise = SunTimeCalculator.sunrise(
            date,
            config.latitude(),
            config.longitude()
        );

        return sunrise != null ? sunrise : LocalTime.of(6, 0);
    }

    private LocalTime getSunset(LocalDate date) {
        if (!config.useRealSunrise()) {
            return LocalTime.of(18, 0);
        }

        LocalTime sunset = SunTimeCalculator.sunset(
            date,
            config.latitude(),
            config.longitude()
        );

        return sunset != null ? sunset : LocalTime.of(18, 0);
    }


    private EthiopianTime toEthiopianTime(LocalTime time, LocalTime sunrise, LocalTime sunset) {
        EthiopianPeriod period;
        int etHour;
        int etMinute;
        if (time.isBefore(sunrise)) {
            period = NIGHT;
            etHour = 24 - sunset.getHour() + time.getHour();
            etMinute = 60 - sunset.getMinute() + time.getMinute();
            if (etMinute > 60) {
                etHour += 1;
                etMinute -= 60;
            }
        } else if (time.isBefore(sunset)) {
            period = DAY;
            etHour = time.getHour() - sunrise.getHour();
            etMinute = time.getMinute() - sunrise.getMinute();
            if (etMinute < 0) {
                etHour -= 1;
                etMinute += 60;
            }
        } else {
            period = NIGHT;
            etHour = time.getHour() - sunset.getHour();
            etMinute = time.getMinute() - sunset.getMinute();
            if (etMinute < 0) {
                etHour -= 1;
                etMinute += 60;
            }
        }

        if (etHour > 12)
            etHour %= 12;

        return new EthiopianTime(etHour, etMinute, time.getSecond(), period);
    }

    private LocalDate convertEthiopianToGregorianDate(int year, int month, int day) {
        int jdn = ethiopianToJDN(year, month, day);
        return jdnToGregorian(jdn);
    }

    private int ethiopianToJDN(int year, int month, int day) {
        return 1724221
            + 365 * (year - 1)
            + (year / 4)
            + 30 * (month - 1)
            + day - 1;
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
