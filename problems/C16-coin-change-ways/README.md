---
id: C16
title: Coin Change: Counting Ways (DP)
difficulty: Medium
co: 0
module: Road to tourist · Specialist
tags: Dynamic programming, Knapsack
book: Road to tourist lesson: 23-cp-specialist
samples: 2
tier: 2
rating: 1500
limit: 2000
---
# Coin Change: Counting Ways (DP)

You have unlimited coins of `N` distinct values. In how many ways can you pay exactly `X`? Order does **not** matter (`1+2` and `2+1` are the same way). Print the answer **mod 1 000 000 007**.

## Input
- Line 1: `N X` (1 ≤ N ≤ 100, 1 ≤ X ≤ 1 000 000)
- Line 2: `N` distinct coin values (1 ≤ c_i ≤ 1 000 000)

## Output
The number of ways mod 1e9+7.

## Hints

- `ways[0] = 1`. For each coin `c`, for each amount `x` from `c` up to `X`: `ways[x] += ways[x − c]`.
- Looping coins on the **outside** counts combinations; looping amounts outside would count ordered sequences.

## Editorial

**Dynamic programming** = define a state, a transition and an order. State: `ways[x]` = ways to pay `x` using the coins processed so far. Processing coins one at a time in the outer loop means each combination is counted once, in the order the coins were introduced. Swap the loops and you solve a *different* problem (ordered sums). Many CP DP bugs are exactly that swap. O(N·X) = 10^8 simple operations is fine in C++/Java, tight in Python.
