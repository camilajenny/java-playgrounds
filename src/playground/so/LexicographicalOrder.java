package so;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class LexicographicalOrder {
    public static void main(String[] args) {
        List<Container> list = new ArrayList<>();
    list.add(new Container("4", 4));
    list.add(new Container("4", 12));
    list.add(new Container("4", 1));
    list.add(new Container("12", 4));
    list.add(new Container("12", 12));
    list.add(new Container("12", 1));
    list.add(new Container("1", 4));
    list.add(new Container("1", 12));
    list.add(new Container("1", 1));

        System.out.println("Lexical Order: " + String.join(list.stream().map(Container::getS).toList().toString()));
        list.sort(Comparator.comparing(Container::getS)
                .thenComparing(Container::getX)
        );

        for (Container c : list) {
            System.out.println(c.getS() + " : " + c.getX());
        }
    }

    public static class Container {
        private String s;
        private Integer x;

        public Container(String s, Integer x) {
            this.s = s;
            this.x = x;
        }

        public Integer getX() {
            return this.x;
        }

        public String getS() {
            return this.s;
        }
    }
}
