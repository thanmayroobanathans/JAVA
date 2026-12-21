---
id: P23
title: Integer Overflow Detective
difficulty: Easy
co: 1
module: B · Book: The Java Language
tags: Primitive types, int vs long, Casting
book: Ch 4 · Primitive Types (p.91), Integer literals and overflow
samples: 2
---
# Integer Overflow Detective

Java `int` is 32-bit. When a result doesn't fit, it silently **wraps around**. Read two integers and show what happens.

## Input Format
Two integers `a b` (each fits in an `int`).

## Output Format
```
int product: <a*b computed as int>
long product: <a*b computed as long>
Overflow: <yes|no>
```

## Hints

- `(long) a * b` casts *before* multiplying. `(long) (a * b)` is too late: the overflow already happened.
- `Math.multiplyExact(a, b)` throws `ArithmeticException` on overflow, another way to detect it.

## Editorial

Integer arithmetic in Java never throws on overflow; it wraps modulo 2^32 (book p.91). Compute the true product in `long` and compare with the `int` result. `Math.multiplyExact` exists for code where silent wrap-around would be a bug.
