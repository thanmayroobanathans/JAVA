---
id: P35
title: Sort Students: Comparable vs Comparator
difficulty: Medium
co: 3
module: B · Book: Collections & Generics
tags: Comparable, Comparator, Collections.sort
book: Ch 7 · A Closer Look: The sort() Method (p.218)
samples: 1
---
# Sort Students: Comparable vs Comparator

Create `Student implements Comparable<Student>` with `name`, `cgpa`, `age`. Its **natural order** is by name.

Print the list three times:
1. `By name:` using natural order (`Collections.sort(list)`),
2. `By CGPA:` highest first, ties by name, using a `Comparator`,
3. `By age:` youngest first, ties by name, using a `Comparator`.

## Input Format
- Line 1: `N`
- Next `N` lines: `name cgpa age` (name is one word)

## Output Format
Each heading on its own line, followed by `name cgpa age` lines with cgpa to **2 decimals**.

## Hints

- `public int compareTo(Student o) { return name.compareTo(o.name); }`
- Use `Double.compare(b.cgpa, a.cgpa)` for descending, never subtract doubles and cast.
- `list.sort(cmp)` and `Collections.sort(list, cmp)` do the same thing.

## Editorial

`Comparable` defines *the* natural order, inside the class. A `Comparator` defines *an* order, outside the class, and you can have as many as you like. The book's analysis of `sort`'s signature, `<T extends Comparable<? super T>>`, explains why `Collections.sort(list)` only compiles when the element type is comparable.
