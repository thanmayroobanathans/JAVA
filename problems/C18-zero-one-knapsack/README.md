---
id: C18
title: 0/1 Knapsack
difficulty: Medium
co: 0
module: Road to tourist · Expert
tags: DP, Knapsack
book: Road to tourist lesson: 24-cp-expert
samples: 2
tier: 3
rating: 1600
limit: 2000
---
# 0/1 Knapsack

`N` items, item `i` has weight `w_i` and value `v_i`. Choose a subset with total weight ≤ `W` and maximum total value. Each item can be taken **at most once**.

## Input
- Line 1: `N W` (1 ≤ N ≤ 100, 1 ≤ W ≤ 100 000)
- Next `N` lines: `w_i v_i` (1 ≤ w_i ≤ 100 000, 1 ≤ v_i ≤ 10^9)

## Output
The maximum total value.

## Hints

- `best[c]` = max value with capacity c using the items seen so far.
- Iterate capacity **downwards** for each item, so the item isn't reused in the same round.

## Editorial

The 1-D knapsack: for each item, `for c = W down to w: best[c] = max(best[c], best[c-w] + v)`. Going **down** guarantees `best[c-w]` still refers to the previous item set. Going **up** would be the *unbounded* knapsack (compare with C16's loop direction). O(N·W) time, O(W) memory, values up to 10^11 so use `long`.
