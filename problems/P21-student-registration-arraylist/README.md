---
id: P21
title: Student Registration with ArrayList
difficulty: Easy
co: 3
module: M14 · Collections: ArrayList
tags: ArrayList, List, Index
book: Ch 7 · Collection Types: List (p.199)
samples: 2
---
# Student Registration with ArrayList

Raman registers students for his class. Store the names in an `ArrayList<String>` and then answer **lookups by index**.

## Input Format
- Line 1: integer `N`, number of students
- Next `N` lines: one name per line (names may contain spaces)
- Next line: integer `Q`, number of lookups
- Next `Q` lines: an index each

## Output Format
For each lookup:
- `Student at index <i>: <name>` when `0 ≤ i < N`
- `Invalid index: <i>` otherwise

## Hints

- After `nextInt()`, call `nextLine()` once to eat the leftover newline before reading names.
- `list.get(i)` throws `IndexOutOfBoundsException` for a bad index. Either check `i < list.size()` first or catch it.

## Editorial

`ArrayList` is a resizable array: `add` appends, `get(i)` is O(1). The classic Scanner bug, mixing `nextInt()` and `nextLine()`, is the real lesson. `nextInt()` leaves the `\n` behind, so the next `nextLine()` returns an empty string. Reading every line with `nextLine()` and parsing with `Integer.parseInt` avoids it completely.
