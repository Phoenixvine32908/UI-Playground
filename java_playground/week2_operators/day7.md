# Week 2, day 7 (Fri 25 Dec): Review and build: expression drills

**Warm-up (5 min):** redo one miss from `mistakes.md`, and say yesterday's main rule out loud.

## Know
- No new material.

## Tasks
- [ ] Do all chapter 2 review questions, closed book. Log each miss.
- [ ] Build `Bits`: print any `int` in binary, its complement, and show that `~x == -x - 1` for 20 random values.
- [ ] Build `Wallet`: balances in `long` cents, with overflow checked before every add. Test the limits.
- [ ] Rewrite the precedence table from memory.

## Predict the output
Write your answer down before you run it. Save as `Main.java`.

```java
import java.util.*;
import java.time.*;
import java.time.temporal.*;

public class Main {
    public static void main(String[] args) throws Exception {
        int x = 5;
        x += x++ + ++x;
        System.out.println(x);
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
17
```
</details>

**Done when:** every box is ticked and you can explain each output line.

## In Minecraft
- [ ] A counter block with an `IntegerProperty` from 0 to 15 that gives that redstone signal.

**Java idea in play:** wrapping with `%`, all operators together. When it works, point at the lines in your mod that use today's idea and explain them.
