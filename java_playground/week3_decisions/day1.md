# Week 3, day 1 (Sat 26 Dec): Statements, blocks, if and else

**Warm-up (5 min):** redo one miss from `mistakes.md`.

## Know
- A block may replace any single statement.
- `else` belongs to the nearest open `if`; indentation means nothing.
- A condition must be a `boolean`.

## Tasks
- [ ] Write `fizz(int)` with `if / else if / else`.
- [ ] Write a dangling-else example whose indentation lies, then fix it with braces.

## Predict the output
Write your answer down before you run it. Save as `Main.java`.

```java
import java.util.*;
import java.time.*;
import java.time.temporal.*;

public class Main {
    public static void main(String[] args) throws Exception {
        int hour = 14;
        if (hour < 15)
            if (hour < 11)
                System.out.println("morning");
        else
            System.out.println("which if am I?");
        System.out.println("done");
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
which if am I?
done
```
</details>

## Why does each fail to compile?
Each is the body of `main`, on its own.

1. `int h = 1; if (h) { }`
2. `if (true) int x = 1;`

<details><summary>Compiler's answer</summary>

1. incompatible types: int cannot be converted to boolean
2. variable declaration not allowed here
</details>

**Done when:** every box is ticked and you can explain each output line.

## In Minecraft
- [ ] A block whose right-click result depends on whether you are sneaking and what you hold.

**Java idea in play:** `if` / `else` chains. When it works, point at the lines in your mod that use today's idea and explain them.
