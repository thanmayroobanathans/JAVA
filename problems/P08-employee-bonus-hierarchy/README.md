---
id: P08
title: Employee Bonuses with Hierarchical Inheritance
difficulty: Medium
co: 1
module: M4 · Inheritance & Abstraction
tags: Inheritance, super, Overriding
book: Ch 5 · Subclassing and Inheritance (p.156), Overriding methods (p.159)
samples: 2
---
# Employee Bonuses with Hierarchical Inheritance

Shasha, an HR manager, needs to compute final incomes for a developer and a designer using **hierarchical inheritance**: one parent, two children.

- `Employee` has a `baseSalary` field.
- `Developer extends Employee`: bonus percentage **20**, plus work hours.
- `Designer extends Employee`: bonus percentage **15**, plus work hours.

Each subclass calculates and displays its final income:

final income = baseSalary + (baseSalary × bonus% / 100) × (workHours / 40)

That is, the bonus scales with hours worked relative to a 40-hour week.

## Input Format
- Line 1: developer's `baseSalary workHours`
- Line 2: designer's `baseSalary workHours`

## Output Format
```
Developer's final income: <amount>
Designer's final income: <amount>
```
Amounts to **2 decimal places**.

## Hints

- Put `calculateIncome()` in `Employee` and override it in each child, or make it abstract.
- Call the parent constructor with `super(baseSalary)`.
- Use `workHours / 40.0`, not `/ 40`. Integer division would wipe out the bonus.

## Editorial

Each subclass overrides `calculateIncome()`. Store both objects in `Employee` variables and call the same method: the JVM picks the subclass version at runtime. That's *subtype polymorphism*, the most important idea in Chapter 5. Watch the integer-division trap in `workHours / 40`.
