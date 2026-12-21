---
id: P13
title: Custom Exceptions for Time Validation
difficulty: Medium
co: 2
module: M6 · Exception Handling
tags: Custom exceptions, throw, throws
book: Ch 6 · Throwing Exceptions (p.178), Checked and Unchecked (p.177)
samples: 3
---
# Custom Exceptions for Time Validation

Alice validates a time given as hours, minutes and seconds. Create three **custom checked exceptions**:
`InvalidHourException`, `InvalidMinuteException`, `InvalidSecondException`.

Valid ranges: hours 0–23, minutes 0–59, seconds 0–59. Check **hours first, then minutes, then seconds**, and throw the matching exception for the first invalid part.

## Input Format
Three integers `hours minutes seconds` on one line.

## Output Format
- Valid: `Correct Time - <hours>:<minutes>:<seconds>` (numbers exactly as read, no padding)
- Otherwise the exception's message, which must be one of:
  - `Invalid Hour`
  - `Invalid Minute`
  - `Invalid Second`

## Hints

- `class InvalidHourException extends Exception { InvalidHourException(String m) { super(m); } }`
- Because they extend `Exception` (not `RuntimeException`), the validating method must declare `throws`.
- You can catch all three in one multi-catch: none of them is a subclass of another.

## Editorial

Extending `Exception` makes these **checked** exceptions: the compiler forces `validate()` to declare them and forces the caller to handle them. Here a multi-catch is legal (they are siblings, not parent and child), unlike in P12.
