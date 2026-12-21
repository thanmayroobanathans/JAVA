---
title: Language Basics: Types, Operators and Control Flow
co: 1
chapter: Ch 4 The Java Language
pages: 83–114
practice: P01, P02, P03, P23, P25, P26
---
## Two families of types

| Primitive (value stored directly) | Reference (variable holds a *pointer* to an object) |
|---|---|
| `byte` 8-bit, `short` 16, `int` 32, `long` 64 | `String`, arrays, every class/interface |
| `float` 32-bit, `double` 64-bit | default value `null` |
| `char` 16-bit Unicode, `boolean` | compared with `.equals()` |

Primitive sizes are **fixed on every platform** (p.91), unlike C.

```java
int big = 2_000_000_000;      // underscores allowed in literals
long bigger = 3_000_000_000L; // L suffix: otherwise it's an int literal → compile error
double d = 7 / 2;             // 3.0  ← integer division happens FIRST
double e = 7 / 2.0;           // 3.5
int wrapped = Integer.MAX_VALUE + 1; // -2147483648: silent overflow (practice P23)
```

**Widening** (int → long → double) is automatic; **narrowing** needs a cast and can lose data: `int i = (int) 3.99; // 3`.

`var` (Java 10+) infers a local variable's type (p.97). The in-browser compiler on this site is Java 8, so stick to explicit types here.

## Passing references (p.97)

Java is **always pass-by-value**, but for objects the value passed is the *reference*. A method can mutate the object you pass in, but cannot make your variable point somewhere else.

## Operators worth remembering
- `%` remainder: `-7 % 3 == -1` (sign follows the left operand, which bites when testing odd negatives; see P42).
- `&&` / `||` short-circuit; `&` / `|` don't.
- `++i` vs `i++`: value before or after increment.
- `==` on objects compares **identity**, not content (P38).
- Ternary: `String s = n % 2 == 0 ? "even" : "odd";`

## Statements (p.100)

```java
if (x > 0) { ... } else if (x < 0) { ... } else { ... }

switch (marks / 10) {         // int, char, String, enum
    case 10:
    case 9:  grade = "S"; break;   // stacked cases share code
    default: grade = "F";
}

for (int i = 0; i < n; i++) { ... }
for (String s : list) { ... }       // enhanced for: arrays and Iterables
while (cond) { ... }
do { ... } while (cond);            // runs at least once

outer:
for (...) { for (...) { if (done) break outer; } }  // labelled break
```

## Self-check
- What does `System.out.println(1 + 2 + "3" + 4 + 5);` print, and why?
- Why does `long x = 1000 * 1000 * 1000 * 10;` give the wrong answer?
- When does a `switch` "fall through"?
