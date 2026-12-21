---
title: Getting Started: JDK, javac and your first program
co: 1
chapter: Ch 2 A First Application · Ch 3 Tools of the Trade
pages: 27–82
practice: P01, P02
---
## What actually happens when you "run Java"

1. You write **source code** in `Main.java`.
2. `javac Main.java` compiles it into **bytecode**: `Main.class`.
3. `java Main` starts the **Java Virtual Machine (JVM)**, which loads `Main.class`, *verifies* the bytecode is safe, and runs it (interpreting it at first, then compiling hot code to machine code with the JIT).

That middle layer is why the same `.class` file runs on Windows, macOS and Linux (book Ch 1, p.7–9).

```bash
javac Main.java      # compile → Main.class
java Main            # run (class name, no .class)
java Main.java       # Java 11+: compile + run a single file in one step
jshell               # interactive "try a line" console (Ch 3, p.70)
```

## Anatomy of the smallest program

```java
public class Main {                         // file must be called Main.java
    public static void main(String[] args) { // the entry point the JVM looks for
        System.out.println("Hello, Java!");
    }
}
```

- `public class Main`: only **one** public class per file, and its name must match the file name.
- `static`: `main` belongs to the class itself, so the JVM can call it without creating an object.
- `String[] args`: command-line arguments.

## Reading input (you'll do this in every problem)

```java
import java.util.Scanner;

Scanner sc = new Scanner(System.in);
int n = sc.nextInt();          // next token as int
double d = sc.nextDouble();
String word = sc.next();       // next token (stops at whitespace)
String line = sc.nextLine();   // rest of the current line
```

> **The #1 Scanner bug:** `nextInt()` leaves the newline in the buffer, so a following `nextLine()` returns `""`. Either call `sc.nextLine()` once to consume it, or read every line with `nextLine()` and parse with `Integer.parseInt(...)`. (Practice: P21.)

## Printing nicely

```java
System.out.println("Area: " + area);
System.out.printf("Interest: %.2f%n", interest);   // 2 decimals, platform newline
String s = String.format("%5d|%-8s|%.3f", 42, "left", Math.PI);
```

## The classpath (Ch 3, p.66)

The classpath tells the JVM where to look for classes: folders or `.jar` files. `java -cp lib/x.jar:. Main` (use `;` on Windows). A **JAR** is just a ZIP of `.class` files plus a manifest (p.77).

## Self-check
- Why can't `main` be an instance (non-static) method?
- What is the difference between `javac` and `java`?
- What does the JVM's *verifier* protect you from?
