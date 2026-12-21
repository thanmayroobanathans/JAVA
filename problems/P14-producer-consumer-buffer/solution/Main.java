import java.util.Scanner;

class MessageBuffer {
    private String message;
    private boolean full = false;

    public synchronized void put(String msg) throws InterruptedException {
        while (full) wait();
        message = msg;
        full = true;
        System.out.println("Produced: " + msg);
        notifyAll();
    }

    public synchronized String take() throws InterruptedException {
        while (!full) wait();
        String msg = message;
        message = null;
        full = false;
        System.out.println("Consumed: " + msg);
        notifyAll();
        return msg;
    }
}

class Producer implements Runnable {
    private final MessageBuffer buffer;
    private final int count;
    Producer(MessageBuffer buffer, int count) { this.buffer = buffer; this.count = count; }

    public void run() {
        try {
            for (int i = 1; i <= count; i++) buffer.put("Message " + i);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}

class Consumer implements Runnable {
    private final MessageBuffer buffer;
    private final int count;
    Consumer(MessageBuffer buffer, int count) { this.buffer = buffer; this.count = count; }

    public void run() {
        try {
            for (int i = 1; i <= count; i++) buffer.take();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}

public class Main {
    public static void main(String[] args) throws InterruptedException {
        int n = new Scanner(System.in).nextInt();
        MessageBuffer buffer = new MessageBuffer();
        Thread producer = new Thread(new Producer(buffer, n), "producer");
        Thread consumer = new Thread(new Consumer(buffer, n), "consumer");
        consumer.start();
        producer.start();
        producer.join();
        consumer.join();
    }
}
