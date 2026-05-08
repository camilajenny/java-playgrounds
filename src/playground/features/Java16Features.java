package playground.features;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;

import static java.util.stream.Collectors.toList;

public class Java16Features {
    public static void main(String[] args) {
        // map multi example
        Stream.of("foo", "bar", "baz")
                .mapMulti((s, a) -> List.of(s, s))
                .forEach(System.out::println);

        List<Integer> integers = Arrays.asList(1, 2, 3, 4, 5);
        double percentage = .01;
        List<Double> evenDoubles = integers.stream()
                .<Double>mapMulti((integer, consumer) -> {
                    if (integer % 2 == 0) {
                        consumer.accept((double) integer * ( 1 + percentage));
                    }
                })
                .toList();

        System.out.println(evenDoubles);
    }
}
