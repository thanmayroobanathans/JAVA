---
id: C05
title: Robot Walk
difficulty: Easy
co: 0
module: Road to tourist · Newbie
tags: Simulation, HashSet, Coordinates
book: Road to tourist lesson: 21-cp-newbie
samples: 2
tier: 0
rating: 1100
limit: 1000
---
# Robot Walk

A robot starts at `(0, 0)` and follows a string of moves: `U` (y+1), `D` (y−1), `L` (x−1), `R` (x+1).

Print its final position and the number of **distinct** cells it visited (including the start).

## Input
One line: the move string (1 ≤ length ≤ 200 000).

## Output
```
x y
cells
```

## Hints

- Store visited cells in a `HashSet`. Encode `(x, y)` as one `long`, e.g. `x * 1_000_003L + y`, to avoid creating objects.
- Coordinates stay within ±200 000.

## Editorial

Simulate and insert each position into a hash set. The trick in Java is the **key**: `new int[]{x,y}` doesn't work in a set (arrays use identity equality) and `x + "," + y` strings are slow. Pack both into a `long` (shift `x` and `y` to be non-negative first). In C++ use `set<pair<int,int>>` or the same packing with `unordered_set`.
