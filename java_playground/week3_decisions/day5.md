# Week 3, day 5 (Wed 30 Dec): for and for-each

**Warm-up (5 min):** redo one miss from `mistakes.md`, and say yesterday's main rule out loud.

## Know
- `for (init; condition; update)`: all three parts are optional.
- Several initializers share one type.
- For-each works on arrays and `Iterable`s; the right side cannot be a `Map` or a `String`.

## Tasks
- [ ] Print an array forwards, backwards and every second element.
- [ ] Loop over a `Map` through `entrySet()`.
- [ ] Assign to the loop variable inside a for-each and check whether the array changed.

## Predict the output
Write your answer down before you run it. Save as `Main.java`.

```java
import java.util.*;
import java.time.*;
import java.time.temporal.*;

public class Main {
    public static void main(String[] args) throws Exception {
        for (int i = 0, j = 5; i < j; i++, j--) System.out.print(i + "" + j + " ");
        System.out.println();
        int[] values = {1, 2};
        for (int v : values) v = v * 10;
        System.out.println(values[0] + values[1]);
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
05 14 23 
3
```
</details>

## Why does each fail to compile?
Each is the body of `main`, on its own.

1. `for (int i = 0, long j = 0; i < 1; i++) { }`
2. `for (char c : "abc") { }`

<details><summary>Compiler's answer</summary>

1. <identifier> expected
2. for-each not applicable to expression type
</details>

**Done when:** every box is ticked and you can explain each output line.

## In Minecraft
- [ ] A scanner that counts ores in a 9x9x9 cube around the player.

**Java idea in play:** nested `for` loops, and for-each over `BlockPos.betweenClosed`. When it works, point at the lines in your mod that use today's idea and explain them.
