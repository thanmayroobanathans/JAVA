---
id: P25
title: Letter Grades with switch
difficulty: Easy
co: 1
module: B · Book: The Java Language
tags: switch, Integer division
book: Ch 4 · Statements (p.100)
samples: 2
---
# Letter Grades with switch

Convert marks (0–100) to a letter grade using a **switch** on `marks / 10`:

| marks | grade |
|---|---|
| 90–100 | S |
| 80–89 | A |
| 70–79 | B |
| 60–69 | C |
| 50–59 | D |
| 40–49 | E |
| below 40 | F |

Marks outside 0–100 are invalid.

## Input Format
- Line 1: `N`
- Line 2: `N` integers

## Output Format
One line per mark: `<marks>: <grade>` or `<marks>: Invalid`.

## Hints

- `case 10: case 9: grade = "S"; break;` makes two cases fall through to the same code.
- Don't forget `break`, or execution falls into the next case.

## Editorial

`marks / 10` uses integer division to map 0–100 onto 0–10, which turns a range check into a `switch`. Stacking `case 10:` and `case 9:` is intentional fall-through; missing `break`s are the classic accidental kind (book p.100).
