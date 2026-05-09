package playground.ethiopian_util;

import java.time.*;

public class SunTimeCalculator {

    public static LocalTime sunrise(LocalDate date, double lat, double lon) {
        return calculate(date, lat, lon, true);
    }

    public static LocalTime sunset(LocalDate date, double lat, double lon) {
        return calculate(date, lat, lon, false);
    }

    // NOAA-based
    private static LocalTime calculate(LocalDate date, double lat, double lon, boolean sunrise) {
        int dayOfYear = date.getDayOfYear();

        double lngHour = lon / 15.0;

        double t = sunrise
            ? dayOfYear + ((6 - lngHour) / 24)
            : dayOfYear + ((18 - lngHour) / 24);

        double M = (0.9856 * t) - 3.289;

        double L = M + (1.916 * sin(M)) + (0.020 * sin(2 * M)) + 282.634;
        L = normalize(L);

        double RA = atan(0.91764 * tan(L));
        RA = normalize(RA);

        double Lquadrant  = (Math.floor(L / 90)) * 90;
        double RAquadrant = (Math.floor(RA / 90)) * 90;
        RA = RA + (Lquadrant - RAquadrant);
        RA = RA / 15;

        double sinDec = 0.39782 * sin(L);
        double cosDec = Math.cos(Math.asin(sinDec));

        double cosH = (cos(90.833) - (sinDec * sin(lat))) / (cosDec * cos(lat));

        if (cosH > 1) return null;   // no sunrise
        if (cosH < -1) return null;  // no sunset

        double H = sunrise
            ? 360 - acos(cosH)
            : acos(cosH);

        H = H / 15;

        double T = H + RA - (0.06571 * t) - 6.622;

        double UT = T - lngHour;
        UT = (UT + 24) % 24;

        int hour = (int) UT;
        int minute = (int) ((UT - hour) * 60);

        return LocalTime.of(hour, minute);
    }

    private static double sin(double deg) {
        return Math.sin(Math.toRadians(deg));
    }

    private static double cos(double deg) {
        return Math.cos(Math.toRadians(deg));
    }

    private static double tan(double deg) {
        return Math.tan(Math.toRadians(deg));
    }

    private static double acos(double val) {
        return Math.toDegrees(Math.acos(val));
    }

    private static double atan(double val) {
        return Math.toDegrees(Math.atan(val));
    }

    private static double normalize(double deg) {
        deg %= 360;
        return deg < 0 ? deg + 360 : deg;
    }
}