# Week 3, day 3 (Mon 28 Dec): switch statements and expressions

**Warm-up (5 min):** redo one miss from `mistakes.md`, and say yesterday's main rule out loud.

## Know
- Allowed types: `byte`, `short`, `char`, `int` and their wrappers, `String`, enums, and `var` that resolves to one.
- Case labels must be compile-time constants. One `case` may list several, separated by commas.
- Old form falls through without `break`; arrow form does not.
- A switch expression needs `yield` in blocks, a value for every input, and a closing `;`.

## Tasks
- [ ] Write a day-of-week switch four ways: old, old with fall-through, arrow statement, expression.
- [ ] Make an enum switch expression with no `default`, then add an enum constant and read the error.

## Predict the output
Write your answer down before you run it. Save as `Main.java`.

```java
import java.util.*;
import java.time.*;
import java.time.temporal.*;

public class Main {
    public static void main(String[] args) throws Exception {
        int day = 5;
        switch (day) {
            default: System.out.print("weekday ");
            case 0: System.out.print("sunday ");
            case 6: System.out.print("saturday "); break;
        }
        System.out.println();
        String s = switch (day) {
            case 1, 2, 3, 4, 5 -> { yield "work"; }
            default -> "rest";
        };
        System.out.println(s);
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
weekday sunday saturday 
work
```
</details>

## Why does each fail to compile?
Each is the body of `main`, on its own.

1. `long l = 1; switch (l) { }`
2. `int k = 1, x = 1; switch (x) { case k -> { } }`
3. `int x = 1; int y = switch (x) { case 1 -> 2; };`

<details><summary>Compiler's answer</summary>

1. patterns in switch statements are a preview feature and are disabled by default. (javac's odd wording; the point is that you cannot switch on a `long`)
2. constant expression required
3. the switch expression does not cover all possible input values
</details>

**Done when:** every box is ticked and you can explain each output line.

## In Minecraft
- [ ] A direction block that does something different per clicked face.

**Java idea in play:** a `switch` expression on the `Direction` enum. When it works, point at the lines in your mod that use today's idea and explain them.
