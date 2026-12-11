# Day 7 (Fri 18 Dec): I/O, JDBC and review

**Chapters 14 and 15, then a practice test**

**Review question (answer from memory first):** Why is the loop over `safe` allowed to add to it, when an `ArrayList` would throw?

## Steps
1. Read each chapter's summary and "Exam Essentials" first, so you know what to look for.
2. Skim what you already know. Slow down on anything that surprises you.
3. Do the review questions at the end of each chapter, closed book. Mark every miss in `mistakes.md`.
4. Do the puzzle below.

## Watch for
- Which stream classes are for bytes and which for characters; which wrap others.
- `Path` methods work on the text of a path; `Files` methods touch the disk.
- `resolve`, `relativize`, `normalize`.
- Serialization: what is skipped (`transient`, `static`) and which constructors run.
- JDBC: column and parameter numbers start at 1; call `rs.next()` before reading.
- Close order of `Connection`, `PreparedStatement`, `ResultSet`.

## Predict the output
Save as `Main.java`. Write your prediction on paper **before** running it.

```java
import java.util.*;
import java.util.concurrent.*;
import java.util.stream.*;

public class Main {
    static class Save implements java.io.Serializable {
        String name;
        transient int level = 3;
        Save(String name, int level) { this.name = name; this.level = level; }
        public String toString() { return name + " " + level; }
    }

    public static void main(String[] args) throws Exception {
        var a = java.nio.file.Path.of("home", "user", "..", "docs");
        System.out.println(a.getNameCount() + " " + a.normalize().getNameCount());
        System.out.println(a.getName(0) + " " + a.getFileName());
        System.out.println(java.nio.file.Path.of("a").relativize(java.nio.file.Path.of("b")).getNameCount());

        var bytes = new java.io.ByteArrayOutputStream();
        try (var out = new java.io.ObjectOutputStream(bytes)) {
            out.writeObject(new Save("steve", 7));
        }
        try (var in = new java.io.ObjectInputStream(new java.io.ByteArrayInputStream(bytes.toByteArray()))) {
            System.out.println(in.readObject());
        }
    }
}
```

```powershell
javac --release 17 Main.java
```
```powershell
java Main
```

<details><summary>Answer</summary>

```
4 2
home docs
2
steve 0
```
</details>

## Does it compile?
None of these do. Say why before opening the answer.

1. `Path p = new Path("a");`
2. `new java.io.FileReader("x").read();`

<details><summary>Why</summary>

1. `Path` is an interface
2. the checked `IOException` is not handled
</details>

**Done when:** you can explain every line of the puzzle output, and your misses are written down.

**Tonight's question for tomorrow:** Why is `level` not 7, and not 3, after reading the object back?
