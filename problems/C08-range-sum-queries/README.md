---
id: C08
title: Range Sum Queries
difficulty: Easy
co: 0
module: Road to tourist · Pupil
tags: Prefix sums
book: Road to tourist lesson: 22-cp-pupil
samples: 2
tier: 1
rating: 1200
limit: 1500
---
# Range Sum Queries

Answer `Q` queries `l r`: the sum of `a_l + … + a_r` (1-indexed, inclusive).

## Input
- Line 1: `N Q` (1 ≤ N, Q ≤ 200 000)
- Line 2: `N` integers (|a_i| ≤ 10^9)
- Next `Q` lines: `l r` (1 ≤ l ≤ r ≤ N)

## Output
One sum per line.

## Hints

- Precompute `pre[i] = a_1 + … + a_i` with `pre[0] = 0`.
- Then sum(l..r) = `pre[r] − pre[l−1]`. Each query is O(1).

## Editorial

Prefix sums turn every range-sum query into one subtraction. It's the simplest example of the most important CP idea: **precompute once, answer fast**. 1-indexed `pre` with `pre[0] = 0` avoids special cases. If the array changed between queries, you'd need a Fenwick tree (C22).
