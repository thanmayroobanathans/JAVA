---
title: Road to tourist 5: Candidate Master (1900–2099)
co: 0
chapter: Road to tourist · 🟪 Candidate Master
pages: -
practice: C24, C25, C26, C27, C28
---
## What this tier is about

Data structures on demand, DP with clever states, trees, and string algorithms. Problems now need an **observation** *and* a technique.

## Must-know

**Segment tree** (point update, range query, any associative operation). The bottom-up version is 15 lines (C24). Learn to put *custom nodes* in it (e.g. max subarray sum: store sum, best prefix, best suffix, best).

**Trees:**
- Rooting, depths, subtree sizes with an iterative DFS/BFS order.
- **LCA by binary lifting** (C25); distance = depth[u] + depth[v] − 2·depth[lca].
- **Tree DP**: answer for a node from its children (e.g. max independent set, diameter).
- Euler tour: subtree = contiguous range → segment tree on trees.

**Strings:** prefix function / KMP (C26), Z-function, polynomial hashing (use two moduli or a 61-bit modulus to avoid anti-hash tests).

**Bitmask DP** for N ≤ 20 (C27): `dp[mask][last]`, subset enumeration `for (s = mask; s > 0; s = (s - 1) & mask)` in O(3ᴺ) total.

**MST** (Kruskal + DSU, C28), and the "cut property" style proofs.

**Combinatorics:** stars and bars, inclusion–exclusion, counting via complement.

## How to train

- Mix: one live contest per week + 5–10 problems at 1900–2200.
- For every problem you fail, write down *the key observation* in one sentence. This list becomes your intuition.
- Start reading editorials of Div. 1 B/C problems even when you can't solve them yet.

## Practice

- C24–C28 below.
- Codeforces **1900–2200**: codeforces.com/problemset?tags=1900-2200
- CSES "Tree Algorithms", "String Algorithms", "Range Queries".
- USACO Guide **Platinum** (first modules).
