---
id: P20
title: Generic RecordHolder for Academic Data
difficulty: Medium
co: 3
module: M13 · Generics
tags: Generics, Bounded types, Interfaces
book: Ch 7 · Enter Generics (p.205), Talking About Types (p.208)
samples: 2
---
# Generic RecordHolder for Academic Data

A university wants one **type-safe** container that can hold any academic record.

1. An interface `AcademicRecord` with `void displayRecordInfo();`
2. A generic class `RecordHolder<T extends AcademicRecord>` with:
   - a private field holding the record,
   - a constructor taking the record,
   - `T getRecord()`,
   - `void displayRecordInfo()` that delegates to the record.
3. Two record classes:
   - `GradeRecord(String studentName, Double grade)` prints `Grade for <studentName>: <grade>`
   - `EnrollmentRecord(String courseName, Integer studentId)` prints `Student <studentId> is enrolled in <courseName>`

In `main`, put each record in its own `RecordHolder` and call `displayRecordInfo()` on both holders (grade first). Then print the result of `getRecord()` on the grade holder, as shown below, to prove that no cast is needed.

## Input Format
- Line 1: student name
- Line 2: grade (decimal)
- Line 3: course name
- Line 4: student id (integer)

## Output Format
```
Grade for <name>: <grade>
Student <id> is enrolled in <course>
Holder returned a GradeRecord for <name>
```
`<grade>` is printed the way Java prints a `Double` (e.g. `92.5`, `88.0`).

## Hints

- `class RecordHolder<T extends AcademicRecord> { private T record; ... }`
- The bound `extends AcademicRecord` is what lets you call `record.displayRecordInfo()` inside the generic class.
- `RecordHolder<GradeRecord> h = ...; GradeRecord g = h.getRecord();` needs no cast. That's what generics buy you.

## Editorial

Without the bound, `T` is treated as `Object` inside the class and `record.displayRecordInfo()` would not compile. `<T extends AcademicRecord>` tells the compiler every `T` has that method. Book Ch 7 explains that generics are checked at compile time and then **erased**: at runtime a `RecordHolder<GradeRecord>` and a `RecordHolder<EnrollmentRecord>` are the same class.
