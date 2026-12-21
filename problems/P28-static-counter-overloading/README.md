---
id: P28
title: Static Members and Overloaded Constructors
difficulty: Easy
co: 1
module: B · Book: Objects in Java
tags: static, Constructor overloading, this()
book: Ch 5 · Static Members (p.131), Working with Overloaded Constructors (p.146)
samples: 1
---
# Static Members and Overloaded Constructors

Write a `Customer` class with:
- a **static** counter of how many customers were created, used to give each one an id starting at 1,
- three overloaded constructors: `Customer(name)`, `Customer(name, city)`, `Customer(name, city, balance)`. Missing city defaults to `Unknown` and missing balance to `0`. Chain them with `this(...)`.

## Input Format
- Line 1: `N`
- Next `N` lines: 1, 2 or 3 comma-separated fields: `name[,city[,balance]]`

## Output Format
One line per customer, then the count:
```
#<id> <name> from <city> balance <balance>
Total customers: <count>
```
Balance to **2 decimal places**.

## Hints

- `private static int count = 0;` belongs to the class, not to any object.
- `this(name, "Unknown");` must be the very first statement in a constructor.

## Editorial

A `static` field has one copy shared by every instance, which is perfect for counters and id generators. Constructor chaining with `this(...)` keeps the defaults in one place: only the 3-argument constructor actually assigns fields.
