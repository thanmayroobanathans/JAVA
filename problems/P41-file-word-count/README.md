---
id: P41
title: Line, Word and Character Count of a File
difficulty: Easy
co: 2
module: B · Book: Networking & I/O
tags: Files, BufferedReader, try-with-resources
book: Ch 11 · Character Streams (p.348), Ch 6 · try with Resources (p.184)
samples: 1
---
# Line, Word and Character Count of a File

Copy everything from standard input into a file **`notes.txt`**. Then reopen `notes.txt` and report:

```
Lines: <number of lines>
Words: <number of whitespace-separated words>
Characters: <characters, not counting line breaks>
Longest line: <line number> (<its length>)
```

Lines are numbered from 1; if several lines tie for longest, report the first. If the file is empty, the longest line is `0 (0)`.

## Hints

- `while (sc.hasNextLine())` to copy all of standard input.
- `line.trim().isEmpty() ? 0 : line.trim().split("\\s+").length` counts words safely.

## Editorial

Write with a `PrintWriter`, read with a `BufferedReader`, and wrap both in try-with-resources so they're closed even if something throws. The empty-line case is the gotcha: `"".split("\\s+")` returns an array of length 1.
