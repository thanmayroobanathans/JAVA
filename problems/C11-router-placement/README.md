---
id: C11
title: Router Placement (Binary Search the Answer)
difficulty: Medium
co: 0
module: Road to tourist · Specialist
tags: Binary search on answer, Greedy
book: Road to tourist lesson: 23-cp-specialist
samples: 2
tier: 2
rating: 1400
limit: 1500
---
# Router Placement (Binary Search the Answer)

There are `N` houses on a street at distinct positions `x_i`. You must install `K` Wi-Fi routers **in houses** (at most one per house) so that the **minimum distance between any two routers is as large as possible**. Print that largest possible minimum distance.

## Input
- Line 1: `N K` (2 ≤ K ≤ N ≤ 100 000)
- Line 2: `N` distinct integers (0 ≤ x_i ≤ 10^9)

## Output
The largest possible minimum distance.

## Hints

- If you can achieve minimum distance `d`, you can also achieve any smaller `d`. The answer is monotone.
- For a fixed `d`, greedily put a router in the leftmost house, then in the next house at least `d` away, and so on. Count how many fit.
- Binary search the largest `d` for which the greedy fits `K` routers.

## Editorial

**Binary search on the answer** is one of the highest-value patterns in CP: whenever "can we achieve X?" is monotone in X and easy to check, search over X. The check here is the greedy (sorted positions, place whenever the gap ≥ d), which is O(N). Total O(N log(max x)). Template: keep `lo` always feasible, `hi` always infeasible, stop when they're adjacent.
