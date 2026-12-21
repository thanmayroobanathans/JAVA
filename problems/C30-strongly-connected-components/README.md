---
id: C30
title: One-Way Streets (Strongly Connected Components)
difficulty: Hard
co: 0
module: Road to tourist · Master
tags: SCC, Kosaraju, Graphs
book: Road to tourist lesson: 26-cp-master
samples: 2
tier: 5
rating: 2100
limit: 2500
---
# One-Way Streets (Strongly Connected Components)

A city has `N` junctions and `M` one-way streets. Two junctions are in the same **district** if each can be reached from the other. Print the number of districts and the size of the largest.

## Input
- Line 1: `N M` (1 ≤ N ≤ 100 000, 0 ≤ M ≤ 200 000)
- Next `M` lines: `a b`, a street from `a` to `b` (self-loops and repeats possible)

## Output
`districts largest`

## Hints

- Kosaraju: (1) DFS on the graph recording nodes in order of finish time; (2) DFS on the **reversed** graph in decreasing finish time. Each DFS tree in step 2 is one SCC.
- Both DFS passes must be iterative: a 100 000-node chain would overflow a recursive DFS in Java.

## Editorial

SCCs condense any directed graph into a DAG, which is the first step of 2-SAT, reachability counting, and many "can every X reach every Y" problems. Kosaraju is two DFS passes; Tarjan does it in one but is trickier to write iteratively. The iterative DFS keeps, per stack frame, the node and the next edge to try (`it[u]`), and records `u` when it's exhausted.
