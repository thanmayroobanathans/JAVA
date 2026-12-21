---
id: C09
title: Longest Window Within Budget
difficulty: Easy
co: 0
module: Road to tourist · Pupil
tags: Two pointers, Sliding window
book: Road to tourist lesson: 22-cp-pupil
samples: 2
tier: 1
rating: 1300
limit: 1500
---
# Longest Window Within Budget

Given `N` **non-negative** integers and a budget `S`, find the length of the longest contiguous subarray whose sum is **≤ S**. Print `0` if no single element fits.

## Input
- Line 1: `N S` (1 ≤ N ≤ 200 000, 0 ≤ S ≤ 10^15)
- Line 2: `N` integers (0 ≤ a_i ≤ 10^9)

## Output
The maximum length.

## Hints

- Because numbers are non-negative, growing the window never decreases its sum, and shrinking never increases it.
- Move the right end one step at a time; while the sum is over budget, move the left end.

## Editorial

**Two pointers**: for each right end `r`, the best left end only ever moves right, so both pointers make at most `N` moves in total: O(N). This monotonicity only holds for non-negative numbers. With negatives you'd need prefix sums + a sorted structure or a different idea.
