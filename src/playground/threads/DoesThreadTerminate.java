package playground.threads;

public class DoesThreadTerminate {
    public static void main(String[] args) {
        var t = new Thread(() -> {
            try {
                Thread.sleep(2_000);
                System.out.println("terminated");
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        });
        t.setName("foo");
        t.setDaemon(true);
        t.start();
        System.out.println("running");
        while (true) {

        }
    }
}
