---
id: C10
title: Counting Primes (Sieve)
difficulty: Easy
co: 0
module: Road to tourist · Pupil
tags: Number theory, Sieve of Eratosthenes
book: Road to tourist lesson: 22-cp-pupil
samples: 2
tier: 1
rating: 1300
limit: 1500
---
# Counting Primes (Sieve)

Answer `Q` queries: how many primes are ≤ `x`?

## Input
- Line 1: `Q` (1 ≤ Q ≤ 100 000)
- Next `Q` lines: `x` (1 ≤ x ≤ 2 000 000)

## Output
One count per line.

## Hints

- Trial division per query is too slow. Precompute all primes up to the maximum once.
- Sieve: for each prime p, mark p², p²+p, … as composite. Then build a prefix count.

## Editorial

The **Sieve of Eratosthenes** finds all primes up to `M` in O(M log log M). Start crossing out at `p*p` (smaller multiples were already crossed by smaller primes) and only loop `p` while `p*p ≤ M`. A prefix array `cnt[x]` = primes ≤ x then answers each query in O(1). Use a `boolean[]` or `BitSet` for memory.
