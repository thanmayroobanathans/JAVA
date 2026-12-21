---
id: P19
title: Savings Category via Serialization
difficulty: Easy
co: 2
module: M12 · Serialization
tags: Serializable, if-else ladder
book: Ch 11 · Streams (p.343): object streams
samples: 3
---
# Savings Category via Serialization

Alice tracks her savings. Create a `SavingsData implements Serializable` holding `salary` and `savings`, serialize it to **`savings.ser`**, deserialize it, and print the category from the **deserialized** object.

savings % = savings / salary × 100

| Condition | Category |
|---|---|
| 1 ≤ % < 10 | `Poor savings` |
| 10 ≤ % < 20 | `Good savings` |
| % ≥ 20 | `High savings` |
| anything else (including salary ≤ 0) | `Invalid input` |

## Input Format
Two numbers: `salary savings`.

## Output Format
The category on one line.

## Hints

- Put a `category()` method on `SavingsData` itself.
- Check `salary <= 0` first to avoid dividing by zero.

## Editorial

Same serialization round trip as P18, but the logic lives on the object, so the deserialized copy can answer by itself. An `if / else if` ladder in increasing order means each branch only checks its lower bound.
