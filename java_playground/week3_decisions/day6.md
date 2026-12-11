# Week 3, day 6 (Thu 31 Dec): Nesting, labels, break, continue, return

**Warm-up (5 min):** redo one miss from `mistakes.md`, and say yesterday's main rule out loud.

## Know
- `break` leaves a loop or switch; `continue` goes to the next pass.
- With a label, either one can target an outer loop.
- Code right after `break`, `continue` or `return` in the same block does not compile.

## Tasks
- [ ] Search a 2D array and stop at the first hit three ways: a flag, a labelled `break`, and `return`.
- [ ] Print a triangle and a grid with a hole using nested loops and `continue`.

## Predict the output
Write your answer down before you run it. Save as `Main.java`.

```java
import java.util.*;
import java.time.*;
import java.time.temporal.*;

public class Main {
    public static void main(String[] args) throws Exception {
        int found = 0;
        outer:
        for (int r = 0; r < 4; r++) {
            for (int c = 0; c < 4; c++) {
                if (c == 2) continue outer;
                if (r == 3) break outer;
                found += r + c;
            }
        }
        System.out.println(found);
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

1. `for (;;) { break; int x = 1; }`
2. `if (true) { break; }`

<details><summary>Compiler's answer</summary>

1. unreachable statement
2. break outside switch or loop
</details>

**Done when:** every box is ticked and you can explain each output line.

## In Minecraft
- [ ] Make the scanner stop at the first diamond ore and show where it is.

**Java idea in play:** labelled `break` against `return`. When it works, point at the lines in your mod that use today's idea and explain them.
