import java.util.*;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(), k = sc.nextInt();
        final int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();

        final long[] partial = new long[k];
        int[] from = new int[k], to = new int[k];
        Thread[] workers = new Thread[k];
        int base = n / k, extra = n % k, start = 0;
        for (int i = 0; i < k; i++) {
            int len = base + (i < extra ? 1 : 0);
            from[i] = start;
            to[i] = start + len - 1;
            start += len;
            final int idx = i, lo = from[i], hi = to[i];
            workers[i] = new Thread(new Runnable() {
                public void run() {
                    long s = 0;
                    for (int j = lo; j <= hi; j++) s += a[j];
                    partial[idx] = s;
                }
            });
            workers[i].start();
        }
        for (Thread t : workers) t.join();

        long total = 0;
        for (int i = 0; i < k; i++) {
            System.out.println("Chunk " + i + " [" + from[i] + ".." + to[i] + "]: " + partial[i]);
            total += partial[i];
        }
        System.out.println("Total: " + total);
    }
}
