# Week 3, day 7 (Fri 01 Jan): Review and build: text menu

**Warm-up (5 min):** redo one miss from `mistakes.md`, and say yesterday's main rule out loud.

## Know
- No new material.

## Tasks
- [ ] Do all chapter 3 review questions, closed book. Log each miss.
- [ ] Build a menu with `Scanner`: add, list, remove and quit, using a labelled outer loop and a switch expression.
- [ ] Add a number-guessing option that uses `do/while`.

## Predict the output
Write your answer down before you run it. Save as `Main.java`.

```java
import java.util.*;
import java.time.*;
import java.time.temporal.*;

public class Main {
    public static void main(String[] args) throws Exception {
        var i = 0;
        for (; i < 10; ) { if (++i % 3 != 0) continue; System.out.print(i + " "); }
        System.out.println(i);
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
3 6 9 10
```
</details>

**Done when:** every box is ticked and you can explain each output line.

## In Minecraft
- [ ] A small machine: idle, working and done states, with the state shown on right click. Save its progress (`saveAdditional`, `loadAdditional`).

**Java idea in play:** enum, switch and loops together. When it works, point at the lines in your mod that use today's idea and explain them.
