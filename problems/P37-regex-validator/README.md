---
id: P37
title: Validate Inputs with Regular Expressions
difficulty: Medium
co: 1
module: B · Book: Text & Core Utilities
tags: Regex, Pattern, Matcher
book: Ch 8 · Regex Notation (p.232), The java.util.regex API (p.238)
samples: 1
---
# Validate Inputs with Regular Expressions

Classify each line as one of these, checking in this order, and print `<line> -> <type>`:

| type | rule |
|---|---|
| `VIT reg no` | 2 digits, 3 uppercase letters, 4 digits, e.g. `26BME0090` |
| `phone` | exactly 10 digits, first digit 6–9 |
| `email` | `name@domain.tld`: name of letters/digits/`._-`, domain of letters/digits/`-`, then one or more `.part`s of 2+ letters |
| `invalid` | anything else |

## Input Format
- Line 1: `N`
- Next `N` lines: one string each (no spaces)

## Hints

- `\d{2}[A-Z]{3}\d{4}` (remember Java strings need `\\` for one backslash).
- Use `String.matches(regex)`: it must match the **whole** string.
- Compile with `Pattern.compile` once and reuse the pattern for speed.

## Editorial

Each rule is a full-string match. `Pattern.compile` once and `pattern.matcher(s).matches()` per line avoids recompiling. In Java source a regex `\d` is written `"\\d"` because the string literal eats one backslash (book p.232).
