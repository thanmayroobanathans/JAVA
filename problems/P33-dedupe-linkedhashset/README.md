---
id: P33
title: Remove Duplicates, Keep Order (Set)
difficulty: Easy
co: 3
module: B · Book: Collections & Generics
tags: Set, LinkedHashSet, TreeSet
book: Ch 7 · Collection Types: Set (p.199)
samples: 2
---
# Remove Duplicates, Keep Order (Set)

Read a list of integers and print:
1. the list without duplicates, keeping the **first occurrence order**,
2. the distinct values in **sorted order**,
3. the values that appeared **more than once**, in sorted order (or `none`).

## Input Format
- Line 1: `N`
- Line 2: `N` integers

## Output Format
```
Unique (insertion order): ...
Unique (sorted): ...
Duplicates: ...
```

## Hints

- `LinkedHashSet` remembers insertion order, `TreeSet` sorts, `HashSet` does neither.
- `set.add(x)` returns `false` if `x` was already there. Handy for spotting duplicates.

## Editorial

Three `Set` implementations with three orderings, one per task. The book points out that `add()` simply returns `false` for an existing element (p.199); here that return value detects duplicates in a single pass.
