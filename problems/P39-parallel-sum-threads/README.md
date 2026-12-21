---
id: P39
title: Parallel Array Sum with Threads and join()
difficulty: Medium
co: 2
module: B · Book: Threads
tags: Threads, Runnable, join()
book: Ch 9 · The Thread Class and the Runnable Interface (p.258), Controlling Threads (p.262)
samples: 1
---
# Parallel Array Sum with Threads and join()

Split an array into `K` nearly equal **contiguous chunks** (the first `N % K` chunks get one extra element). Sum each chunk in **its own thread**, wait for all with `join()`, then print each chunk's sum in chunk order and the total.

## Input Format
- Line 1: `N K` (1 ≤ K ≤ N)
- Line 2: `N` integers

## Output Format
```
Chunk 0 [from..to]: <sum>
...
Total: <total>
```
`from` and `to` are inclusive indexes. Print only **after** all threads have finished.

## Hints

- Store each thread's result in its own slot of a `long[] partial`. No sharing means no locking needed.
- Start all threads first, then `join()` them all. Joining inside the start loop would run them one by one.

## Editorial

Each worker writes only to `partial[i]`, so there's no shared mutable state and no `synchronized` needed. `join()` also guarantees *visibility*: everything a thread wrote before ending is seen by the thread that joined it. Printing from `main` after the joins keeps the output in a fixed order.
