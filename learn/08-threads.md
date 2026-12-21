---
title: Threads, synchronized, wait() and notify()
co: 2
chapter: Ch 9 Threads
pages: 257–284
practice: P14, P39, P40
---
## Creating a thread (p.258)

```java
class Worker implements Runnable {          // preferred: keeps your class free to extend others
    public void run() { System.out.println("working"); }
}
Thread t = new Thread(new Worker(), "worker-1");
t.start();      // NOT t.run(): run() would just execute on the current thread

Thread t2 = new Thread(() -> System.out.println("lambda works too"));
```

## Controlling threads (p.262)

| call | effect |
|---|---|
| `start()` | begin running `run()` concurrently |
| `Thread.sleep(ms)` | pause the *current* thread (throws `InterruptedException`) |
| `t.join()` | wait until `t` finishes |
| `t.interrupt()` | politely ask `t` to stop (wakes it from sleep/wait) |
| `setDaemon(true)` | JVM may exit while it's still running |

A thread dies when `run()` returns (p.267).

## Thread states (p.277)
`NEW → RUNNABLE ⇄ BLOCKED / WAITING / TIMED_WAITING → TERMINATED`.

## The problem: race conditions

`count++` is three steps (read, add, write). Two threads can both read 5 and both write 6, and an update is lost (practice P40).

## synchronized (p.268–275)

Every object has a **lock (monitor)**. A `synchronized` method or block holds it, so only one thread at a time can be inside code locked on the same object.

```java
synchronized void increment() { count++; }   // locks `this`

void add(String url) {
    synchronized (queue) { queue.add(url); } // lock just the critical section
}

static synchronized void f() { ... }         // locks the Class object
```

Synchronization also guarantees **visibility**: changes made under a lock are seen by the next thread that takes it.

## wait() / notify(): coordinating threads

The book's Chapter 9 producer/consumer example uses a shared queue. The textbook pattern:

```java
public synchronized void put(String msg) throws InterruptedException {
    while (full) wait();       // releases the lock while waiting!
    message = msg; full = true;
    notifyAll();               // wake anyone waiting on this object
}

public synchronized String take() throws InterruptedException {
    while (!full) wait();
    full = false;
    notifyAll();
    return message;
}
```

Rules:
1. Call `wait`/`notify` **only while holding that object's lock** (inside `synchronized`), else `IllegalMonitorStateException`.
2. Always `wait()` in a **while** loop, never an `if`: recheck the condition after waking.
3. `notifyAll()` is the safe default; `notify()` wakes just one arbitrary waiter.

## Deadlock
Thread A holds lock 1 and wants lock 2; B holds 2 and wants 1, so both wait forever. Avoid by always acquiring locks in the same order.

## Concurrency utilities (p.282)
For real code, prefer `java.util.concurrent`: `ExecutorService` thread pools, `BlockingQueue` (a ready-made producer/consumer buffer), `AtomicInteger`, `ConcurrentHashMap`, `CountDownLatch`.

```java
ExecutorService pool = Executors.newFixedThreadPool(4);
Future<Integer> f = pool.submit(() -> 6 * 7);
System.out.println(f.get());
pool.shutdown();
```

## Self-check
- Why does calling `run()` instead of `start()` "work" but run sequentially?
- What does `wait()` do with the lock that `sleep()` doesn't?
- Why is the P14 output deterministic even though there are two threads?
