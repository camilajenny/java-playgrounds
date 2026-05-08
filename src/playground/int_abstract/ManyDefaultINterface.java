package playground.int_abstract;

public interface ManyDefaultINterface {
    default String sound() {
        return "sound";
    }

    default int age() {
        return 10;
    }
}
