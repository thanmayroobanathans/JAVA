---
id: P07
title: ArrayConcatenator Class
difficulty: Easy
co: 1
module: M3 · Classes & Objects
tags: Classes, Constructors, Arrays
book: Ch 5 · Constructors (p.145), Ch 4 · Arrays (p.114)
samples: 2
---
# ArrayConcatenator Class

Roshni is writing a class named `ArrayConcatenator`. Its **constructor** takes two arrays and builds their concatenation (first array, then second). Add a method that prints the result.

## Input Format
- Line 1: integer `N`
- Line 2: `N` space-separated integers (first array)
- Line 3: integer `M`
- Line 4: `M` space-separated integers (second array)

## Output Format
The concatenated array on one line, elements separated by a single space.

## Constraints
- 1 ≤ N, M ≤ 10
- 1 ≤ element ≤ 100

## Hints

- Store the result in a field: `private int[] result;`.
- Do the copying inside the constructor. That's the point of the exercise.

## Editorial

The constructor does the work and stores the result in a field, so the object is fully ready once `new` returns. That's a good habit: constructors should leave objects in a valid state (book: *Object Creation*, p.145).
