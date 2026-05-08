package playground.threads;

import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;

public class ThreadLocalExample {
    public static void main(String[] args) {
        var local = new TLocal();
        var t = new Thread(local);
        var t2 = new Thread(local);
        t.start();
        t2.start();
    }
}

class TLocal implements Runnable {
    private static final int[] multipliers = new int[] {2, 3, 5};
    private static AtomicInteger atomicInteger = new AtomicInteger(0);

    ThreadLocal<Integer> value = ThreadLocal.withInitial(() -> multipliers[atomicInteger.getAndUpdate(
            i -> (i + 1) % multipliers.length
    )]);

    @Override
    public void run() {
        System.out.println("Initial value: " + value.get());

        value.set(new Random().nextInt(100));

        System.out.println("Value in sub thread: " + value.get());
    }
}
