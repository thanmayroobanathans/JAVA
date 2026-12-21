---
id: P14
title: Producer–Consumer with wait() and notify()
difficulty: Hard
co: 2
module: M7 · Multithreading
tags: Threads, synchronized, wait/notify
book: Ch 9 · Synchronization (p.268), Thread State (p.277)
samples: 2
---
# Producer–Consumer with wait() and notify()

A **single-slot** `MessageBuffer` is shared by two threads:

- The **Producer** puts `Message 1`, `Message 2`, … `Message N` into the buffer.
- The **Consumer** takes them out and processes them.

Use `synchronized`, `wait()` and `notify()` (or `notifyAll()`) so that:
- the Consumer **waits** while the buffer is empty,
- the Producer **waits** while the buffer is full,
- each side **notifies** the other after changing the buffer.

Print from **inside** the synchronized `put` and `take` methods, so the order is fixed:
- in `put`, after storing: `Produced: <message>`
- in `take`, after removing: `Consumed: <message>`

`main` must start both threads and wait for them with `join()`.

## Input Format
One integer `N`, the number of messages.

## Output Format
`2N` lines alternating `Produced: Message i` / `Consumed: Message i`.

## Constraints
- 1 ≤ N ≤ 200

## Hints

- Always call `wait()` inside a `while` loop that rechecks the condition, never an `if`. Spurious wake-ups are real.
- `wait()` and `notify()` must be called while holding the lock, i.e. inside `synchronized`, or you get `IllegalMonitorStateException`.
- Use a `boolean full` flag plus a `String message` field.

## Editorial

The buffer is the *monitor*: both methods are `synchronized` on it, and `wait()` releases that lock while sleeping, so the other thread can get in. The `while` loop around `wait()` protects against waking up when the condition still isn't true. Because a single slot forces strict alternation, and each print happens while holding the lock, the output is deterministic even though two threads run. The book builds the same producer/consumer idea with a URL queue in Chapter 9; `java.util.concurrent.BlockingQueue` does all of this for you in real projects.
