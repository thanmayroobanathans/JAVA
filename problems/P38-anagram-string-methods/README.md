---
id: P38
title: Anagrams and String Methods
difficulty: Easy
co: 1
module: B · Book: Text & Core Utilities
tags: String, char[], Arrays.sort, equals
book: Ch 8 · Comparing Strings (p.226), Searching (p.227)
samples: 2
---
# Anagrams and String Methods

For each pair of words, ignoring case and spaces, print whether they are **anagrams**. Also show what `==` and `equals` say about two strings built at runtime.

## Input Format
- Line 1: `N`
- Next `N` lines: two strings separated by `|` (each side may contain spaces)

## Output Format
For each pair: `<left> | <right> -> anagram` or `-> not anagram`.

Then one final line, exactly:
```
new String("java") == "java": false, equals: true
```
(compute it in Java, don't just print the text!)

## Hints

- Normalise: `s.replace(" ", "").toLowerCase()`, then `toCharArray()` and `Arrays.sort`.
- `Arrays.equals(a, b)` compares two char arrays element by element.
- `==` compares references; `equals` compares contents.

## Editorial

Sorting the characters gives each anagram class one canonical form. The last line is the most common Java beginner bug: `==` on objects compares *identity*. `new String("java")` is a different object from the literal, so `==` is false even though `equals` is true (book p.226).
