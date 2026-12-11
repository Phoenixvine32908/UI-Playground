# Week 3, day 4 (Tue 29 Dec): while, do/while, infinite loops, unreachable code

**Warm-up (5 min):** redo one miss from `mistakes.md`, and say yesterday's main rule out loud.

## Know
- `do` runs the body at least once and ends with `;`.
- `while (true)` with no `break` makes the code after it unreachable, which is an error.
- `while (false) { }` with a body is also unreachable. `if (false)` is allowed.

## Tasks
- [ ] Write a digit-sum with `while`, then with `do`. Which handles 0 more naturally?
- [ ] Write three loops that never end by mistake, and stop each with Ctrl+C.

## Predict the output
Write your answer down before you run it. Save as `Main.java`.

```java
import java.util.*;
import java.time.*;
import java.time.temporal.*;

public class Main {
    public static void main(String[] args) throws Exception {
        int n = 10;
        do { n--; } while (n > 10);
        while (n > 10) n++;
        System.out.println(n);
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
9
```
</details>

## Why does each fail to compile?
Each is the body of `main`, on its own.

1. `while (true) { } System.out.println();`
2. `while (false) { int a = 1; }`
3. `do { } while (true) int b = 1;`

<details><summary>Compiler's answer</summary>

1. unreachable statement
2. unreachable statement
3. ';' expected
</details>

**Done when:** every box is ticked and you can explain each output line.

## In Minecraft
- [ ] A block entity with a ticker that counts down and then drops a ruby (`EntityBlock`, `getTicker`). Do nothing on the client.

**Java idea in play:** loops without loops: one step per tick, and early `return`. When it works, point at the lines in your mod that use today's idea and explain them.
