---
id: C34
title: Distinct Values in a Range (Mo's Algorithm)
difficulty: Hard
co: 0
module: Road to tourist · Grandmaster
tags: Mo's algorithm, Sqrt decomposition, Offline queries
book: Road to tourist lesson: 27-cp-grandmaster
samples: 2
tier: 6
rating: 2400
limit: 3000
---
# Distinct Values in a Range (Mo's Algorithm)

Answer `Q` queries `l r`: how many **distinct** values are among `a_l … a_r`?

## Input
- Line 1: `N Q` (1 ≤ N, Q ≤ 50 000)
- Line 2: `N` integers (1 ≤ a_i ≤ 1 000 000)
- Next `Q` lines: `l r`

## Output
One answer per line, in input order.

## Hints

- Answering online per query is O(N) each. Too slow in the worst case.
- If you can move a window `[L, R]` by one step in O(1) (keep `cnt[value]` and the distinct count), you can answer queries **offline** in a clever order.
- Mo's order: sort queries by block of `l` (size ≈ √N), then by `r` (alternating direction per block). Total pointer movement is O((N + Q)√N).

## Editorial

**Mo's algorithm** is the generic weapon for offline range queries where adding/removing one element is cheap. Sorting by `(l / B, r)` bounds the moves: within a block `r` moves O(N) total, and `l` moves O(B) per query. The odd/even trick (reverse `r` order on odd blocks) roughly halves the runtime. (This exact query also has an O((N+Q) log N) offline Fenwick solution; try both.)
