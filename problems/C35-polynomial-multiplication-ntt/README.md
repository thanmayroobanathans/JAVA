---
id: C35
title: Multiply Polynomials Fast (NTT)
difficulty: Hard
co: 0
module: Road to tourist · Legendary Grandmaster
tags: FFT, NTT, Divide and conquer, Math
book: Road to tourist lesson: 28-cp-legendary
samples: 2
tier: 7
rating: 2700
limit: 3000
---
# Multiply Polynomials Fast (NTT)

Multiply two polynomials `A(x) = a_0 + a_1 x + … + a_{n−1} x^{n−1}` and `B(x) = b_0 + … + b_{m−1} x^{m−1}`, with all arithmetic **mod 998 244 353**. Print the `n + m − 1` coefficients of the product.

## Input
- Line 1: `n m` (1 ≤ n, m ≤ 100 000)
- Line 2: `a_0 … a_{n−1}`
- Line 3: `b_0 … b_{m−1}` (0 ≤ coefficients < 998 244 353)

## Output
`c_0 … c_{n+m−2}` on one line.

## Hints

- Schoolbook multiplication is O(nm) = 10^10.
- Evaluate both polynomials at the 2^k-th roots of unity, multiply pointwise, interpolate back. The FFT does each step in O(N log N).
- 998 244 353 = 119·2^23 + 1 has a primitive root 3, so exact roots of unity exist mod p: the **Number Theoretic Transform** avoids floating-point error entirely.

## Editorial

The **FFT/NTT** is the gateway to the top tiers: convolutions appear in counting problems, string matching with wildcards, and generating-function DP. The iterative NTT: bit-reversal permutation, then `log N` butterfly rounds with root `g^((p−1)/len)`; the inverse uses the inverse root and divides by N. Size: the smallest power of two ≥ n + m − 1. Fun Python fact used in the Python solution: packing coefficients into one huge integer (*Kronecker substitution*) lets Python's built-in big-integer multiply do the convolution.
