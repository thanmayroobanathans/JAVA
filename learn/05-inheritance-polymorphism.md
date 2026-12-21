---
title: Inheritance, Polymorphism, Abstract Classes and Interfaces
co: 1
chapter: Ch 5 Advanced Class Design
pages: 155–167
practice: P08, P09, P10, P27, P29
---
## extends: inheritance (p.156)

```java
class Employee {
    protected double baseSalary;
    Employee(double s) { baseSalary = s; }
    double income() { return baseSalary; }
}

class Developer extends Employee {
    Developer(double s) { super(s); }                 // call parent constructor first
    @Override double income() { return super.income() * 1.2; } // reuse parent logic
}
```

- A class extends **exactly one** class (single inheritance); everything ultimately extends `Object`.
- **Hierarchical** inheritance = several children of one parent (P08). **Multilevel** = a chain (A → B → C).

## Overriding vs overloading vs shadowing

| | decided at | example |
|---|---|---|
| **Overloading** | compile time, by argument types | `consume()` / `consume(double)` |
| **Overriding** | **run time**, by the object's actual class | `Developer.income()` replaces `Employee.income()` |
| **Shadowing** a field | compile time, by the reference type | subclass declares a field with the same name (avoid!) |

The book's key example (p.160): `Animal creature = new Cat(); creature.sleep();` calls **Cat's** `sleep()`. Methods are looked up dynamically; fields are not. This is **subtype polymorphism**.

`@Override` makes the compiler check that you really are overriding (a typo in the name would otherwise silently create a new method).

## Abstract classes

```java
abstract class GameCharacter {
    abstract int attack();              // no body: subclasses MUST implement
    void play() { System.out.println(attack()); }   // shared code is allowed
}
```
You can't `new` an abstract class. Use one when subclasses share **state or code**.

## Interfaces (p.161)

```java
interface Motor {
    void run();                          // implicitly public abstract
    double consume(double capacity);
    default void stop() { System.out.println("stopped"); } // Java 8 default method
}

class WashingMachine implements Motor {
    public void run() { ... }            // must be public!
    public double consume(double c) { return c * 0.05; }
}
```

An interface is a **capability contract** (the book calls it a merit badge). A class can implement **many** interfaces, which is Java's answer to multiple inheritance. Interface types work anywhere a class type does: variables, parameters, return types.

**Abstract class or interface?** Interface for "can do X" across unrelated classes (`Comparable`, `Runnable`, `Serializable`); abstract class for "is a kind of X" with shared implementation.

## Casting and instanceof
```java
Employee e = new Developer(1000);   // upcast: always safe, implicit
if (e instanceof Developer) {
    Developer d = (Developer) e;    // downcast: needs a check, else ClassCastException
}
```

## Inner classes (p.163)
A class inside a class. A (non-static) inner class can use the outer object's fields; `RangeIterator` in P29 reads `end` and `step` straight from its `Range`. **Anonymous inner classes** (p.165) create a one-off implementation inline; lambdas (lesson 13) replace most of them.

## Self-check
- Given `Employee e = new Designer(...)`, which `income()` runs?
- Why must interface method implementations be `public`?
- Can an abstract class have a constructor? (Yes, for its subclasses to call with `super`.)
