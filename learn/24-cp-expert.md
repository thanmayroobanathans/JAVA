---
title: Road to tourist 4: Expert (1600–1899)
co: 0
chapter: Road to tourist · 🔵 Expert
pages: -
practice: C17, C18, C19, C20, C21, C22, C23
---
## What this tier is about

Knowing the **standard algorithm library** cold and writing it bug-free in minutes. At Expert you solve Div. 2 A–D consistently.

## The library to master

| Tool | Complexity | Problem |
|---|---|---|
| LIS (patience sorting) | O(N log N) | C17 |
| 0/1 & unbounded knapsack | O(N·W) | C18 |
| Dijkstra (lazy deletion) | O((N+M) log M) | C19 |
| DSU (path compression + union by size) | ~O(1) | C20 |
| Topological sort (Kahn) | O(N+M) | C21 |
| Fenwick tree | O(log N) | C22 |
| Matrix exponentiation | O(k³ log n) | C23 |

Also: Bellman–Ford / Floyd–Warshall for small graphs, bipartite check (2-colouring), cycle detection in directed graphs, sparse table for static RMQ.

## Thinking skills that unlock this tier

- **Reformulate:** "minimum number of operations" is often a shortest path; "can we split…" is often DP over prefixes; "pairs with property" is often sorting + two pointers or counting with a map.
- **Small cases by hand:** write the answers for n = 1..6 and look for a pattern before coding.
- **Constraints are hints:** N ≤ 2·10⁵ means O(N log N); a weird bound like "sum of N over tests ≤ 2·10⁵" means multi-test input (reset your arrays properly!).

## Java at this level

- Reuse arrays across test cases instead of reallocating `new int[...]` 10⁴ times.
- `PriorityQueue<long[]>` is fine; for heavy use, encode `(dist, node)` in one `long` when it fits.
- Avoid `HashMap<Long, …>` in hot loops if possible; sort + binary search, or coordinate-compress to arrays.

## Practice

- C17–C23 below.
- Codeforces **1600–1900**: codeforces.com/problemset?tags=1600-1900
- The rest of CSES "Graph Algorithms", "Dynamic Programming", and "Range Queries" (first half).
- USACO Guide **Gold**.
- Do **virtual contests** of old Div. 2 rounds to practise speed.
