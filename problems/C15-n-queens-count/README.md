---
id: C15
title: N-Queens (Backtracking)
difficulty: Medium
co: 0
module: Road to tourist · Specialist
tags: Backtracking, Recursion, Bitmasks
book: Road to tourist lesson: 23-cp-specialist
samples: 2
tier: 2
rating: 1500
limit: 2000
---
# N-Queens (Backtracking)

Count the ways to place `N` queens on an `N × N` chessboard so that no two attack each other (same row, column or diagonal).

## Input
`N` (1 ≤ N ≤ 12)

## Output
The number of solutions.

## Hints

- Place one queen per row, recursively. Track used columns and both diagonal directions.
- Diagonals: cells on the same `/` diagonal share `r + c`; on the same `\` diagonal they share `r − c`.
- Bitmasks make the check O(1): keep three ints and shift the diagonal masks each row.

## Editorial

Classic **backtracking**: choose, recurse, un-choose. The bitmask version keeps `cols`, `d1`, `d2` as integers; the free squares in the current row are `~(cols | d1 | d2) & full`, and moving to the next row shifts `d1` left and `d2` right. Extract candidates with `bit = free & -free` (lowest set bit). This prunes so well that N = 12 (14 200 solutions) runs instantly.
