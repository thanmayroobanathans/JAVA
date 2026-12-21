---
title: Object Serialization
co: 2
chapter: Ch 11 Streams: ObjectInputStream / ObjectOutputStream
pages: 343–352
practice: P18, P19
---
The book lists `ObjectInputStream`/`ObjectOutputStream` among the stream wrappers in Ch 11 but covers serialization only briefly. Here's everything the lab needs.

## What it is
**Serialization** turns an object (and every object it references) into a stream of bytes; **deserialization** rebuilds it. You use it to save state to a file (Sam's bank account surviving a restart) or to send objects over a network.

> Not to be confused with "serializing access" in the threads chapter, which means *one at a time* (the book makes the same warning, p.269).

## The three ingredients

```java
import java.io.*;

class BankAccount implements Serializable {       // 1. marker interface (no methods)
    private static final long serialVersionUID = 1L;  // 2. version stamp
    private double balance;
    private transient String sessionToken;        // 3. transient = NOT saved
}
```

1. `Serializable` is a **marker interface**: it just grants permission. Without it `writeObject` throws `NotSerializableException`. Every field's type must be serializable too (or `transient`).
2. `serialVersionUID`: if you change the class and the stored file's UID doesn't match, reading fails with `InvalidClassException`. Declaring it yourself keeps old files readable after harmless edits.
3. `transient` fields are skipped and come back as default values (0, false, null). Static fields are never saved (they belong to the class).

## Save and load

```java
// serialize
try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("bankAccount.ser"))) {
    out.writeObject(account);
}

// deserialize: returns Object, so cast
try (ObjectInputStream in = new ObjectInputStream(new FileInputStream("bankAccount.ser"))) {
    BankAccount loaded = (BankAccount) in.readObject();   // may throw ClassNotFoundException
}
```

Note that deserialization does **not** call your constructor. The object is rebuilt directly from the bytes.

## Exam checklist
- implements `Serializable` ✔
- `writeObject` / `readObject` wrapped in try-with-resources ✔
- cast after `readObject` ✔
- handle or declare `IOException` **and** `ClassNotFoundException` ✔
- print from the *deserialized* object to prove the round trip ✔

## Self-check
- What value does a `transient int` field have after deserialization?
- Why can deserializing untrusted files be dangerous? (It can construct arbitrary objects; real systems use JSON or validated formats instead.)
