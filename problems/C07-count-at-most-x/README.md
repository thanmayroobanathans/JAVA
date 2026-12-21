---
id: C07
title: How Many Are at Most x?
difficulty: Easy
co: 0
module: Road to tourist · Pupil
tags: Binary search, Sorting
book: Road to tourist lesson: 22-cp-pupil
samples: 2
tier: 1
rating: 1200
limit: 1500
---
# How Many Are at Most x?

Given an array of `N` integers and `Q` queries, answer each query `x`: **how many array elements are ≤ x?**

## Input
- Line 1: `N Q` (1 ≤ N, Q ≤ 100 000)
- Line 2: `N` integers (−10^9 ≤ a_i ≤ 10^9)
- Next `Q` lines: one integer `x` each

## Output
One answer per line.

## Hints

- Sort once: O(N log N). Then each query is a binary search: O(log N).
- You want the first index whose value is > x (an *upper bound*). That index equals the count.

## Editorial

Checking every element per query is O(N·Q) = 10^10, far too slow. Sort, then binary-search the **upper bound**. Write the loop once and reuse it forever:

```java
int lo = 0, hi = n;            // answer in [lo, hi]
while (lo < hi) {
    int mid = (lo + hi) >>> 1;
    if (a[mid] <= x) lo = mid + 1; else hi = mid;
}
// lo = number of elements <= x
```
C++ has it built in: `upper_bound(a.begin(), a.end(), x) - a.begin()`; Python: `bisect_right(a, x)`.
