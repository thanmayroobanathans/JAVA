---
title: Generics: Type Parameters, Bounds, Wildcards, Erasure
co: 3
chapter: Ch 7 Enter Generics … Casts
pages: 203–216
practice: P20, P36, P29
---
## Why generics (p.203–205)

Before Java 5 a `List` held `Object`s, and every `get` needed a cast that could fail at **runtime**. Generics move that check to **compile time**:

```java
List<String> names = new ArrayList<String>();
names.add(42);              // compile error, caught early
String s = names.get(0);    // no cast needed
```

## Generic classes

```java
class RecordHolder<T extends AcademicRecord> {   // T is a type parameter
    private final T record;
    RecordHolder(T record) { this.record = record; }
    T getRecord() { return record; }
    void display() { record.displayRecordInfo(); } // allowed thanks to the bound
}

RecordHolder<GradeRecord> h = new RecordHolder<>(new GradeRecord("Asha", 9.1));
GradeRecord g = h.getRecord();
```

Naming convention: `T` type, `E` element, `K`/`V` key/value.

## Generic methods

```java
static <T extends Comparable<T>> T max(List<T> items) { ... }   // <T> before the return type
static <T> void swapEnds(List<T> items) { ... }
```
The compiler *infers* `T` from the arguments.

## Bounds
- `<T extends Number>`: T must be Number or a subclass; you may call Number's methods.
- `<T extends Comparable<T>>`: T can compare itself (needed to find a max or sort).
- Multiple: `<T extends Number & Comparable<T>>`.

## "Why isn't a List<Date> a List<Object>?" (p.214)

Because then you could do `List<Object> objs = dates; objs.add("oops");` and corrupt the date list. Generic types are **invariant**. Wildcards give controlled flexibility:

| wildcard | read as | you can |
|---|---|---|
| `List<?>` | list of something | read as `Object` |
| `List<? extends Number>` | list of some Number subtype | **read** Numbers (producer) |
| `List<? super Integer>` | list that accepts Integers | **add** Integers (consumer) |

Memory hook: **PECS**, *Producer Extends, Consumer Super*. That's why `Collections.sort` is declared `<T extends Comparable<? super T>>` (p.218).

## Erasure: "There is no spoon" (p.209)
Generic type information exists only at compile time. After compiling, `List<String>` and `List<Integer>` are both plain `List`. Consequences:
- `new T()` and `new T[10]` are illegal.
- `obj instanceof List<String>` is illegal (use `List<?>`).
- You can't overload `f(List<String>)` and `f(List<Integer>)`: same erasure.

## Raw types (p.211)
`List list = new ArrayList();` (no `<...>`) compiles with warnings and loses all checking. They exist only for pre-2004 code; never write new ones.

## Self-check
- Why can't `RecordHolder<T>` (no bound) call `record.displayRecordInfo()`?
- Can you add an `Integer` to a `List<? extends Number>`? Why not?
