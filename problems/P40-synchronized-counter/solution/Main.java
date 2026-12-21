import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

class SyncCounter {
    private int count;
    synchronized void increment() { count++; }
    synchronized int get() { return count; }
}

public class Main {
    static long blockCount = 0;
    static final Object LOCK = new Object();

    public static void main(String[] args) throws InterruptedException {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        final int m = sc.nextInt();
        final SyncCounter sync = new SyncCounter();
        final AtomicInteger atomic = new AtomicInteger();

        Thread[] threads = new Thread[t];
        for (int i = 0; i < t; i++) {
            threads[i] = new Thread(new Runnable() {
                public void run() {
                    for (int j = 0; j < m; j++) {
                        sync.increment();
                        atomic.incrementAndGet();
                        synchronized (LOCK) { blockCount++; }
                    }
                }
            });
            threads[i].start();
        }
        for (Thread th : threads) th.join();

        System.out.println("synchronized method: " + sync.get());
        System.out.println("AtomicInteger: " + atomic.get());
        System.out.println("synchronized block: " + blockCount);
        System.out.println("Expected: " + (long) t * m);
    }
}
