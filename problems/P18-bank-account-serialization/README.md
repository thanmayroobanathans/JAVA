---
id: P18
title: Persistent Bank Account (Serialization)
difficulty: Medium
co: 2
module: M11 · Serialization
tags: Serializable, ObjectOutputStream, ObjectInputStream
book: Ch 11 · Streams (p.343): ObjectInputStream / ObjectOutputStream
samples: 2
---
# Persistent Bank Account (Serialization)

Sam deposits and withdraws money, then **saves** his account with Java serialization so it survives a restart.

1. Create a `BankAccount implements Serializable` with a `balance` field and `deposit` / `withdraw` methods.
2. Start with the initial balance, deposit, then withdraw. If the withdrawal is more than the balance, print `Insufficient funds` and skip it.
3. **Serialize** the object to `bankAccount.ser`.
4. **Deserialize** it into a *new* variable (as if the program restarted) and print its balance.

## Input Format
Three numbers on separate lines: `initialBalance`, `depositAmount`, `withdrawAmount`.

## Output Format
```
Final Balance: <balance>
```
(preceded by `Insufficient funds` when the withdrawal fails). Balance to **2 decimal places**.

## Hints

- `try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("bankAccount.ser"))) { out.writeObject(acc); }`
- `readObject()` returns `Object`, so cast it: `(BankAccount) in.readObject()`. It can throw `ClassNotFoundException`.
- Add `private static final long serialVersionUID = 1L;` so saved files stay compatible when you edit the class.

## Editorial

Serialization turns an object graph into bytes; `ObjectOutputStream` is a stream *wrapper* like `PrintWriter`, but for objects (book Ch 11, p.343). The class must implement the marker interface `Serializable`, or `writeObject` throws `NotSerializableException`. Mark fields you don't want saved as `transient`. Printing from the *deserialized* copy proves the data really round-tripped through the file.
