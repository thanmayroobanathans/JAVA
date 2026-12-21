---
id: P11
title: Unique Characters with StringBuilder
difficulty: Easy
co: 1
module: M5 · Interfaces & java.lang
tags: String, StringBuilder, java.lang
book: Ch 8 · Strings (p.223), StringBuilder (p.407)
samples: 2
---
# Unique Characters with StringBuilder

Ashok wants a new string that keeps only the **first occurrence** of every character in the input, in the original order. Use `java.lang.StringBuilder`.

Matching is case-sensitive (`A` and `a` are different), and spaces count as characters.

## Input Format
One line of text (it may contain spaces).

## Output Format
```
Unique characters: <result>
```

## Hints

- Read the whole line with `sc.nextLine()`.
- `sb.indexOf(String.valueOf(ch)) == -1` checks if a char was already added.
- A `boolean[] seen = new boolean[65536]` is a faster way to check.

## Editorial

Strings in Java are **immutable**: every `+` creates a new object. `StringBuilder` is the mutable buffer meant for building text piece by piece. Walk the input once, append each character not seen before, and you're done.
