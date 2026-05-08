package playground.ethiopian_util;

public record EthiopianTime(int hour, int minute, int second, EthiopianPeriod period) {

    public EthiopianTime {
        if (hour < 1 || hour > 12)
            throw new IllegalArgumentException("Hour must be 1-12");

        if (minute < 0 || minute > 59)
            throw new IllegalArgumentException("Invalid minute");

        if (second < 0 || second > 59)
            throw new IllegalArgumentException("Invalid second");
    }
}
