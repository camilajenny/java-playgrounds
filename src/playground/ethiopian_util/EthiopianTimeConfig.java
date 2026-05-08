package playground.ethiopian_util;

public record EthiopianTimeConfig(
    double latitude,
    double longitude,
    boolean useRealSunrise
) {
    public static EthiopianTimeConfig ADDIS_ABABA =
        new EthiopianTimeConfig(8.9806, 38.7578, false);
}
