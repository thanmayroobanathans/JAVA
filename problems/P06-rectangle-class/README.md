---
id: P06
title: Rectangle Class: Area and Perimeter
difficulty: Easy
co: 1
module: M3 · Classes & Objects
tags: Classes, Objects, Encapsulation
book: Ch 5 · Classes (p.124), Accessing Fields and Methods (p.127)
samples: 2
---
# Rectangle Class: Area and Perimeter

Arun wants to model a rectangle with a **class**.

Define a class `Rectangle` with two `int` fields, `length` and `breadth`, a constructor that sets them, and methods `area()` and `perimeter()`. In `main`, create a `Rectangle` from the input and print the results.

## Input Format
Two integers `length breadth`.

## Output Format
```
Area: <area>
Perimeter: <perimeter>
```

## Constraints
- 1 ≤ length, breadth ≤ 10000

## Hints

- Only one class in the file may be `public` (that's `Main`). Declare `class Rectangle` without `public`.
- Inside the constructor, `this.length = length;` tells the field apart from the parameter.

## Editorial

This is about *encapsulation*: the rectangle owns its data (`private` fields) and its behaviour (`area()`, `perimeter()`). `main` only talks to the object through methods. Notice how `this.length` resolves the shadowing between the parameter and the field (book: *Shadowing*, p.135).
