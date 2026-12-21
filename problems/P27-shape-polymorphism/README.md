---
id: P27
title: Shapes: Abstract Classes and Polymorphism
difficulty: Medium
co: 1
module: B · Book: Objects in Java
tags: Abstract class, Polymorphism, ArrayList
book: Ch 5 · Subclassing and Inheritance (p.156), Overriding methods (p.159)
samples: 1
---
# Shapes: Abstract Classes and Polymorphism

Create an abstract class `Shape` with abstract `double area()` and `String name()`. Implement `Circle(r)`, `Rectangle(w, h)` and `Triangle(a, b, c)` (area by **Heron's formula**). Store all shapes in a `List<Shape>`, print each one, then the total area and the name of the largest shape (first one wins ties).

## Input Format
- Line 1: `N`
- Next `N` lines: `circle r`, `rectangle w h`, or `triangle a b c`

## Output Format
```
<Name> area: <area>
...
Total area: <total>
Largest: <Name>
```
Names are `Circle`, `Rectangle`, `Triangle`. All numbers to **2 decimal places**.

## Hints

- Heron: `s = (a+b+c)/2`, area = √(s(s−a)(s−b)(s−c))
- Use `Math.PI` and `Math.sqrt`.
- The loop over `List<Shape>` never needs `instanceof`.

## Editorial

The reading code is the only place that knows the concrete classes. Everything after works on `Shape`, so adding a new shape means one new class and one new `case`. That's the open/closed principle, and it falls out of polymorphism naturally.
