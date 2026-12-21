---
id: P01
title: Interest on Two Financing Options
difficulty: Easy
co: 1
module: M1 · Fundamentals
tags: Input/Output, Arithmetic, double
book: Ch 4 · Primitive Types (p.91), Expressions (p.108)
samples: 2
---
# Interest on Two Financing Options

Bobby is a financial analyst at a construction company. He has to compare **two financing options** for a new project. Each option has a principal amount and an annual interest rate.

Write a program that reads both options and prints the interest for each one.

Interest = principal × rate / 100

## Input Format
- Line 1: two numbers `principal1 rate1`
- Line 2: two numbers `principal2 rate2`

## Output Format
```
Interest for Option 1: <interest1>
Interest for Option 2: <interest2>
```
Print both interests with **2 decimal places**.

## Constraints
- 1 ≤ principal ≤ 10^9
- 0 ≤ rate ≤ 100 (rates may have decimals)

## Hints

- Read the four values with `Scanner.nextDouble()`.
- `String.format("%.2f", x)` or `System.out.printf("%.2f%n", x)` prints two decimal places.

## Editorial

Read the four `double`s, apply the formula twice and format with `%.2f`. Use `double`, not `int`: rates like 7.5 would be truncated by integer arithmetic, and `int` would also overflow for large principals.
