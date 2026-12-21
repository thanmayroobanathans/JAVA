---
id: C25
title: Distances in a Tree (LCA)
difficulty: Hard
co: 0
module: Road to tourist · Candidate Master
tags: Trees, LCA, Binary lifting
book: Road to tourist lesson: 25-cp-candidate-master
samples: 2
tier: 4
rating: 2000
limit: 2500
---
# Distances in a Tree (LCA)

A tree has `N` nodes (rooted at node 1). Answer `Q` queries: the number of edges on the path between `u` and `v`.

## Input
- Line 1: `N Q` (1 ≤ N, Q ≤ 200 000)
- Next `N − 1` lines: edges `a b`
- Next `Q` lines: `u v`

## Output
One distance per line.

## Hints

- dist(u, v) = depth[u] + depth[v] − 2·depth[lca(u, v)].
- Binary lifting: `up[k][v]` is the 2^k-th ancestor. Lift the deeper node to the same depth, then lift both while their ancestors differ.
- Compute depths and parents with an iterative BFS; the tree can be a 200 000-long path.

## Editorial

**Binary lifting** preprocesses `up[k][v] = up[k−1][up[k−1][v]]` in O(N log N); each LCA query is O(log N). Process nodes in BFS order so each parent is finished before its children, with no recursion needed. The same table answers "k-th ancestor" queries and can carry path maxima/minima for harder problems.
