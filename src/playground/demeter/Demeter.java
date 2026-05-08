package playground.demeter;

public class Demeter {
    public static void main(String[] args) {
        A a = new A();
        System.out.println(a.b().c().d().s());
    }

    static class A {
        private B b = new B();

        B b() {
            return b;
        }
    }

    static class B {
        private C c = new C();

        C c() {
            return c;
        }
    }

    static class C {
        private D d = new D();

        D d() {
            return d;
        }
    }

    static class D {
        String s() {
            return "s";
        }
    }
}
