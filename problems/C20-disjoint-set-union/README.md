---
id: C20
title: Union–Find Queries (DSU)
difficulty: Medium
co: 0
module: Road to tourist · Expert
tags: DSU, Union-Find, Path compression
book: Road to tourist lesson: 24-cp-expert
samples: 2
tier: 3
rating: 1600
limit: 1500
---
# Union–Find Queries (DSU)

Start with `N` separate elements. Process `Q` operations:
- `+ a b`: merge the groups containing `a` and `b`
- `? a b`: print `YES` if `a` and `b` are in the same group, else `NO`

After all operations, print the number of groups on the last line.

## Input
- Line 1: `N Q` (1 ≤ N, Q ≤ 200 000)
- Next `Q` lines: operations

## Output
One line per `?`, then the final group count.

## Hints

- `parent[x]` points towards the group's root. `find(x)` follows it.
- Path compression (point nodes straight at the root while finding) and union by size together make each operation almost O(1).
- Write `find` iteratively so long chains can't overflow the stack.

## Editorial

The **Disjoint Set Union** is ~10 lines and appears everywhere: Kruskal (C28), offline connectivity, cycle detection, grouping. With union by size + path compression the amortised cost is O(α(N)), effectively constant. Keep a `groups` counter that drops by one on every successful merge.
