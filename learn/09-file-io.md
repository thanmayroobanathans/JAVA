---
title: File I/O: Streams, Readers/Writers, File and NIO
co: 2
chapter: Ch 11 Networking and I/O (Streams, Files, NIO)
pages: 343–376
practice: P15, P16, P17, P41
---
## Two kinds of streams (p.343–349)

| | bytes | characters (text) |
|---|---|---|
| read | `InputStream` → `FileInputStream` | `Reader` → `FileReader` |
| write | `OutputStream` → `FileOutputStream` | `Writer` → `FileWriter` |

`InputStreamReader` / `OutputStreamWriter` bridge bytes ↔ characters with a charset.

## Wrappers: decorate a stream with extra powers (p.349)

```java
BufferedReader br = new BufferedReader(new FileReader("input.txt"));  // + readLine()
PrintWriter pw   = new PrintWriter(new FileWriter("output.txt"));     // + println/printf
DataOutputStream dos = new DataOutputStream(new FileOutputStream("x.bin")); // + writeInt...
ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("a.ser")); // + writeObject
```
Each wrapper takes another stream in its constructor. That's the *decorator* pattern.

## The standard recipe

```java
// write
try (PrintWriter pw = new PrintWriter(new FileWriter("prices.txt"))) {
    for (double p : prices) pw.println(p);
}                                         // close() flushes. Forget it and the file may be empty!

// read line by line
try (BufferedReader br = new BufferedReader(new FileReader("prices.txt"))) {
    String line;
    while ((line = br.readLine()) != null) {   // null = end of file
        double p = Double.parseDouble(line.trim());
    }
}
```

`new FileWriter("f.txt", true)` **appends** instead of overwriting.

## java.io.File (p.353)
Represents a *path*, not the contents: `exists()`, `isDirectory()`, `length()`, `delete()`, `mkdirs()`, `listFiles()`, `getAbsolutePath()`.

## NIO: Path and Files (p.361–366)

The modern API (Java 7+), with many one-liners:

```java
Path p = Paths.get("data.txt");
Files.write(p, "90".getBytes(StandardCharsets.UTF_8));
List<String> lines = Files.readAllLines(p, StandardCharsets.UTF_8);
byte[] all = Files.readAllBytes(p);
boolean there = Files.exists(p);
Files.copy(p, Paths.get("backup.txt"), StandardCopyOption.REPLACE_EXISTING);
```

## Exceptions you'll meet
`FileNotFoundException` (a subclass of `IOException`), `IOException`. Both are **checked**: declare `throws IOException` on `main` for small programs, or catch it.

## Self-check
- Why wrap a `FileReader` in a `BufferedReader`?
- What happens if you never close a `PrintWriter`?
- Which is shorter for "read the whole file into a list of lines": `BufferedReader` or `Files`?
