---
id: C26
title: Pattern Occurrences (KMP)
difficulty: Hard
co: 0
module: Road to tourist · Candidate Master
tags: Strings, KMP, Prefix function
book: Road to tourist lesson: 25-cp-candidate-master
samples: 2
tier: 4
rating: 1900
limit: 1500
---
# Pattern Occurrences (KMP)

Count how many times pattern `P` occurs in text `T` (occurrences may overlap), and print the 1-based start of the first occurrence (`-1` if none).

## Input
- Line 1: `T` (1 ≤ |T| ≤ 1 000 000), lowercase letters
- Line 2: `P` (1 ≤ |P| ≤ 1 000 000), lowercase letters

## Output
`count first`

## Hints

- The naive check is O(|T|·|P|): `aaaa…a` vs `aaa…ab` kills it.
- The prefix function π[i] = length of the longest proper border of P[0..i]. Compute it for `P + '#' + T`; every position where π equals |P| is a match.

## Editorial

**KMP / prefix function** runs in O(|P| + |T|): after a mismatch it falls back to the longest border instead of restarting. Concatenating `P#T` turns matching into one prefix-function computation (the `#` stops borders from crossing). Java's `String.indexOf` is naive in the worst case, which is exactly what problem setters test.
