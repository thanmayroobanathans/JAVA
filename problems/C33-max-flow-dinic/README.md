---
id: C33
title: Maximum Water Flow (Dinic)
difficulty: Hard
co: 0
module: Road to tourist · Grandmaster
tags: Max flow, Dinic, Graphs
book: Road to tourist lesson: 27-cp-grandmaster
samples: 2
tier: 6
rating: 2400
limit: 2500
---
# Maximum Water Flow (Dinic)

A pipe network has `N` junctions and `M` one-way pipes; pipe `a → b` carries at most `c` litres per second. Find the maximum flow from junction `1` to junction `N`.

## Input
- Line 1: `N M` (2 ≤ N ≤ 500, 0 ≤ M ≤ 5 000)
- Next `M` lines: `a b c` (1 ≤ c ≤ 10^9; self-loops and parallel pipes possible)

## Output
The maximum flow.

## Hints

- Residual graph: every pipe gets a reverse edge with capacity 0. Pushing flow along a→b adds capacity to b→a, letting later paths "undo" bad choices.
- Dinic: BFS builds a level graph from the source; then DFS pushes blocking flow only along edges that go one level deeper. Repeat until the sink is unreachable.
- Keep a per-node pointer to the next edge to try (`it[v]`), or Dinic degrades badly.

## Editorial

Max flow is a modelling tool: matching, edge-disjoint paths, project selection and min cut (max flow = min cut) all reduce to it. **Dinic** runs in O(V²E) in theory and far faster in practice; on unit-capacity graphs it's O(E√V). Store edges in arrays with the reverse edge at index `e ^ 1`. The DFS is recursive with depth ≤ V, which is fine here; for huge graphs make it iterative.
