---
id: P40
title: Race Condition vs synchronized Counter
difficulty: Medium
co: 2
module: B · Book: Threads
tags: synchronized, Race condition, AtomicInteger
book: Ch 9 · Serializing Access to Methods (p.269)
samples: 1
---
# Race Condition vs synchronized Counter

`T` threads each increment a shared counter `M` times. Implement the counter **three** ways and print the final values:

1. `SyncCounter` with a `synchronized` `increment()`,
2. `AtomicCounter` using `java.util.concurrent.atomic.AtomicInteger`,
3. a plain `long` updated inside a `synchronized (lock) { ... }` **block**.

All three must reach exactly `T × M`.

## Input Format
`T M`

## Output Format
```
synchronized method: <value>
AtomicInteger: <value>
synchronized block: <value>
Expected: <T*M>
```

## Hints

- `count++` is really read, add, write: three steps another thread can interleave with.
- `AtomicInteger.incrementAndGet()` does it as one atomic step without a lock.

## Editorial

Remove `synchronized` and run a few times locally: you'll see totals below `T × M` (a *lost update*). `synchronized` gives mutual exclusion plus visibility; `AtomicInteger` uses a hardware compare-and-swap instead. The book's Chapter 9 explains why locking whole methods is simplest but locking just the critical block can be cheaper.
