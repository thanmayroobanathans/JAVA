---
id: P12
title: Validate a Student's Grade (Multi-Catch)
difficulty: Easy
co: 2
module: M6 · Exception Handling
tags: Exceptions, Multi-catch, NumberFormatException
book: Ch 6 · Exception Handling (p.172)
samples: 3
---
# Validate a Student's Grade (Multi-Catch)

Sampad wants to read a student's **name** and **grade**, validate the grade, and display it. The grade must be an integer.

- Parse the grade with `Integer.parseInt`. A non-integer throws `NumberFormatException`.
- Write `static void validateGrade(int grade)` that throws `IllegalArgumentException("Grade must be between 0 and 100")` when the grade is < 0 or > 100.
- Handle **both** failures in a **single catch clause** and print `Invalid input: ` followed by the exception's built-in message (`e.getMessage()`).

## Input Format
- Line 1: student name
- Line 2: grade (as text)

## Output Format
Valid:
```
Student: <name>
Grade: <grade>
```
Invalid:
```
Invalid input: <exception message>
```

> **Trap:** try writing `catch (NumberFormatException | IllegalArgumentException e)`. It does **not compile**. Find out why (see Hints) before you look at the editorial.

## Hints

- `NumberFormatException` *extends* `IllegalArgumentException`.
- Java forbids a multi-catch whose alternatives are subclass/superclass of each other. The compiler says the exception is "already caught by the alternative".
- So one `catch (IllegalArgumentException e)` already handles both. Polymorphism works for exceptions too.

## Editorial

Since `NumberFormatException` is a subclass of `IllegalArgumentException`, the union `NumberFormatException | IllegalArgumentException` is illegal (JLS 14.20: alternatives must not be subtypes of each other). The single clause `catch (IllegalArgumentException e)` catches both, and `e.getMessage()` gives either `For input string: "abc"` or our own message. The book notes that a multi-catch variable's static type is the alternatives' *nearest common ancestor*; here that ancestor *is* one of the alternatives, so the union adds nothing. For a multi-catch that does compile, see **P30 Safe Calculator**.
