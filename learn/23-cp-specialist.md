---
title: Road to tourist 3: Specialist (1400–1599)
co: 0
chapter: Road to tourist · 🟦 Specialist
pages: -
practice: C11, C12, C13, C14, C15, C16
---
## What this tier is about

The first real **algorithms**: graphs, dynamic programming, modular arithmetic, and "binary search on the answer".

## Must-know

**Binary search on the answer.** If "is answer ≥ X achievable?" is monotone in X and checkable in O(N), search X. Recognise the phrases *maximise the minimum* / *minimise the maximum*.

**Modular arithmetic** (mod 10⁹+7 or 998 244 353):
```java
long modpow(long b, long e, long m) {
    long r = 1; b %= m;
    while (e > 0) { if ((e & 1) == 1) r = r * b % m; b = b * b % m; e >>= 1; }
    return r;
}
// inverse of a (m prime): modpow(a, m - 2, m)
```
Precompute factorials and inverse factorials for binomials.

**Graphs:**
- Store as adjacency lists. Edge list arrays (`head/next/to`) are fastest in Java.
- **BFS** = shortest paths in unweighted graphs (and grids).
- **DFS** = components, cycles, reachability. Make it **iterative** in Java for N ≥ 10⁴ (deep recursion → `StackOverflowError`).

**Backtracking** for N ≤ ~12: choose → recurse → undo. Prune early.

**Dynamic programming, the recipe:**
1. **State**: what do I need to know about a prefix of the decisions?
2. **Transition**: how does one more decision change the state?
3. **Base case and order** of evaluation.
4. **Answer** location.
Start with: coin change (count / min coins), LCS, grid paths, 1-D "best up to i".

## Practice

- C11–C16 below.
- Codeforces **1400–1600** with tags *dp, graphs, math, binary search*: codeforces.com/problemset?tags=1400-1600
- CSES "Dynamic Programming" (first 8) and "Graph Algorithms" (first 8).
- USACO Guide **Silver**.
