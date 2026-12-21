---
id: C17
title: Longest Increasing Subsequence
difficulty: Medium
co: 0
module: Road to tourist · Expert
tags: DP, Binary search, LIS
book: Road to tourist lesson: 24-cp-expert
samples: 2
tier: 3
rating: 1600
limit: 1500
---
# Longest Increasing Subsequence

Find the length of the longest **strictly increasing** subsequence (not necessarily contiguous).

## Input
- Line 1: `N` (1 ≤ N ≤ 200 000)
- Line 2: `N` integers (|a_i| ≤ 10^9)

## Output
The length.

## Hints

- The O(N²) DP (`dp[i] = 1 + max dp[j] for j < i, a[j] < a[i]`) is too slow for 200 000.
- Keep `tails[k]` = smallest possible last value of an increasing subsequence of length k+1. It is always sorted.
- For each `x`, binary-search the first tail ≥ x and replace it (or append).

## Editorial

The **patience sorting** trick: `tails` stays sorted, and each new element either extends the longest subsequence or improves (lowers) the tail of some length. "First tail **≥** x" gives strictly increasing; "first tail **>** x" would give non-decreasing. O(N log N). Note `tails` is not itself a valid subsequence. Reconstructing one needs parent pointers.
