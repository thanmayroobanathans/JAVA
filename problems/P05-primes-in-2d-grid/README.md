---
id: P05
title: Locate Primes in a 2D Grid
difficulty: Medium
co: 1
module: M2 · Arrays
tags: 2D Arrays, Nested loops, Primes
book: Ch 4 · Multidimensional Arrays (p.119)
samples: 2
---
# Locate Primes in a 2D Grid

Yashna is analysing a 2D grid of numbers. Find every **prime** in the grid and print its coordinates.

Scan the grid **row by row, left to right**. Rows and columns are numbered from 0.

## Input Format
- Line 1: two integers `R C`
- Next `R` lines: `C` space-separated integers each

## Output Format
One line per prime, in scan order:
```
Prime <value> found at (<row>, <col>)
```
If the grid contains no prime, print `No prime numbers found`.

## Constraints
- 1 ≤ R, C ≤ 20
- -1000 ≤ value ≤ 100000

## Hints

- Declare the grid as `int[][] grid = new int[r][c];`.
- Reuse an `isPrime` helper. Negative numbers, 0 and 1 are not prime.

## Editorial

Read into `int[r][c]`, then use two nested loops with a `found` flag. Java's 2D arrays are really *arrays of arrays* (`grid[i]` is itself an `int[]`), which is why `grid[i].length` gives the row length.
