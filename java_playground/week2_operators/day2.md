# Week 2, day 2 (Sun 20 Dec): Unary operators

**Warm-up (5 min):** redo one miss from `mistakes.md`, and say yesterday's main rule out loud.

## Know
- `!` is for booleans only; `-`, `+` and `~` are for numbers.
- `~x` equals `-x - 1`.
- `x++` gives the old value, `++x` the new one.

## Tasks
- [ ] Write a table of `~x` for -3 to 3, predicted first.
- [ ] Trace `x = x++;` and a long mixed increment line on paper, one operand at a time.

## Predict the output
Write your answer down before you run it. Save as `Main.java`.

```java
import java.util.*;
import java.time.*;
import java.time.temporal.*;

public class Main {
    public static void main(String[] args) throws Exception {
        int x = 3;
        int y = ++x * 5 / x-- + --x;
        System.out.println(x + " " + y);
        int z = 5;
        z = z++;
        System.out.println(z + " " + ~z + " " + -z);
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
2 7
5 -6 -5
```
</details>

## Why does each fail to compile?
Each is the body of `main`, on its own.

1. `boolean b = !5;`
2. `int n = -true;`
3. `int m = 1; m++++;`

<details><summary>Compiler's answer</summary>

1. bad operand type int for unary operator '!'
2. bad operand type boolean for unary operator '-'
3. unexpected type
</details>

**Done when:** every box is ticked and you can explain each output line.

## In Minecraft
- [ ] A lamp block that toggles a `LIT` property on right click (`useWithoutItem`).

**Java idea in play:** `!` and a flipped boolean state. When it works, point at the lines in your mod that use today's idea and explain them.
