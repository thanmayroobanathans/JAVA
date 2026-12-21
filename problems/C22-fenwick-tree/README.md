---
id: C22
title: Point Update, Range Sum (Fenwick Tree)
difficulty: Medium
co: 0
module: Road to tourist · Expert
tags: Fenwick tree, BIT, Data structures
book: Road to tourist lesson: 24-cp-expert
samples: 2
tier: 3
rating: 1700
limit: 2000
---
# Point Update, Range Sum (Fenwick Tree)

Maintain an array under `Q` operations:
- `1 i x`: set `a_i = x`
- `2 l r`: print `a_l + … + a_r`

## Input
- Line 1: `N Q` (1 ≤ N, Q ≤ 200 000)
- Line 2: the initial array (|a_i| ≤ 10^9)
- Next `Q` lines: operations (|x| ≤ 10^9)

## Output
One line per type-2 operation.

## Hints

- Prefix sums (C08) break as soon as values change: every update would be O(N).
- A Fenwick tree stores partial sums so that both update and prefix-sum take O(log N), using `i & -i`.
- Setting `a_i = x` is adding `x − a_i`. Keep a copy of the current array.

## Editorial

The **Fenwick tree / Binary Indexed Tree**: node `i` stores the sum of the `i & -i` elements ending at `i`. Update walks `i += i & -i`, query walks `i -= i & -i`. Twelve lines of code for O(log N) operations, so learn it by heart. A segment tree (C24) does the same and much more, at the cost of more code.
