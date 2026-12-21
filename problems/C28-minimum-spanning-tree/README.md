---
id: C28
title: Cheapest Network (Kruskal MST)
difficulty: Hard
co: 0
module: Road to tourist · Candidate Master
tags: MST, Kruskal, DSU, Greedy
book: Road to tourist lesson: 25-cp-candidate-master
samples: 2
tier: 4
rating: 1900
limit: 2000
---
# Cheapest Network (Kruskal MST)

Connect all `N` towns with cables. Each of the `M` possible cables `a b w` connects two towns at cost `w`. Find the minimum total cost to connect every town (directly or indirectly), or print `IMPOSSIBLE`.

## Input
- Line 1: `N M` (1 ≤ N ≤ 100 000, 0 ≤ M ≤ 200 000)
- Next `M` lines: `a b w` (1 ≤ w ≤ 10^6)

## Output
The minimum cost, or `IMPOSSIBLE`.

## Hints

- Kruskal: sort cables by cost and add each one that connects two different components.
- A DSU (C20) answers "different components?" in near O(1).

## Editorial

Kruskal's greedy is correct by the **cut property**: the cheapest edge crossing any cut belongs to some MST. Sort edges (O(M log M)), then a DSU pass. If fewer than N−1 edges were taken, the graph is disconnected. Total cost can reach 10^11, so use `long`. Sorting an index array by weight is cleanest in Java; packing `w * 2^18 + index` into a `long[]` and sorting primitives is the fast trick.
