---
id: C29
title: Range Add, Range Sum (Lazy Propagation)
difficulty: Hard
co: 0
module: Road to tourist · Master
tags: Segment tree, Lazy propagation
book: Road to tourist lesson: 26-cp-master
samples: 2
tier: 5
rating: 2100
limit: 2500
---
# Range Add, Range Sum (Lazy Propagation)

Maintain an array under `Q` operations:
- `1 l r x`: add `x` to every `a_i` with `l ≤ i ≤ r`
- `2 l r`: print `a_l + … + a_r`

## Input
- Line 1: `N Q` (1 ≤ N, Q ≤ 100 000)
- Line 2: initial array (|a_i| ≤ 10^4)
- Next `Q` lines: operations (|x| ≤ 10^4)

## Output
One line per type-2 operation.

## Hints

- Updating every element of a range is O(N). Instead, store a pending "add" on segment-tree nodes that are fully covered.
- Push the pending value down to the children only when you need to go inside a node (`push`).

## Editorial

**Lazy propagation** is the step from Expert to Master in data structures: range updates and range queries both in O(log N). Each node holds its sum plus a lazy tag "add this to every element below". Before descending, `push` applies the tag to the children. The recursive version is the clearest; recursion depth is only log N, so it's safe even in Java. Generalise: any *monoid of updates* that composes and applies to aggregates in O(1) works.
