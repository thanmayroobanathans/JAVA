---
id: C31
title: Numbers with a Given Digit Sum (Digit DP)
difficulty: Hard
co: 0
module: Road to tourist · Master
tags: Digit DP, DP, Counting
book: Road to tourist lesson: 26-cp-master
samples: 2
tier: 5
rating: 2200
limit: 1500
---
# Numbers with a Given Digit Sum (Digit DP)

Answer `T` queries `L R S`: how many integers `x` with `L ≤ x ≤ R` have digit sum exactly `S`?

## Input
- Line 1: `T` (1 ≤ T ≤ 100)
- Next `T` lines: `L R S` (0 ≤ L ≤ R ≤ 10^18, 1 ≤ S ≤ 162)

## Output
One count per line.

## Hints

- count(L..R) = f(R) − f(L − 1), where f(X) counts 0..X.
- Walk the digits of X from the most significant. State: (position, remaining sum, tight = still equal to X's prefix?).
- When not tight, the count depends only on (positions left, remaining sum): memoise that.

## Editorial

**Digit DP** counts numbers ≤ X with a digit property by building them digit by digit. Only the "tight" path follows X exactly, so you can memoise `free[pos][sum]` = ways to fill `pos` free digits with sum `sum` (a small table: 19 × 163). Then f(X) walks X's digits once, adding `free[...]` for every smaller digit choice. The answer can reach ~10^17, which fits in a `long`.
