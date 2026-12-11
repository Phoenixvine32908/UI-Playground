# Day 1 (Sat 12 Dec): Building blocks, operators, decisions

**Chapters 1 to 3**

**Review question (answer from memory first):** What do you already know about today's topics? Write two things.

## Steps
1. Read each chapter's summary and "Exam Essentials" first, so you know what to look for.
2. Skim what you already know. Slow down on anything that surprises you.
3. Do the review questions at the end of each chapter, closed book. Mark every miss in `mistakes.md`.
4. Do the puzzle below.

## Watch for
- Default values: fields get them, local variables do not.
- `var`: only for local variables with an initializer; never `var x = null;`.
- Numeric promotion: `byte + byte` is an `int`.
- Compound operators (`+=`) cast for you.
- Pattern matching `instanceof`: where is the binding in scope?
- `switch` expressions: `yield`, and every possible value must be covered.

## Predict the output
Save as `Main.java`. Write your prediction on paper **before** running it.

```java
import java.util.*;
import java.util.concurrent.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        int x = 5;
        int y = x++ + ++x;
        System.out.println(x + " " + y);

        short s = 10;
        s += 1_000_000;
        System.out.println(s);

        Integer a = 127, b = 127, c = 128, d = 128;
        System.out.println((a == b) + " " + (c == d));

        var out = switch (x) {
            case 1, 2 -> "low";
            case 7 -> { String t = "seven"; yield t; }
            default -> "other";
        };
        System.out.println(out);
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
7 12
16970
true false
seven
```
</details>

## Does it compile?
None of these do. Say why before opening the answer.

1. `byte p = 10; p = p + 1;`
2. `var q = null;`
3. `long big = 3_000_000_000;`

<details><summary>Why</summary>

1. `p + 1` is an `int`
2. no type to infer
3. an `int` literal that is too large; it needs `L`
</details>

**Done when:** you can explain every line of the puzzle output, and your misses are written down.

**Tonight's question for tomorrow:** Which of these get default values: static fields, instance fields, local variables?
