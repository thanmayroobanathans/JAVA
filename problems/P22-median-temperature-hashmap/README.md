---
id: P22
title: Median Temperature per City (HashMap)
difficulty: Medium
co: 3
module: M15 · Collections: HashMap
tags: HashMap, Sorting, Median
book: Ch 7 · The Map Interface (p.201), sort() (p.218)
samples: 2
---
# Median Temperature per City (HashMap)

A weather agency stores readings in a `HashMap<String, List<Double>>`: city → list of temperatures. Report the **median** temperature for every city, and the overall median of all readings combined.

**Median:** sort the numbers. If the count is odd, take the middle one; if even, average the two middle ones.

Since a `HashMap` has no fixed order, print the cities in **alphabetical order**.

## Input Format
- Line 1: integer `N`, number of input lines
- Next `N` lines: `city t1 t2 … tk` (city is one word, k ≥ 1). A city may appear on more than one line; merge its readings.

## Output Format
```
<city>: <median>
...
Overall median: <median>
```
All medians to **2 decimal places**.

## Hints

- `map.computeIfAbsent(city, k -> new ArrayList<>()).add(t)` creates the list on first use.
- `new TreeSet<>(map.keySet())` or `new ArrayList<>(map.keySet())` + `Collections.sort` gives you sorted keys.
- Write one `static double median(List<Double> xs)` helper and use it twice.

## Editorial

A `HashMap` gives O(1) lookups but no ordering guarantee, which is why the book contrasts it with `SortedMap`/`TreeMap` (p.201). Sorting the key set makes the output deterministic. The median helper sorts a **copy** so it never reorders the caller's data.
