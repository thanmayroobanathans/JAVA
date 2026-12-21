---
id: C03
title: Most Frequent Value
difficulty: Easy
co: 0
module: Road to tourist · Newbie
tags: HashMap, Counting, Sorting
book: Road to tourist lesson: 21-cp-newbie
samples: 2
tier: 0
rating: 900
limit: 1000
---
# Most Frequent Value

Find the value that occurs **most often** in an array. If several values tie, print the **smallest** of them. Also print how many times it occurs.

## Input
- Line 1: `N` (1 ≤ N ≤ 200 000)
- Line 2: `N` integers (−10^9 ≤ a_i ≤ 10^9)

## Output
`value count`

## Hints

- Values are too large for a counting array, so use a `HashMap<Integer,Integer>` or sort first.
- After sorting, equal values sit next to each other: count runs.

## Editorial

Two standard approaches: a hash map of counts (O(N) expected), or sort and scan runs (O(N log N), no hashing worries). The sorted scan naturally visits values in increasing order, so the "smallest on ties" rule is just "only replace the best when strictly greater". On Codeforces, prefer sorting a primitive `int[]` (or shuffle it first): adversarial tests can make Java's `Arrays.sort(int[])` quadratic.
