package playground.int_abstract;

public class IntMain {
    public static void main(String[] args) {
        AnInterface anInterface = new AnInterface() {
            @Override
            public void foo() {
                System.out.println(x);;
            }
        };
        anInterface.foo();
    }
}
