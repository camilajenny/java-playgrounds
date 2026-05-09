package playground.ethiopian_util;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import org.junit.jupiter.api.Test;

class EthiopianTimeConverterImplTest {

    @Test
    void shouldConvertEthiopianDateToGregorian() {
        // given
        EthiopianTimeConverter converter =
            new EthiopianTimeConverterImpl(EthiopianTimeConfig.ADDIS_ABABA);

        EthiopianDateTime et = new EthiopianDateTime(
            2015, 1, 1,
            1, 0, 0,
            EthiopianPeriod.DAY
        );

        // when
        LocalDateTime result = converter.toLocalDateTime(et);

        // then
        assertEquals(LocalDate.of(2022, 9, 11), result.toLocalDate());
    }

    @Test
    void shouldMapDayTimeCorrectly() {
        EthiopianTimeConverter converter =
            new EthiopianTimeConverterImpl(EthiopianTimeConfig.ADDIS_ABABA);

        EthiopianDateTime et = new EthiopianDateTime(
            2015, 1, 1,
            1, 0, 0,
            EthiopianPeriod.DAY
        );

        LocalDateTime result = converter.toLocalDateTime(et);

        assertEquals(7, result.getHour()); // 6 + 1
    }

    @Test
    void shouldMapNightTimeCorrectly() {
        // given
        EthiopianTimeConverter converter =
            new EthiopianTimeConverterImpl(EthiopianTimeConfig.ADDIS_ABABA);

        EthiopianDateTime et = new EthiopianDateTime(
            2015, 1, 1,
            1, 0, 0,
            EthiopianPeriod.NIGHT
        );

        // when
        LocalDateTime result = converter.toLocalDateTime(et);

        // then
        assertEquals(19, result.getHour()); // 18 + 1
    }

    @Test
    void shouldHandleMidnightWrap() {
        // given
        EthiopianTimeConverter converter =
            new EthiopianTimeConverterImpl(EthiopianTimeConfig.ADDIS_ABABA);

        EthiopianDateTime et = new EthiopianDateTime(
            2015, 1, 1,
            12, 0, 0,
            EthiopianPeriod.NIGHT
        );

        // when
        LocalDateTime result = converter.toLocalDateTime(et);

        // then
        assertEquals(6, result.getHour()); // wraps to next day morning
    }

    @Test
    void shouldRoundTripConversion() {
        // given
        EthiopianTimeConverter converter =
            new EthiopianTimeConverterImpl(EthiopianTimeConfig.ADDIS_ABABA);

        LocalDateTime original = LocalDateTime.of(2023, 3, 15, 10, 30);

        // when
        EthiopianDateTime et = converter.toEthiopianDateTime(original);
        LocalDateTime back = converter.toLocalDateTime(et);

        // then
        assertEquals(original.getYear(), back.getYear());
        assertEquals(original.getMonth(), back.getMonth());
        assertEquals(original.getDayOfMonth(), back.getDayOfMonth());
    }
}