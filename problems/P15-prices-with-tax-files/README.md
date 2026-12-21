---
id: P15
title: Final Prices with Tax (File I/O)
difficulty: Easy
co: 2
module: M8 · File I/O
tags: FileWriter, BufferedReader, PrintWriter
book: Ch 11 · File Streams (p.358), Stream Wrappers (p.349)
samples: 2
---
# Final Prices with Tax (File I/O)

Ella wants to add **10% tax** to her purchases using files:

1. Write the entered prices to a file named **`prices.txt`**.
2. Read the prices back from `prices.txt`.
3. Add 10% tax to each and write the taxed amounts to **`tax.txt`**.
4. Display the taxed amounts.

## Input Format
- Line 1: integer `N`
- Line 2: `N` space-separated prices (doubles)

## Output Format
The taxed amounts on one line, each with **2 decimal places**, separated by a space.

## Constraints
- 1 ≤ N ≤ 10

## Hints

- `try (PrintWriter pw = new PrintWriter(new FileWriter("prices.txt"))) { ... }` closes the file for you.
- Read it back with `BufferedReader.readLine()` and `Double.parseDouble`.
- File methods throw the checked `IOException`; declare `main(...) throws IOException` or catch it.

## Editorial

This is the classic *wrapper stream* pattern from Chapter 11: `FileWriter` knows how to reach the file, and `PrintWriter` adds handy `println`/`printf`. **try-with-resources** (Ch 6, p.184) guarantees `close()` runs, which also flushes the data to disk. Forgetting to close a writer is the #1 reason a file comes out empty.
