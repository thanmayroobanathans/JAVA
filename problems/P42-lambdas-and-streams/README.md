---
id: P42
title: Lambdas and Streams: filter, map, reduce
difficulty: Medium
co: 3
module: B · Book: Expanding Java
tags: Lambda, Stream API, Functional interfaces
book: Ch 13 · Lambda Expressions (p.430), Retrofitting Your Code (p.431)
samples: 1
---
# Lambdas and Streams: filter, map, reduce

Use **lambda expressions** and the **Stream API** (no explicit loops for the computations) to report on a list of integers:

```
Even squares: <squares of the even numbers, in input order, space separated, or none>
Sum of odds: <sum of odd numbers>
Max: <largest number>
Sorted descending: <all numbers, largest first>
Count > average: <how many numbers are strictly greater than the average>
```

## Input Format
- Line 1: `N` (≥ 1)
- Line 2: `N` integers

## Hints

- `list.stream().filter(x -> x % 2 == 0).map(x -> x * x)`
- `Collectors.joining(" ")` builds the space-separated string (map to `String` first).
- `mapToInt(Integer::intValue).average().getAsDouble()`

## Editorial

A stream pipeline says *what* you want (filter, transform, combine) and leaves the *how* to the library. That's the functional style Chapter 13 introduces. Note the odd test `x % 2 != 0`: `x % 2 == 1` fails for negative odds, because `-3 % 2 == -1` in Java.
