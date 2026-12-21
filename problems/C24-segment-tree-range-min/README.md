---
id: C24
title: Range Minimum with Updates (Segment Tree)
difficulty: Hard
co: 0
module: Road to tourist · Candidate Master
tags: Segment tree, Data structures
book: Road to tourist lesson: 25-cp-candidate-master
samples: 2
tier: 4
rating: 1900
limit: 2000
---
# Range Minimum with Updates (Segment Tree)

Maintain an array under `Q` operations:
- `1 i x`: set `a_i = x`
- `2 l r`: print `min(a_l, …, a_r)`

## Input
- Line 1: `N Q` (1 ≤ N, Q ≤ 200 000)
- Line 2: initial array (|a_i| ≤ 10^9)
- Next `Q` lines: operations

## Output
One line per type-2 operation.

## Hints

- Min has no inverse, so the Fenwick subtraction trick fails. Use a segment tree.
- Iterative (bottom-up) segment tree: leaves at `size + i`, parent `p = (min of 2p, 2p+1)`. Queries walk `l` and `r` up towards each other.

## Editorial

A segment tree stores an associative operation over every power-of-two block, giving O(log N) update and query for **any** associative operation (min, max, gcd, sum, matrix product…). The bottom-up version below is ~15 lines and very fast. Use half-open `[l, r)` internally to avoid off-by-ones.
