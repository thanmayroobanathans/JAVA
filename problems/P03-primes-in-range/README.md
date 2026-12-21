---
id: P03
title: Prime Numbers in a Range
difficulty: Easy
co: 1
module: M1 · Fundamentals
tags: for loop, Nested loops, Primes
book: Ch 4 · Statements (p.100)
samples: 2
---
# Prime Numbers in a Range

Arun has to print every prime number between `start` and `end` (**both inclusive**). Use a `for` loop.

A prime is a number greater than 1 whose only divisors are 1 and itself.

## Input Format
Two integers `start end` on one line.

## Output Format
All primes in the range, in increasing order, separated by single spaces, on one line.
If there are none, print `No prime numbers found`.

## Constraints
- 0 ≤ start ≤ end ≤ 100000

## Hints

- Write a helper `static boolean isPrime(int n)`.
- You only need to test divisors up to √n: `for (int d = 2; (long) d * d <= n; d++)`.
- 0 and 1 are not prime.

## Editorial

Trial division up to √n is fast enough here (at most ~100000 numbers × ~316 checks). Build the output with a `StringBuilder` and add a space before every prime except the first.
