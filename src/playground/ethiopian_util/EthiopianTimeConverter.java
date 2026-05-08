package playground.ethiopian_util;

import java.time.LocalDateTime;

public interface EthiopianTimeConverter {

    LocalDateTime toLocalDateTime(EthiopianDateTime et);

    EthiopianDateTime convertFromLocalDateTime(LocalDateTime dateTime);
}
