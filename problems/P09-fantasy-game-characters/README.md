---
id: P09
title: Fantasy Game Characters (Abstract Class)
difficulty: Easy
co: 1
module: M4 · Inheritance & Abstraction
tags: Abstract class, Polymorphism
book: Ch 5 · Subclassing (p.156), abstract methods (p.161)
samples: 2
---
# Fantasy Game Characters (Abstract Class)

Jessica is designing a game. Create an **abstract class** `GameCharacter` with two abstract methods, `attack()` and `defend()`. Two subclasses extend it:

| Class | attack() | defend() |
|---|---|---|
| `Warrior` | strength × 3 | strength × 2 |
| `Wizard`  | magic power × 2 | magic power × 1 |

## Input Format
- Line 1: choice, `1` for Warrior or `2` for Wizard
- Line 2: integer strength / magic power (only present for a valid choice)

## Output Format
For a Warrior with strength 10:
```
Warrior attacks with power 30
Warrior defends with power 20
```
For a Wizard with magic power 10:
```
Wizard attacks with power 20
Wizard defends with power 10
```
For any other choice print `Invalid choice`.

## Hints

- `abstract class GameCharacter { abstract int attack(); abstract int defend(); }`
- Declare a `GameCharacter` variable and assign either subclass to it.

## Editorial

An abstract class can't be instantiated. It is a contract with some shared parts. Here the shared part is the `name` and the `play()` method that prints both lines; each subclass only fills in the numbers. Adding a third class (say `Archer`) would need no change to `play()`. That's the payoff of polymorphism.
