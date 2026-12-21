---
id: P31
title: Inventory: Checked Exceptions and throws
difficulty: Medium
co: 2
module: B · Book: Error Handling
tags: Checked exceptions, Custom exceptions, Map
book: Ch 6 · Checked and Unchecked Exceptions (p.177), Throwing Exceptions (p.178)
samples: 1
---
# Inventory: Checked Exceptions and throws

A shop keeps stock in a map. Create a checked exception `OutOfStockException` and a method

```java
void remove(String item, int qty) throws OutOfStockException
```

that throws when the item is unknown or there isn't enough of it. Process commands, catching the exception for each command so the program keeps going.

## Input Format
- Line 1: `N`, followed by `N` lines `item quantity` (initial stock)
- Next: `Q`, followed by `Q` commands: `add item qty` or `remove item qty`

## Output Format
- For `add`: `Added <qty> <item>, now <stock>`
- For a successful `remove`: `Removed <qty> <item>, now <stock>`
- For a failed remove: `Error: Not enough <item> (have <stock>, need <qty>)`. An unknown item has stock 0.

Finally print the inventory sorted by item name: `<item>=<stock>` per line.

## Hints

- `class OutOfStockException extends Exception`. Pass a helpful message to `super(...)`.
- `TreeMap` keeps keys sorted for the final listing.
- `map.getOrDefault(item, 0)`

## Editorial

Because `OutOfStockException` is checked, the compiler won't let you call `remove` without handling or declaring it. The book argues that's exactly right for *recoverable* application problems (p.177). The try/catch inside the loop is what lets processing continue after a failure.
