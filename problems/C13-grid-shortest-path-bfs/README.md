---
id: C13
title: Shortest Path in a Maze (BFS)
difficulty: Medium
co: 0
module: Road to tourist · Specialist
tags: BFS, Graphs, Grid
book: Road to tourist lesson: 23-cp-specialist
samples: 2
tier: 2
rating: 1500
limit: 2000
---
# Shortest Path in a Maze (BFS)

A maze has `H` rows and `W` columns. `.` is free, `#` is a wall, `S` is the start and `E` is the exit. Each step moves up, down, left or right to a free cell (S and E are free).

Print the minimum number of steps from `S` to `E`, or `-1` if `E` can't be reached.

## Input
- Line 1: `H W` (1 ≤ H, W ≤ 1000, H·W ≥ 2)
- Next `H` lines: the maze

## Output
The shortest distance, or `-1`.

## Hints

- In an unweighted graph, **breadth-first search** visits cells in order of distance.
- Use an `int[] queue` of size H·W with cell id `r*W + c`, and a `dist` array initialised to −1.

## Editorial

BFS explores layer by layer, so the first time it reaches a cell is via a shortest path. Every cell enters the queue at most once: O(H·W). In Java, avoid `Queue<int[]>` for big grids: a flat `int[]` queue with head/tail indexes and cell ids `r*W+c` is several times faster. Direction arrays `dr = {-1,1,0,0}`, `dc = {0,0,-1,1}` keep the neighbour loop tidy.
