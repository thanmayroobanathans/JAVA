---
id: P04
title: Total Distance from Merged Step Counts
difficulty: Easy
co: 1
module: M2 · Arrays
tags: Arrays, Array copy, Sum
book: Ch 4 · Arrays (p.114), Using Arrays (p.117)
samples: 2
---
# Total Distance from Merged Step Counts

You are given the step counts a person logged on **two consecutive days** (one number per walk). Merge both days into **one array**, then find the total distance covered. Every step covers **1 unit**.

## Input Format
- Line 1: integer `N`, walks on day 1
- Line 2: `N` space-separated step counts
- Line 3: integer `M`, walks on day 2
- Line 4: `M` space-separated step counts

## Output Format
```
Merged steps: <all N+M counts separated by spaces>
Total distance covered: <total> units
```

## Constraints
- 1 ≤ N, M ≤ 100
- 0 ≤ step count ≤ 100000

## Hints

- Create `int[] merged = new int[n + m]` and copy both arrays in.
- `System.arraycopy(src, 0, dest, offset, length)` copies a block in one call.
- The total can be large; a `long` is safe.

## Editorial

Allocate an array of size `n + m`, copy day 1 into the front and day 2 after it (`System.arraycopy` or two loops). Then one pass sums it. The book's *Using Arrays* section shows `System.arraycopy` and why arrays have a fixed length once created.
