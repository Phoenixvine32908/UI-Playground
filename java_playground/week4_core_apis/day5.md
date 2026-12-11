# Week 4, day 5 (Wed 06 Jan): The Math class

**Warm-up (5 min):** redo one miss from `mistakes.md`, and say yesterday's main rule out loud.

## Know
- `round` gives `long` for a `double` and `int` for a `float`.
- `ceil`, `floor` and `pow` return `double`.
- `Math.random()` is at least 0 and below 1.

## Tasks
- [ ] Roll two dice 1000 times and count each total.
- [ ] Predict `round`, `ceil` and `floor` for 2.5, -2.5, 2.4 and -2.4.

## Predict the output
Write your answer down before you run it. Save as `Main.java`.

```java
import java.util.*;
import java.time.*;
import java.time.temporal.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(Math.round(3.5) + " " + Math.round(-3.5));
        System.out.println(Math.ceil(-3.1) + " " + Math.floor(-3.1));
        System.out.println(Math.pow(5, 2) + " " + Math.max(-1, -9) + " " + Math.min(2L, 3));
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
4 -3
-3.0 -4.0
25.0 -1 2
```
</details>

## Why does each fail to compile?
Each is the body of `main`, on its own.

1. `int r = Math.round(2.5);`
2. `int p = Math.pow(2, 3);`

<details><summary>Compiler's answer</summary>

1. incompatible types: possible lossy conversion from long to int
2. incompatible types: possible lossy conversion from double to int
</details>

**Done when:** every box is ticked and you can explain each output line.

## In Minecraft
- [ ] A lucky block with weighted random drops. Roll it 1000 times with a command and print the counts.

**Java idea in play:** `Math` and rounding percentages. When it works, point at the lines in your mod that use today's idea and explain them.
