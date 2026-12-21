---
id: C02
title: Balanced Cut
difficulty: Easy
co: 0
module: Road to tourist · Newbie
tags: Prefix sums, Implementation
book: Road to tourist lesson: 21-cp-newbie
samples: 2
tier: 0
rating: 900
limit: 1000
---
# Balanced Cut

You have a row of `N` boxes with weights `a_1 … a_N`. A **cut** after position `i` (1 ≤ i < N) splits the row into a left part `a_1..a_i` and a right part `a_{i+1}..a_N`.

Count the cuts where both parts weigh exactly the same.

## Input
- Line 1: `N` (1 ≤ N ≤ 200 000)
- Line 2: `N` integers (−10^9 ≤ a_i ≤ 10^9)

## Output
The number of balanced cuts.

## Hints

- Left sum after position i is a running prefix sum. Right sum is `total − left`.
- Don't recompute sums for every cut. That's O(N²).

## Editorial

Compute the total once. Walk left to right keeping `left`; a cut is balanced when `2·left == total`. One pass, O(N). Use 64-bit sums. Weights can be negative, so several cuts can be balanced (e.g. `1 −1 1 −1`).
