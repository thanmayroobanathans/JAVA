---
title: Exceptions: try/catch/finally, multi-catch, custom exceptions
co: 2
chapter: Ch 6 Error Handling and Logging
pages: 169–196
practice: P12, P13, P30, P31
---
## The hierarchy (p.170)

```
Throwable
├── Error                      (JVM trouble: OutOfMemoryError, StackOverflowError; don't catch)
└── Exception                  ← CHECKED (compiler forces you to handle/declare)
    ├── IOException, FileNotFoundException, InterruptedException, ...
    └── RuntimeException       ← UNCHECKED
        ├── ArithmeticException            (int / 0)
        ├── NullPointerException
        ├── ArrayIndexOutOfBoundsException
        ├── ClassCastException
        └── IllegalArgumentException
            └── NumberFormatException      (Integer.parseInt("abc"))
```

## try / catch / finally

```java
try {
    int g = Integer.parseInt(text);
    validateGrade(g);
} catch (FileNotFoundException e) {   // most specific first:
    ...                               // the first matching catch wins
} catch (IOException e) {
    ...
} finally {
    // ALWAYS runs: success, exception, even `return` inside try
}
```

If nothing catches an exception it **bubbles up** the call stack (p.175) until something does, or the program dies with a stack trace.

## Multi-catch (Java 7, p.172)

```java
catch (ArithmeticException | UnsupportedOperationException e) { ... }
```

**Rule:** the alternatives may not be subclass and superclass of each other. `catch (NumberFormatException | IllegalArgumentException e)` is a **compile error**, because the second already covers the first. Just `catch (IllegalArgumentException e)`. This exact trap is problem **P12**.

## Checked vs unchecked (p.177)

- **Checked** (`Exception` but not `RuntimeException`): recoverable application problems (missing file, network down). The method must either `catch` it or declare `throws`.
- **Unchecked** (`RuntimeException`, `Error`): programming bugs. No declaration needed.

```java
void readFile(String s) throws IOException, InterruptedException { ... }
```

## Throwing and custom exceptions (p.178)

```java
class InvalidHourException extends Exception {          // checked
    InvalidHourException(String msg) { super(msg); }    // message → getMessage()
}

if (h < 0 || h > 23) throw new InvalidHourException("Invalid Hour");
```

Extend `RuntimeException` instead if callers shouldn't be forced to handle it.

Useful methods: `getMessage()`, `toString()` (class name + message), `printStackTrace()`, `getCause()`.

## try-with-resources (p.184)

```java
try (BufferedReader br = new BufferedReader(new FileReader("prices.txt"));
     PrintWriter pw = new PrintWriter(new FileWriter("tax.txt"))) {
    ...
}   // both closed automatically, in reverse order, even on exceptions
```
Works with anything that implements `AutoCloseable`. Use it for every file, socket and stream.

## Assertions and logging (p.186–195)
`assert x > 0 : "x must be positive";` is checked only when run with `java -ea`. For real programs prefer `java.util.logging.Logger` over `System.out.println` debugging.

## Self-check
- Why does `catch (Exception e)` before `catch (IOException e)` fail to compile?
- What prints: `try { return 1; } finally { System.out.println("f"); }`?
- When would you make a custom exception checked rather than unchecked?
