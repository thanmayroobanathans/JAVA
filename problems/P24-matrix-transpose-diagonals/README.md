---
id: P24
title: Matrix Transpose and Diagonal Sums
difficulty: Easy
co: 1
module: B · Book: The Java Language
tags: 2D Arrays, Nested loops
book: Ch 4 · Multidimensional Arrays (p.119)
samples: 1
---
# Matrix Transpose and Diagonal Sums

Read an `N × N` matrix. Print its **transpose**, then the sum of the main diagonal and the sum of the anti-diagonal.

## Input Format
- Line 1: `N`
- Next `N` lines: `N` integers each

## Output Format
```
Transpose:
<N lines, numbers separated by spaces>
Main diagonal sum: <s1>
Anti-diagonal sum: <s2>
```

## Constraints
1 ≤ N ≤ 50

## Hints

- The transpose's cell `[i][j]` is the original `[j][i]`.
- The anti-diagonal is `[i][n - 1 - i]`.

## Editorial

Two nested loops print `m[j][i]` for the transpose. Both diagonals need only a single loop. For odd `N` the centre cell is in both diagonals, and that's fine: each sum is independent.
