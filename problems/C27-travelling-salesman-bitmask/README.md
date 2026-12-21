---
id: C27
title: Delivery Route (Bitmask DP / TSP)
difficulty: Hard
co: 0
module: Road to tourist · Candidate Master
tags: Bitmask DP, DP, TSP
book: Road to tourist lesson: 25-cp-candidate-master
samples: 2
tier: 4
rating: 2000
limit: 2500
---
# Delivery Route (Bitmask DP / TSP)

A courier starts at city 0, must visit every city **exactly once**, and return to city 0. `d[i][j]` is the travel time from `i` to `j` (not necessarily symmetric). Find the minimum total time.

## Input
- Line 1: `N` (2 ≤ N ≤ 15)
- Next `N` lines: `N` integers, the matrix `d` (`d[i][i] = 0`, 1 ≤ d[i][j] ≤ 1000 otherwise)

## Output
The minimum tour length.

## Hints

- Trying all (N−1)! orders is ~8.7·10^10 for N = 15. Too slow.
- `dp[mask][v]` = shortest path that starts at 0, visits exactly the cities in `mask`, and ends at `v`.
- Answer = min over v of `dp[full][v] + d[v][0]`.

## Editorial

**Bitmask DP** replaces "which order" with "which set + where am I": 2^N·N states, N transitions each, so O(2^N·N²) ≈ 7·10^6 for N = 15. Iterate masks in increasing order: adding a city only makes the mask bigger, so every state is final before it's used. Recognising "N ≤ 20 ⇒ probably subsets" is a key contest instinct.
