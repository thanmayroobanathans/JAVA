---
id: C14
title: Islands of Friends (Connected Components)
difficulty: Medium
co: 0
module: Road to tourist · Specialist
tags: DFS, Graphs, Components
book: Road to tourist lesson: 23-cp-specialist
samples: 2
tier: 2
rating: 1400
limit: 2000
---
# Islands of Friends (Connected Components)

`N` students and `M` friendships (undirected). A **friend group** is a connected component. Print the number of groups and the size of the largest one.

## Input
- Line 1: `N M` (1 ≤ N ≤ 200 000, 0 ≤ M ≤ 200 000)
- Next `M` lines: `a b` (1 ≤ a, b ≤ N, a ≠ b)

## Output
`groups largest`

## Hints

- Store the graph as adjacency lists. In Java, arrays (`head`, `next`, `to`) beat `ArrayList<Integer>[]` on speed.
- Recursive DFS can overflow the stack on a 200 000-node path. Use an explicit stack (or BFS).

## Editorial

Visit every unvisited node with an **iterative** DFS/BFS and count the nodes reached. Java's default thread stack overflows around 10^4–10^5 recursive calls, a classic CP crash on line graphs. The "array of edges" adjacency representation (`head[u]`, `nxt[e]`, `to[e]`) is the fastest Java graph format and worth memorising. DSU (C20) solves this too.
