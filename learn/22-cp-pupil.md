---
title: Road to tourist 2: Pupil (1200–1399)
co: 0
chapter: Road to tourist · 🟩 Pupil
pages: -
practice: C06, C07, C08, C09, C10
---
## What this tier is about

Recognising the **standard tools** that turn an O(N²) idea into O(N log N) or O(N).

## Must-know

**Sorting + greedy.** Many problems become obvious once sorted. Prove the greedy with an *exchange argument*: "if an optimal answer didn't take the greedy choice, swapping it in doesn't make things worse".

**Binary search** on a sorted array, with one template you trust:
```java
int lo = 0, hi = n;                 // find first index with a[i] > x
while (lo < hi) {
    int mid = (lo + hi) >>> 1;
    if (a[mid] <= x) lo = mid + 1; else hi = mid;
}
```

**Prefix sums** (1-D and 2-D): range sums in O(1) after O(N) preprocessing. Difference arrays do the reverse: many range *updates*, one final pass.

**Two pointers / sliding window** whenever moving one end can only move the other end in one direction.

**Basic number theory:**
- `gcd(a, b)` by Euclid, `lcm = a / gcd * b` (divide first to avoid overflow)
- Sieve of Eratosthenes for all primes ≤ 10⁷
- Factorising one number by trial division up to √n

**Sweep line:** turn intervals into +1/−1 events, sort, scan.

## Java-specific

- `Arrays.sort(int[])` uses a quicksort that adversarial tests can make O(N²) (this is a real Codeforces "hack"). Shuffle first, or sort a `long[]`/`Integer[]`, or use `Collections.sort` on a list.
- `TreeMap` / `TreeSet` give sorted keys with `floorKey`, `ceilingKey`, `higher`, `lower`. They are binary search on a set that changes.

## Practice

- C06–C10 below.
- Codeforces **1200–1400**, especially tags *greedy, sortings, binary search, two pointers*: codeforces.com/problemset?tags=1200-1400
- CSES "Sorting and Searching" (first half).
