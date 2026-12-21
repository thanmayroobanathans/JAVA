---
id: C12
title: Binomial Coefficients mod 1e9+7
difficulty: Medium
co: 0
module: Road to tourist · Specialist
tags: Combinatorics, Modular inverse, Fast power
book: Road to tourist lesson: 23-cp-specialist
samples: 2
tier: 2
rating: 1500
limit: 1500
---
# Binomial Coefficients mod 1e9+7

Answer `Q` queries `n k`: compute **C(n, k) mod 1 000 000 007** (0 if k > n).

## Input
- Line 1: `Q` (1 ≤ Q ≤ 100 000)
- Next `Q` lines: `n k` (0 ≤ k, n ≤ 1 000 000)

## Output
One answer per line.

## Hints

- C(n,k) = n! / (k! (n−k)!). Precompute factorials mod p up to 10^6.
- Division mod a prime = multiplying by the inverse. By Fermat, `a^(p−2) mod p` is the inverse of `a`.
- Precompute inverse factorials too: `inv[n] = fact[n]^(p−2)`, then `inv[i−1] = inv[i]·i`.

## Editorial

Modular arithmetic toolkit, used in a huge share of problems:
- `MOD = 1_000_000_007` is prime, so every non-zero number has an inverse.
- **Fast power** computes `a^e mod p` in O(log e) by squaring.
- Precompute `fact[]` and `invFact[]` in O(N + log p); then each C(n,k) is two multiplications.
In Java always multiply as `long` and reduce: `a * b % MOD` with `a, b < MOD` fits in 63 bits.
