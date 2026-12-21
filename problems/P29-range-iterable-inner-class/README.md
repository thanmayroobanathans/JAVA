---
id: P29
title: A Range You Can for-each (Inner Class Iterator)
difficulty: Medium
co: 3
module: B · Book: Objects in Java
tags: Inner classes, Iterator, Iterable
book: Ch 5 · Inner Classes (p.163), Ch 7 · Iterator (p.217)
samples: 2
---
# A Range You Can for-each (Inner Class Iterator)

Build a class `Range implements Iterable<Integer>` that represents `start, start+step, …` up to but **not including** `end`. Its `iterator()` must return an instance of a **private inner class** `RangeIterator implements Iterator<Integer>`.

Then `for (int x : new Range(start, end, step))` must work.

## Input Format
`start end step` (step ≠ 0; a negative step counts down).

## Output Format
The values on one line separated by spaces, or `(empty)` if there are none.

## Hints

- An inner (non-static) class can read the outer object's fields directly.
- `hasNext()` is `step > 0 ? cur < end : cur > end`.
- The enhanced for loop works on anything that implements `Iterable` (book p.217).

## Editorial

The inner class has an implicit reference to its enclosing `Range`, so it can read `end` and `step` without passing them in. Implementing `Iterable` is all the enhanced `for` loop needs. The book notes it is the same mechanism collections use.
