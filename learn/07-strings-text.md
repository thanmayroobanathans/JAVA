---
title: Strings, StringBuilder, Scanner and Regular Expressions
co: 1
chapter: Ch 8 Text and Core Utilities
pages: 223–256
practice: P11, P16, P37, P38
---
## Strings are immutable (p.223)

Every "change" creates a **new** `String`. That makes them safe to share, but building text with `+` in a loop creates lots of garbage.

```java
String s = "Java";
s.toUpperCase();          // returns "JAVA", s is still "Java"
s = s.toUpperCase();      // now s points at the new string
```

## StringBuilder: the mutable buffer
```java
StringBuilder sb = new StringBuilder();
for (int i = 0; i < n; i++) sb.append(i).append(' ');
sb.reverse(); sb.insert(0, "x"); sb.deleteCharAt(sb.length() - 1);
String result = sb.toString();
```
`StringBuffer` is the older, synchronized version; prefer `StringBuilder` (book p.407).

## Comparing (p.226)

```java
a.equals(b)               // same characters? ← use this
a.equalsIgnoreCase(b)
a.compareTo(b)            // <0, 0, >0 dictionary order (used for sorting)
a == b                    // same OBJECT? almost never what you want
```

## String method summary (p.228)

| method | does |
|---|---|
| `length()`, `charAt(i)` | size, i-th char |
| `substring(b, e)` | chars b..e-1 |
| `indexOf(x)`, `lastIndexOf(x)`, `contains(x)` | searching (p.227) |
| `startsWith`, `endsWith` | prefix/suffix |
| `trim()` | strip surrounding whitespace |
| `replace(a, b)` | replace all literal occurrences |
| `split(regex)` | tokenize (p.230) |
| `toCharArray()`, `String.valueOf(x)` | convert |
| `String.join(", ", list)` | join (Java 8) |

## Parsing numbers (p.229)
`Integer.parseInt("42")`, `Double.parseDouble("4.2")`, `Long.parseLong(...)`. Bad text throws `NumberFormatException`.

## Tokenizing (p.230)
```java
String[] parts = line.trim().split("\\s+");      // any run of whitespace
Scanner s = new Scanner(text).useDelimiter("\\s*,\\s*");  // CSV-ish
```
Edge case: `"".split("\\s+")` returns `[""]`, length **1**, not 0.

## Regular expressions (p.232–243)

| regex | matches |
|---|---|
| `\d` `\w` `\s` | digit, word char, whitespace |
| `[A-Z]` `[^a-z]` | class, negated class |
| `x{3}` `x{2,}` `x?` `x*` `x+` | exactly 3, 2 or more, optional, 0+, 1+ |
| `^` `$` | start/end |
| `(...)` | group |

In Java source each backslash is doubled: regex `\d+` → `"\\d+"`.

```java
Pattern p = Pattern.compile("\\d{2}[A-Z]{3}\\d{4}");   // compile once
boolean ok = p.matcher("26BME0090").matches();        // whole string
Matcher m = Pattern.compile("[a-zA-Z]+").matcher(text);
while (m.find()) System.out.println(m.group());        // each match
```

## Math (p.244)
`Math.abs, max, min, pow, sqrt, round, floor, ceil, PI, random()`. `BigInteger`/`BigDecimal` (p.247) for unlimited precision and exact money arithmetic.

## Self-check
- Why is `"a" + 1 + 2` equal to `"a12"` but `1 + 2 + "a"` equal to `"3a"`?
- What's the difference between `matches()` and `find()`?
