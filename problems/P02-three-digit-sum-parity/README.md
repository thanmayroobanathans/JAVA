---
id: P02
title: Three-Digit Number: Digit Sum & Parity
difficulty: Easy
co: 1
module: M1 · Fundamentals
tags: Operators, % and /, if-else
book: Ch 4 · Expressions (p.108), Statements (p.100)
samples: 2
---
# Three-Digit Number: Digit Sum & Parity

Alex is teaching number properties. He needs a program that takes a **three-digit number**, adds up its digits, and says whether that sum is even or odd.

## Input Format
A single integer `n`.

## Output Format
If `n` is a three-digit number (100 to 999, or -999 to -100), print:
```
Sum of digits: <sum>
The sum is <even|odd>
```
For a negative number, use the digits of its absolute value.

Otherwise print exactly:
```
Invalid input
```

## Hints

- `n % 10` gives the last digit and `n / 10` drops it.
- Use `Math.abs(n)` before splitting the digits.
- `sum % 2 == 0` means even.

## Editorial

Validate first with `Math.abs(n)` between 100 and 999. Then peel off digits: `ones = n % 10`, `tens = (n / 10) % 10`, `hundreds = n / 100`. A loop also works and generalises to any number of digits.
