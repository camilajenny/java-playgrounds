package playground.int_abstract;

public class Aclass implements AnInterface {
    public void bar() {
        System.out.println("bar");
        foo();
    }

    public static void main(String[] args) {
        new Aclass().bar();
    }
}
