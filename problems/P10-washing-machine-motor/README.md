---
id: P10
title: Washing Machine as a Motor (Interface)
difficulty: Easy
co: 1
module: M5 · Interfaces & java.lang
tags: Interfaces, Overloading
book: Ch 5 · Interfaces (p.161), Method Overloading (p.143)
samples: 2
---
# Washing Machine as a Motor (Interface)

Alex and Bob model a washing machine as a motor.

Define an **interface** `Motor`:
```java
void run();
double consume(double capacity);
```
Create `WashingMachine implements Motor`:
- `run()` prints `Washing machine is running`
- an extra overloaded `consume()` (no arguments) prints `Washing machine is consuming electricity`
- `consume(double capacity)` returns the electricity used in kWh: **capacity × 0.05**

In `main`, call `run()`, then `consume()`, then print the result of `consume(capacity)`.

## Input Format
A single number, the capacity (kg).

## Output Format
```
Washing machine is running
Washing machine is consuming electricity
Electricity consumption: <value> kWh
```
Value to **2 decimal places**.

## Hints

- Interface methods are implicitly `public`, so the implementing methods must also be `public`.
- The no-argument `consume()` is an *overload*: same name, different parameters.

## Editorial

An interface is a promise (*a merit badge*, in the book's metaphor) that a class can do something. Because interface methods are always public, forgetting `public` on the implementation is a compile error: "attempting to assign weaker access privileges". The extra `consume()` shows overloading, which the compiler resolves from the arguments.
