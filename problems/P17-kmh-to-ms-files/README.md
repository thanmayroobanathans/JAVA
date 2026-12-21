---
id: P17
title: Convert km/h to m/s with Files
difficulty: Easy
co: 2
module: M10 · File I/O
tags: Files, Formatting
book: Ch 11 · The java.io.File Class (p.353), NIO File Operations (p.364)
samples: 2
---
# Convert km/h to m/s with Files

Nick converts speeds from **km/h to m/s**.

1. Write the input speed to **`data.txt`**.
2. Read the speed from `data.txt` and convert it: m/s = km/h × 1000 / 3600.
3. Write the converted speed to **`converted.txt`** and display it.

## Input Format
A single number, the speed in km/h.

## Output Format
```
Converted speed: <value> m/s
```
Value to **2 decimal places**.

## Hints

- `Files.write(Paths.get("data.txt"), text.getBytes())` and `new String(Files.readAllBytes(...))` are the short NIO way.
- Or reuse the `FileWriter`/`BufferedReader` pattern from P15.

## Editorial

Try the **NIO** API this time (`java.nio.file.Files`, Ch 11 p.364): `Files.write` and `Files.readAllBytes` open and close the file for you. `km/h × 5/18` is the same formula.
