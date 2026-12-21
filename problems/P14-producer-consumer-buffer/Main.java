import java.util.Scanner;

class MessageBuffer {
    private String message;
    private boolean full = false;

    public synchronized void put(String msg) throws InterruptedException {
        // TODO: wait while full, store, print "Produced: ...", notify
    }

    public synchronized String take() throws InterruptedException {
        // TODO: wait while empty, remove, print "Consumed: ...", notify
        return null;
    }
}

// TODO: class Producer implements Runnable, class Consumer implements Runnable

public class Main {
    public static void main(String[] args) throws InterruptedException {
        int n = new Scanner(System.in).nextInt();
        // TODO: create buffer, start both threads, join both
    }
}
