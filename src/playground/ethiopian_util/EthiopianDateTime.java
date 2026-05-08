package playground.ethiopian_util;

public record EthiopianDateTime(
    int year,
    int month,   // 1–13
    int day,     // 1–30 (or 5/6 for month 13)
    int hour,    // 1–12 (Ethiopian clock)
    int minute,
    int second,
    EthiopianPeriod period
) {
    public EthiopianDateTime {
        if (month < 1 || month > 13)
            throw new IllegalArgumentException("Month must be 1–13");

        if (hour < 1 || hour > 12)
            throw new IllegalArgumentException("Hour must be 1–12");

        if (minute < 0 || minute > 59)
            throw new IllegalArgumentException("Invalid minute");

        if (second < 0 || second > 59)
            throw new IllegalArgumentException("Invalid second");

        int maxDay = (month == 13)
            ? (isLeapYear(year) ? 6 : 5)
            : 30;

        if (day < 1 || day > maxDay)
            throw new IllegalArgumentException("Invalid day for month");
    }

    private boolean isLeapYear(int year) {
        return year % 4 == 3;
    }
}
