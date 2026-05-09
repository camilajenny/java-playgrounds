package playground.ethiopian_util;

public record EthiopianDate(int year, int month, int day) {

    private boolean isLeapYear(int year) {
        return year % 4 == 3;
    }

    private int getDaysInMonth(int year, int month) {
        if (month >= 1 && month <= 12) return 30;
        if (month == 13) return isLeapYear(year) ? 6 : 5;
        throw new IllegalArgumentException("Invalid month: " + month);
    }

    public EthiopianDate previousDay() {
        if (day > 1) {
            return new EthiopianDate(year, month, day - 1);
        }

        if (month > 1) {
            int prevMonth = month - 1;
            return new EthiopianDate(year, prevMonth, getDaysInMonth(year, prevMonth));
        }

        int prevYear = year - 1;
        return new EthiopianDate(
            prevYear,
            13,
            getDaysInMonth(prevYear, 13)
        );
    }
}
