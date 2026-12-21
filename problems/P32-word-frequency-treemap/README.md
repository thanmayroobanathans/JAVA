---
id: P32
title: Word Frequency with TreeMap
difficulty: Medium
co: 3
module: B · Book: Collections & Generics
tags: TreeMap, Map.Entry, Sorting
book: Ch 7 · The Map Interface (p.201), Ch 8 · Regular Expressions (p.232)
samples: 1
---
# Word Frequency with TreeMap

Count how often each word appears in a text. Words are runs of letters (`[a-zA-Z]+`), compared **case-insensitively** (store them lower-case).

Print:
1. every word with its count in **alphabetical order**,
2. then the **top 3** words by count (ties broken alphabetically).

## Input Format
Several lines of text, up to end of input.

## Output Format
```
<word>: <count>
...
Top 3:
1. <word> (<count>)
2. ...
```
If there are fewer than 3 distinct words, list as many as exist. If there are no words, print only `Top 3:`.

## Hints

- `while (sc.hasNextLine())` reads until end of input.
- `TreeMap` iterates in key order for free.
- For the top 3, sort a `List<Map.Entry<String,Integer>>` with a `Comparator`: count descending, then key ascending.

## Editorial

`TreeMap` gives the alphabetical listing with no extra work. For the ranking, copy the entries into a list and sort with a two-level comparator: `(a, b) -> b.getValue() != a.getValue() ? b.getValue() - a.getValue() : a.getKey().compareTo(b.getKey())`. Note: compare boxed `Integer`s with `equals` or by unboxing, never with `!=` (that compares references for values outside -128..127). The solution unboxes to `int` to be safe.
