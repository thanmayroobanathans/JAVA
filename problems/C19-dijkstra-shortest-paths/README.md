---
id: C19
title: Shortest Paths (Dijkstra)
difficulty: Medium
co: 0
module: Road to tourist · Expert
tags: Dijkstra, Graphs, Priority queue
book: Road to tourist lesson: 24-cp-expert
samples: 2
tier: 3
rating: 1700
limit: 2000
---
# Shortest Paths (Dijkstra)

A road network has `N` cities and `M` **one-way** roads with positive lengths. Print the shortest distance from city 1 to every city (`-1` if unreachable).

## Input
- Line 1: `N M` (1 ≤ N ≤ 100 000, 0 ≤ M ≤ 200 000)
- Next `M` lines: `a b w`, a road from `a` to `b` of length `w` (1 ≤ w ≤ 10^9)

## Output
`N` distances on one line, separated by spaces.

## Hints

- Dijkstra: repeatedly take the unfinished city with the smallest distance (a priority queue) and relax its outgoing roads.
- Use lazy deletion: push duplicates, and skip a popped entry if its distance is stale.
- Distances reach ~10^14, so use `long`.

## Editorial

Dijkstra with a binary heap is O((N + M) log M). The **lazy deletion** version (push `(dist, node)` every time you improve a distance and ignore stale pops) is the one to memorise: there's no decrease-key in Java's `PriorityQueue` or C++'s `priority_queue`. Negative edges break Dijkstra; then use Bellman–Ford or SPFA.
