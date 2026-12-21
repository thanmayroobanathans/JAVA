---
id: C01
title: Sum Without Overflow
difficulty: Easy
co: 0
module: Road to tourist · Newbie
tags: Implementation, long, Fast I/O
book: Road to tourist lesson: 21-cp-newbie
samples: 2
tier: 0
rating: 800
limit: 1000
---
# Sum Without Overflow

Read `N` integers and print their sum.

This looks trivial, but it's the first lesson of competitive programming: **the sum does not fit in an `int`**, and with `N = 200 000` a slow input method can cost you the whole time limit.

## Input
- Line 1: `N` (1 ≤ N ≤ 200 000)
- Line 2: `N` integers `a_i` (−10^9 ≤ a_i ≤ 10^9)

## Output
The sum.

## Hints

- The sum can reach 2·10^14, so use `long` (`long long` in C++). Python ints never overflow.
- `Scanner` is slow for big inputs. Use the fast reader from the starter template.

## Editorial

Use a 64-bit accumulator. The real lesson is the **template**: a buffered byte reader for input and one `PrintWriter` (flushed once) for output. `Scanner` + `System.out.println` can be 10× slower on large I/O; on Codeforces that alone can turn Accepted into Time Limit Exceeded.
