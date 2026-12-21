---
id: P36
title: Generic max() with a Bounded Type
difficulty: Medium
co: 3
module: B · Book: Collections & Generics
tags: Generic methods, Bounded types, Comparable
book: Ch 7 · Enter Generics (p.205), sort() (p.218)
samples: 1
---
# Generic max() with a Bounded Type

Write **one** generic method and use it for three types:

```java
static <T extends Comparable<T>> T max(List<T> items)
```

It returns the largest element (and throws `IllegalArgumentException` for an empty list).
Also write `static <T> void swapEnds(List<T> items)` that swaps the first and last elements.

## Input Format
- Line 1: integers (space separated)
- Line 2: words (space separated)
- Line 3: decimals (space separated)

## Output Format
```
Max integer: ...
Max word: ...
Max decimal: ...
Integers after swapEnds: ...
```
Print values with their natural `toString()`; separate list items with spaces.

## Hints

- The bound lets you call `compareTo` on `T` inside the method.
- `Integer`, `String` and `Double` all implement `Comparable` of themselves.
- `Collections.swap(list, i, j)` exists, but try writing the swap yourself once.

## Editorial

Without `extends Comparable<T>` the compiler has no idea `T` has `compareTo`. The bound narrows *which* types are allowed so the method body can rely on that capability. `swapEnds` needs no bound at all: it never looks at the elements, it only moves them.
