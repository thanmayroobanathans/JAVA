---
title: Lambda Expressions and Streams
co: 3
chapter: Ch 13 Expanding Java: Lambda Expressions
pages: 429–437
practice: P42, P35
---
## Lambdas (p.430)

A lambda is a compact anonymous function: `(params) -> expression` or `(params) -> { statements; }`.

```java
n -> n + 1
(a, b) -> a * b
() -> System.out.println("hi")
(String s) -> { String t = s.trim(); return t.length(); }
```

A lambda can be used wherever a **functional interface** (an interface with exactly one abstract method, a "SAM") is expected:

```java
Runnable r = () -> System.out.println("run");               // was an anonymous inner class
Comparator<Student> byAge = (a, b) -> Integer.compare(a.age, b.age);
new Thread(() -> work()).start();
```

Built-in functional interfaces in `java.util.function`: `Predicate<T>` (T → boolean), `Function<T,R>`, `Consumer<T>`, `Supplier<T>`, `BinaryOperator<T>`.

Lambdas can read local variables that are **effectively final** (never reassigned).

## Method references
`String::length`, `System.out::println`, `Integer::sum`, `Student::getName`, `ArrayList::new`: shorthand when the lambda just calls one method.

## Streams

A stream is a pipeline over data: **source → intermediate ops → terminal op**. Nothing runs until the terminal op.

```java
List<Integer> nums = Arrays.asList(5, 2, 8, 1, 9, 4);

List<Integer> evenSquares = nums.stream()
        .filter(x -> x % 2 == 0)        // keep evens
        .map(x -> x * x)                 // transform
        .collect(Collectors.toList());   // [4, 64, 16]

int sum   = nums.stream().mapToInt(Integer::intValue).sum();
int max   = nums.stream().mapToInt(Integer::intValue).max().getAsInt();
double av = nums.stream().mapToInt(Integer::intValue).average().orElse(0);
long big  = nums.stream().filter(x -> x > 4).count();
String s  = nums.stream().sorted(Comparator.reverseOrder())
                .map(String::valueOf).collect(Collectors.joining(" "));
Map<Boolean, List<Integer>> parts = nums.stream().collect(Collectors.partitioningBy(x -> x > 4));
Map<String, Long> counts = words.stream().collect(Collectors.groupingBy(w -> w, Collectors.counting()));
```

| intermediate | terminal |
|---|---|
| `filter`, `map`, `sorted`, `distinct`, `limit`, `skip`, `mapToInt` | `collect`, `forEach`, `count`, `sum`, `max`, `reduce`, `anyMatch`, `findFirst` |

A stream can be consumed **once**. Streams don't modify their source.

## Retrofitting your code (p.431)
The book's advice for any new feature: research it (JSR, docs), try it in a small spot, measure, then adopt. Lambdas are a great first candidate: every anonymous `Comparator`/`Runnable` in your code can become one line.

## Self-check
- Which interfaces can a lambda implement?
- What does `nums.stream().map(x -> x * 2);` alone do? (Nothing: no terminal operation.)
