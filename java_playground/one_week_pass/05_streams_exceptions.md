# Day 5 (Wed 16 Dec): Streams, exceptions and localization

**Chapters 10 and 11**

**Review question (answer from memory first):** `list.remove(1)` and `list.remove(Integer.valueOf(1))`: what is the difference?

## Steps
1. Read each chapter's summary and "Exam Essentials" first, so you know what to look for.
2. Skim what you already know. Slow down on anything that surprises you.
3. Do the review questions at the end of each chapter, closed book. Mark every miss in `mistakes.md`.
4. Do the puzzle below.

## Watch for
- Nothing runs until a terminal operation. A stream can be used once.
- Infinite streams need a short-circuit.
- `Collectors`: `groupingBy`, `partitioningBy`, `toMap` (duplicate keys throw).
- Checked exceptions must be caught or declared; a catch for one that cannot happen does not compile.
- `try`-with-resources closes in reverse order, before `catch` and `finally`.
- `finally` beats an earlier `return`.
- Number, date and message formatting, and how resource bundles are chosen.

## Predict the output
Save as `Main.java`. Write your prediction on paper **before** running it.

```java
import java.util.*;
import java.util.concurrent.*;
import java.util.stream.*;

public class Main {
    record Res(String name) implements AutoCloseable {
        public void close() { System.out.println("close " + name); }
    }
    @SuppressWarnings("finally")
    static int f() {
        try { return 1; } finally { return 2; }
    }

    public static void main(String[] args) throws Exception {
        Stream.of("a", "b", "c")
              .peek(x -> System.out.print("peek " + x + "; "))
              .map(String::toUpperCase)
              .limit(2)
              .forEach(x -> System.out.print("got " + x + "; "));
        System.out.println();

        System.out.println(Stream.of(1, 2, 3, 4, 5).collect(Collectors.partitioningBy(n -> n % 2 == 0)));
        System.out.println(IntStream.iterate(1, n -> n * 2).limit(5).sum());
        System.out.println(f());

        try (var one = new Res("one"); var two = new Res("two")) {
            throw new IllegalStateException("body");
        } catch (IllegalStateException e) {
            System.out.println("caught " + e.getMessage());
        } finally {
            System.out.println("finally");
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
peek a; got A; peek b; got B; 
{false=[1, 3, 5], true=[2, 4]}
31
2
close two
close one
caught body
finally
```
</details>

## Does it compile?
None of these do. Say why before opening the answer.

1. `try { } catch (java.io.IOException e) { }`
2. `try { } catch (Exception e) { } catch (RuntimeException e) { }`
3. `Optional<String> o = Optional.of("a"); String s = o;`

<details><summary>Why</summary>

1. nothing in the block can throw it
2. the second catch can never be reached
3. an `Optional` is not its value
</details>

**Done when:** you can explain every line of the puzzle output, and your misses are written down.

**Tonight's question for tomorrow:** What order do `close`, `catch` and `finally` happen in?
