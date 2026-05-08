package playground.int_abstract;

public interface AnInterface {
    int x = 10;

    default void foo() {
        System.out.println("foo");
    }
}
