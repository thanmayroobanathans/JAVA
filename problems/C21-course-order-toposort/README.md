---
id: C21
title: Course Order (Topological Sort)
difficulty: Medium
co: 0
module: Road to tourist · Expert
tags: Topological sort, Kahn's algorithm, Priority queue
book: Road to tourist lesson: 24-cp-expert
samples: 2
tier: 3
rating: 1700
limit: 1500
---
# Course Order (Topological Sort)

There are `N` courses and `M` prerequisites `a b` meaning *course `a` must be taken before course `b`*. Print an order to take all courses. If several orders exist, print the **lexicographically smallest** one. If it's impossible (a cycle), print `IMPOSSIBLE`.

## Input
- Line 1: `N M` (1 ≤ N ≤ 100 000, 0 ≤ M ≤ 200 000)
- Next `M` lines: `a b`

## Output
The order (space separated), or `IMPOSSIBLE`.

## Hints

- Kahn's algorithm: repeatedly take a course with no remaining prerequisites (in-degree 0).
- Taking the **smallest** available course each time (a min-heap instead of a queue) gives the lexicographically smallest order.
- If fewer than N courses get output, there's a cycle.

## Editorial

Kahn's algorithm in O((N+M) log N) with a min-heap. The greedy "always take the smallest available" is optimal lexicographically because choosing a smaller course first can never block a later choice: it only removes constraints. Cycle detection comes for free: nodes on a cycle never reach in-degree 0.
