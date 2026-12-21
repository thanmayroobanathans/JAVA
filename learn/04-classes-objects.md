---
title: Classes, Objects, Constructors and static
co: 1
chapter: Ch 5 Objects in Java
pages: 123–155
practice: P06, P07, P28
---
## Class = blueprint, object = instance

```java
class Rectangle {
    private int length, breadth;            // fields (state)

    Rectangle(int length, int breadth) {    // constructor: no return type
        this.length = length;               // `this.` separates field from parameter
        this.breadth = breadth;
    }

    int area() { return length * breadth; } // methods (behaviour)
}

Rectangle r = new Rectangle(5, 4);          // `new` allocates + runs the constructor
r.area();
```

**Encapsulation:** keep fields `private`, expose behaviour through methods. Callers can't put the object into a nonsense state.

## Access modifiers (p.153)

| modifier | same class | same package | subclass | everywhere |
|---|---|---|---|---|
| `private` | ✔ | | | |
| *(none)* package-private | ✔ | ✔ | | |
| `protected` | ✔ | ✔ | ✔ | |
| `public` | ✔ | ✔ | ✔ | ✔ |

## Static members (p.131)

`static` fields and methods belong to the **class**, with one copy shared by all objects:

```java
class Customer {
    private static int count = 0;   // shared counter
    private final int id;
    Customer() { id = ++count; }
    static int getCount() { return count; }   // call as Customer.getCount()
}
```

A static method has no `this`, so it can't touch instance fields directly. `static final` makes constants: `static final double TAX = 0.10;`

## Overloading (p.143)

Same method name, different parameter lists. The **compiler** picks one from the argument types:

```java
void consume() { ... }
double consume(double capacity) { ... }
```

## Constructors (p.145)
- No constructor written? Java supplies a no-arg default one.
- Write any constructor and the default disappears.
- Chain with `this(...)` as the **first** statement (P28).

## Wrappers and autoboxing (p.141)
`int ↔ Integer`, `double ↔ Double`. Collections only hold objects, so `list.add(5)` autoboxes. Watch out: `Integer a = 1000, b = 1000; a == b` is **false** (two objects). Use `equals`.

## Garbage collection (p.148)
You never `free` memory. When nothing references an object any more, the GC reclaims it.

## Packages (p.149)
`package com.thanmay.arena;` at the top; `import java.util.*;` to use other packages' classes without full names. `java.lang` (String, Math, System) is imported automatically.

## Self-check
- What breaks if you add a 2-arg constructor to a class that code elsewhere creates with `new X()`?
- Can a static method call an instance method directly? Why not?
