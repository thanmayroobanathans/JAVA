---
title: Road to tourist 1: Newbie (< 1200)
co: 0
chapter: Road to tourist · ⬜ Newbie
pages: -
practice: C01, C02, C03, C04, C05
---
## What this tier is about

Turning a statement into a correct program **quickly**: reading input in odd formats, loops, arrays, strings, simulation, and not overflowing. Most Div. 3/4 A–B problems are here.

## Must-know

- **Data types:** `int` up to ~2.1·10⁹, `long` up to ~9.2·10¹⁸. Sums of many numbers → `long`. In C++ `long long`.
- **Fast I/O** (lesson 0). On Codeforces, slow input alone can cause TLE.
- **Counting with arrays:** `int[26]` for letters, `int[maxValue+1]` when values are small.
- **Hash maps / sets** when values are large or not integers.
- **Simulation:** do exactly what the statement says, carefully. Draw small cases on paper first.
- **Parity, divisibility, min/max tricks:** a lot of easy problems are one observation away.

## Classic mistakes at this level

```java
int a = 100000, b = 100000;
long wrong = a * b;          // overflow happens BEFORE the widening: 1410065408
long right = (long) a * b;   // 10000000000
```
- Printing `1.0E9` instead of `1000000000` (use integer types for integer answers).
- Forgetting the case `n = 1`.
- Using `==` to compare `String`s or `Integer`s in Java.

## Practice

- The five C-problems below.
- Codeforces problems rated **800–1100**: codeforces.com/problemset?tags=800-1100 (sort by "solved" count, do 30–50 of them).
- AtCoder Beginner Contest problems A–C.
- CSES "Introductory Problems".

**You're ready to move on when** you can solve most 1000-rated problems in under 20 minutes without hints.
