# Week 2, day 4 (Tue 22 Dec): Assignment, casting and compound operators

**Warm-up (5 min):** redo one miss from `mistakes.md`, and say yesterday's main rule out loud.

## Know
- Widening is automatic; narrowing needs a cast.
- A cast binds tighter than arithmetic: cast the whole expression with parentheses.
- Overflow wraps around silently.
- `x += y` includes a cast to the type of `x`.
- An assignment is an expression and has the assigned value.

## Tasks
- [ ] Add 1 to `Integer.MAX_VALUE` and to `Byte.MAX_VALUE` through `+=`.
- [ ] Cast 130, 200 and -130 to `byte`; predict each.
- [ ] Write `int a = b = c = 5;` style chains and see which compile.

## Predict the output
Write your answer down before you run it. Save as `Main.java`.

```java
import java.util.*;
import java.time.*;
import java.time.temporal.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println((byte) 130);
        System.out.println(Integer.MAX_VALUE + 1);
        int i = (int) 9.99;
        long big = 5;
        i *= big + 0.5;
        System.out.println(i);
        boolean flag = false;
        if (flag = true) System.out.println("ran " + flag);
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
-126
-2147483648
49
ran true
```
</details>

## Why does each fail to compile?
Each is the body of `main`, on its own.

1. `int n = 1.0;`
2. `float f = 1.0;`
3. `short s = 40000;`
4. `int a = 1; a = (short) 2 * 3L;`

<details><summary>Compiler's answer</summary>

1. incompatible types: possible lossy conversion from double to int
2. incompatible types: possible lossy conversion from double to float
3. incompatible types: possible lossy conversion from int to short
4. incompatible types: possible lossy conversion from long to int
</details>

**Done when:** every box is ticked and you can explain each output line.

## In Minecraft
- [ ] On your screen, build ARGB colours from four sliders or buttons using shifts and `|`, then unpack them again.

**Java idea in play:** casting, masks and compound assignment. When it works, point at the lines in your mod that use today's idea and explain them.
