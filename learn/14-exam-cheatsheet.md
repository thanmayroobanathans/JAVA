---
title: Exam Cheat Sheet: Course Outcomes at a Glance
co: 0
chapter: All chapters
pages: -
practice: P12, P14, P18, P20, P22
---
## CO1: Fundamentals and OOP
- `public class Main` + `public static void main(String[] args)`; one public class per file.
- Integer division `7/2 == 3`; use `7/2.0`. Overflow wraps silently.
- `String` immutable → build with `StringBuilder`. Compare with `.equals`.
- Encapsulation: `private` fields + methods. Constructor chaining `this(...)`; parent constructor `super(...)` (must be first line).
- **Overloading** = same name, different params (compile time). **Overriding** = same signature in a subclass (run time, polymorphism). Use `@Override`.
- `abstract class`: can't instantiate; may have fields, constructors, concrete methods.
- `interface`: methods implicitly `public abstract` (plus `default`/`static` since Java 8); implement many. Implementations must be `public`.

## CO2: Exceptions, threads, files
- Checked (`Exception`) must be caught or declared with `throws`; unchecked (`RuntimeException`) needn't be.
- Catch most specific first. Multi-catch alternatives can't be related by inheritance (`NumberFormatException` ⊂ `IllegalArgumentException`!).
- `finally` always runs. try-with-resources closes `AutoCloseable`s automatically.
- Custom exception: `class X extends Exception { X(String m) { super(m); } }`.
- Threads: `implements Runnable` + `new Thread(r).start()`; `join()` waits.
- `synchronized` = mutual exclusion + visibility. `wait()` releases the lock; always inside `synchronized` and inside a `while` loop; `notifyAll()` after changing state.
- Files: `PrintWriter(new FileWriter(f))` to write, `BufferedReader(new FileReader(f))` + `readLine()` to read; `null` = EOF.
- Serialization: `implements Serializable`, `ObjectOutputStream.writeObject`, `(Type) ObjectInputStream.readObject()`; `transient` skips a field; handle `IOException` + `ClassNotFoundException`.

## CO3: Collections and generics
- `List` (ordered, dupes), `Set` (unique), `Queue` (offer/poll/peek), `Map` (key→value, not a Collection).
- Hash* = no order; Linked* = insertion order; Tree* = sorted.
- `Collections.sort(list)` needs `Comparable`; otherwise pass a `Comparator`.
- Remove while iterating only via `Iterator.remove()`.
- Generic class `class Box<T>`, method `static <T> void f(T x)`, bound `<T extends Comparable<T>>`.
- Erasure: no `new T()`, no `instanceof List<String>`.
- PECS: `? extends` to read, `? super` to write.

## Classic output questions
```java
System.out.println(1 + 2 + "3");           // 33
System.out.println("1" + 2 + 3);           // 123
System.out.println(10 / 4 * 4);            // 8
System.out.println(-7 % 3);                // -1
System.out.println('a' + 1);               // 98
System.out.println((char) ('a' + 1));      // b
Integer a = 127, b = 127; System.out.println(a == b);   // true (cached)
Integer c = 128, d = 128; System.out.println(c == d);   // false
String s1 = "hi", s2 = "hi"; System.out.println(s1 == s2);  // true (string pool)
System.out.println(new String("hi") == "hi");            // false
```
