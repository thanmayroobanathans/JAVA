---
id: C04
title: Can It Become a Palindrome?
difficulty: Easy
co: 0
module: Road to tourist · Newbie
tags: Strings, Counting
book: Road to tourist lesson: 21-cp-newbie
samples: 2
tier: 0
rating: 1000
limit: 1000
---
# Can It Become a Palindrome?

For each word, decide whether its letters can be **rearranged** into a palindrome.

## Input
- Line 1: `T` (1 ≤ T ≤ 10 000)
- Next `T` lines: a word of lowercase letters (total length of all words ≤ 300 000)

## Output
For each word, `YES` or `NO`.

## Hints

- In a palindrome every letter appears an even number of times, except possibly one (the middle).
- Count with an `int[26]`.

## Editorial

Count letters with `int[26]` and count how many letters have odd frequency. A rearrangement into a palindrome exists iff at most one count is odd. O(length) per word; the 26-sized array is faster than any map.
