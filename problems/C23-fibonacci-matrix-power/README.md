---
id: C23
title: Huge Fibonacci (Matrix Exponentiation)
difficulty: Medium
co: 0
module: Road to tourist · Expert
tags: Matrix exponentiation, Math, Fast power
book: Road to tourist lesson: 24-cp-expert
samples: 2
tier: 3
rating: 1800
limit: 1500
---
# Huge Fibonacci (Matrix Exponentiation)

`F(0) = 0, F(1) = 1, F(n) = F(n−1) + F(n−2)`. Answer `T` queries: `F(n) mod 1 000 000 007` for `n` up to **10^18**.

## Input
- Line 1: `T` (1 ≤ T ≤ 1000)
- Next `T` lines: `n` (0 ≤ n ≤ 10^18)

## Output
One answer per line.

## Hints

- [[1,1],[1,0]]^n = [[F(n+1), F(n)], [F(n), F(n−1)]].
- Raise the matrix to the n-th power by repeated squaring: O(log n) 2×2 multiplications.

## Editorial

Any **linear recurrence** of order k can be advanced n steps with a k×k matrix power in O(k³ log n). For Fibonacci k = 2, so each query is ~60 tiny multiplications. Take care to reduce mod after every product (`a*b % MOD` with values < MOD fits in a `long`). The same trick counts paths of length n in a graph (power of the adjacency matrix).
