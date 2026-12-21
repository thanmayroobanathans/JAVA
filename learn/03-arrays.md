---
title: Arrays and 2D Arrays
co: 1
chapter: Ch 4 Arrays
pages: 114–121
practice: P04, P05, P07, P24
---
## Arrays are objects

```java
int[] a = new int[5];          // all zeros; length fixed forever
int[] b = {3, 1, 4, 1, 5};     // array initializer
String[] names = new String[3];// all null
a.length                       // a field, not a method (String uses length())
```

Indexing outside `0..length-1` throws `ArrayIndexOutOfBoundsException` at runtime. Java checks every access (p.117).

## Copying

```java
int[] copy = Arrays.copyOf(b, b.length);
System.arraycopy(src, srcPos, dest, destPos, length);   // fastest block copy
int[] alias = b;      // NOT a copy: both names point at the same array
```

Merging two arrays (P04, P07): allocate `new int[n + m]`, then `arraycopy` each part.

## Useful `java.util.Arrays` helpers
`Arrays.sort(a)`, `Arrays.toString(a)`, `Arrays.equals(a, b)`, `Arrays.fill(a, -1)`, `Arrays.asList(...)`.

## Anonymous arrays (p.119)
`printAll(new String[] {"x", "y"});` creates and passes an array in one expression.

## Multidimensional arrays (p.119)

Java has **arrays of arrays**, not true matrices:

```java
int[][] grid = new int[3][4];          // 3 rows, each an int[4]
grid[1][2] = 7;
int rows = grid.length, cols = grid[0].length;

int[][] jagged = new int[3][];          // rows can have different lengths
jagged[0] = new int[1];
jagged[1] = new int[5];

for (int i = 0; i < grid.length; i++)
    for (int j = 0; j < grid[i].length; j++)
        System.out.print(grid[i][j] + " ");
```

Row-major scanning (outer loop rows, inner loop columns) is what "scan left to right, top to bottom" means in P05.

## Self-check
- After `int[] x = {1,2}; int[] y = x; y[0] = 9;` what is `x[0]`?
- How do you get the number of columns in row 2 of a jagged array?
