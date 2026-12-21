---
id: P26
title: Reverse a Number and Check Palindrome
difficulty: Easy
co: 1
module: B · Book: The Java Language
tags: while loop, long, Math
book: Ch 4 · Statements (p.100)
samples: 2
---
# Reverse a Number and Check Palindrome

For each number, print its digits reversed and whether it is a **palindrome** (reads the same both ways). Negative numbers are never palindromes; reverse their absolute value and keep the minus sign.

## Input Format
- Line 1: `N`
- Next `N` lines: one integer each (fits in a `long`)

## Output Format
`<n> -> <reversed> <palindrome|not palindrome>`

Leading zeros disappear when reversing (`120` → `21`).

## Hints

- `rev = rev * 10 + n % 10; n /= 10;` in a loop.
- Use `long`: reversing a large `int` can overflow an `int`.

## Editorial

The digit-peeling loop from P02, reversed. Using `long` avoids overflow when reversing numbers like 1,999,999,999. A number is a palindrome exactly when it equals its reverse.
