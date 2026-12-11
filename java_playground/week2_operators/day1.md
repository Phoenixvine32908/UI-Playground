# Week 2, day 1 (Sat 19 Dec): Operator types and precedence

**Warm-up (5 min):** redo one miss from `mistakes.md`.

## Know
- Unary, binary and ternary.
- High to low: post-unary, pre-unary, other unary and casts, `* / %`, `+ -`, shifts, relational and `instanceof`, `== !=`, `&`, `^`, `|`, `&&`, `||`, ternary, assignment.
- Operands are evaluated left to right, whatever the precedence.

## Tasks
- [ ] Write the precedence table from memory, twice.
- [ ] Add parentheses to ten mixed expressions to show the order, then check by running them.

## Predict the output
Write your answer down before you run it. Save as `Main.java`.

```java
import java.util.*;
import java.time.*;
import java.time.temporal.*;

public class Main {
    public static void main(String[] args) throws Exception {
        int a = 2 + 3 * 4 % 5;
        int b = (2 + 3) * 4 / 3;
        boolean c = 3 < 4 == 5 > 6;
        System.out.println(a + " " + b + " " + c);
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
4 6 false
```
</details>

## Why does each fail to compile?
Each is the body of `main`, on its own.

1. `boolean b = 1 < 2 < 3;`

<details><summary>Compiler's answer</summary>

1. bad operand types for binary operator '<'
</details>

**Done when:** every box is ticked and you can explain each output line.

## In Minecraft
- [ ] A `calculator` item that prints the clicked block's `x`, `y`, `z` and three sums using them (`useOn`).

**Java idea in play:** precedence. When it works, point at the lines in your mod that use today's idea and explain them.
