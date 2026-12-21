---
id: C32
title: Longest Palindromic Substring (Manacher)
difficulty: Hard
co: 0
module: Road to tourist · Master
tags: Strings, Manacher, Palindromes
book: Road to tourist lesson: 26-cp-master
samples: 2
tier: 5
rating: 2200
limit: 1500
---
# Longest Palindromic Substring (Manacher)

Print the longest palindromic substring of `S`. If several have the maximum length, print the **leftmost**.

## Input
`S` (1 ≤ |S| ≤ 500 000, lowercase letters)

## Output
The substring.

## Hints

- Expanding around every centre is O(N²) on strings like `aaaa…a`.
- Manacher reuses the mirror image of a palindrome you already know: inside a palindrome centred at c, the radius at i is at least min(radius at 2c−i, right edge − i).
- Insert separators (`#a#b#a#`) so even and odd palindromes are handled the same way.

## Editorial

**Manacher's algorithm** computes the palindrome radius at every centre in O(N): the right edge of the rightmost palindrome only moves right, like the two-pointer argument in C09. After running on the `#`-separated string, a radius `p[i]` corresponds to an original palindrome of length `p[i] − 1` starting at `(i − p[i] + 1) / 2`. Scan in order and only replace on strictly longer to get the leftmost.
