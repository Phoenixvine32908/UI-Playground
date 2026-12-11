# Day 2 (Sun 13 Dec): Core APIs and methods

**Chapters 4 and 5**

**Review question (answer from memory first):** Which of these get default values: static fields, instance fields, local variables?

## Steps
1. Read each chapter's summary and "Exam Essentials" first, so you know what to look for.
2. Skim what you already know. Slow down on anything that surprises you.
3. Do the review questions at the end of each chapter, closed book. Mark every miss in `mistakes.md`.
4. Do the puzzle below.

## Watch for
- `String` is immutable; `StringBuilder` is not.
- `==` compares references.
- `substring(a, b)` stops before `b`.
- Java passes everything by value, including references.
- Overload choice order: exact, then widening, then boxing, then varargs.
- Dates and times are immutable: a result you ignore is lost.

## Predict the output
Save as `Main.java`. Write your prediction on paper **before** running it.

```java
import java.util.*;
import java.util.concurrent.*;
import java.util.stream.*;

public class Main {
    static void change(StringBuilder b) {
        b.append("b");
        b = new StringBuilder("z");
    }
    static void call(long n) { System.out.println("long"); }
    static void call(Integer n) { System.out.println("Integer"); }
    static void call(int... n) { System.out.println("varargs"); }

    public static void main(String[] args) throws Exception {
        String s = "java";
        s.toUpperCase();
        StringBuilder sb = new StringBuilder("java");
        sb.append("17").reverse();
        System.out.println(s + " " + sb);

        StringBuilder keep = new StringBuilder("a");
        change(keep);
        System.out.println(keep);

        call(5);
        call((byte) 5);

        System.out.println("animals".substring(1, 4));
        System.out.println(Math.round(-2.5) + " " + Math.floor(-2.5));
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
java 71avaj
ab
long
long
nim
-2 -3.0
```
</details>

## Does it compile?
None of these do. Say why before opening the answer.

1. `final int[] n = {1}; n = new int[2];`
2. `String t = "a" - "b";`
3. `char c = 'a'; c = c + 1;`

<details><summary>Why</summary>

1. a `final` reference cannot be reassigned
2. no `-` for strings
3. `c + 1` is an `int`
</details>

**Done when:** you can explain every line of the puzzle output, and your misses are written down.

**Tonight's question for tomorrow:** Why does `sb` change but `s` does not?
