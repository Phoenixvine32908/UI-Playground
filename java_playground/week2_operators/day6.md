# Week 2, day 6 (Thu 24 Dec): The ternary operator

**Warm-up (5 min):** redo one miss from `mistakes.md`, and say yesterday's main rule out loud.

## Know
- `condition ? a : b`. Only one side is evaluated.
- It is right-associative, so chains read from left to right as else-if.
- Used as a value, both sides must fit the target type. Mixed boxed numbers are promoted.

## Tasks
- [ ] Write `sign(int)` and `grade(int)` with ternaries, then again with `if`.
- [ ] Add parentheses to a three-level ternary and check you got the grouping.
- [ ] Put `++` in both branches and predict which runs.

## Predict the output
Write your answer down before you run it. Save as `Main.java`.

```java
import java.util.*;
import java.time.*;
import java.time.temporal.*;

public class Main {
    public static void main(String[] args) throws Exception {
        int x = 1, y = 1;
        int z = x < 10 ? ++x : ++y;
        System.out.println(x + " " + y + " " + z);
        System.out.println(true ? (Object) 1 : 2.0);
        System.out.println(true ? 1 : 2.0);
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
2 1 2
1
1.0
```
</details>

## Why does each fail to compile?
Each is the body of `main`, on its own.

1. `int v = true ? "a" : 1;`
2. `true ? 1 : 2;`

<details><summary>Compiler's answer</summary>

1. incompatible types: bad type in conditional expression
2. not a statement
</details>

**Done when:** every box is ticked and you can explain each output line.

## In Minecraft
- [ ] A comparing item: right click two blocks and report nearer, farther or equal distance to you.

**Java idea in play:** the ternary operator. When it works, point at the lines in your mod that use today's idea and explain them.
