---
id: P16
title: Basic Sentiment Analysis from a File
difficulty: Easy
co: 2
module: M9 · File I/O
tags: Files, String.split, toLowerCase
book: Ch 11 · Character Streams (p.348), Ch 8 · Tokenizing Text (p.230)
samples: 3
---
# Basic Sentiment Analysis from a File

Mr. Styles wants to classify the sentiment of a sentence.

1. Write the input sentence to **`input.txt`**.
2. Read it back and classify it:
   - positive keywords: `happy`, `good`, `excellent`, `positive`
   - negative keywords: `sad`, `bad`, `terrible`, `negative`
   - Count how many words (case-insensitive) are positive and how many are negative. More positive gives **Positive**, more negative gives **Negative**, otherwise **Neutral**.
3. Write the result to **`output.txt`** and display it.

Words are separated by anything that is not a letter, so `good!` counts as `good`.

## Input Format
One line, the sentence.

## Output Format
```
Sentiment: <Positive|Negative|Neutral>
```

## Hints

- `text.toLowerCase().split("[^a-z]+")` gives you the words.
- Put the keywords in a `Set<String>` and use `contains`.

## Editorial

Splitting on the regex `[^a-z]+` after lower-casing removes punctuation in one step (Ch 8, *Regular Expressions*). Keeping the keywords in a `HashSet` makes each lookup O(1). Comparing counts handles mixed sentences like "good food but terrible service".
