---
id: P30
title: Safe Calculator: Multi-Catch Done Right
difficulty: Easy
co: 2
module: B · Book: Error Handling
tags: Exceptions, Multi-catch, finally
book: Ch 6 · Exception Handling (p.172), The finally Clause (p.183)
samples: 2
---
# Safe Calculator: Multi-Catch Done Right

Evaluate integer expressions `a op b` with `op` one of `+ - * / %`.

- Division or modulo by zero throws `ArithmeticException` (Java does this for you).
- An unknown operator: throw `UnsupportedOperationException("Unknown operator: <op>")`.

Catch **both** in a single multi-catch and print `Error: <message>`. A `finally` block must print `---` after every expression, success or failure.

## Input Format
- Line 1: `N`
- Next `N` lines: `a op b`

## Output Format
For each line: the result (or the error), then `---`.

## Hints

- `catch (ArithmeticException | UnsupportedOperationException e)` compiles: neither is a subclass of the other.
- Integer division by zero gives `ArithmeticException` with message `/ by zero`.

## Editorial

Compare with P12: these two exceptions are siblings under `RuntimeException`, so the union type is legal. `finally` runs whether or not an exception was thrown (and even if you `return` from the `try`). That makes it the place for clean-up, or here, a separator.
