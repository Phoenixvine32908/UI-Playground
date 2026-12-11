# Week 2, day 5 (Wed 23 Dec): Comparing: equality, relational, logical, conditional

**Warm-up (5 min):** redo one miss from `mistakes.md`, and say yesterday's main rule out loud.

## Know
- `==` compares values for primitives and references for objects.
- `null instanceof X` is `false`. Unrelated classes do not compile.
- `&`, `|`, `^` always evaluate both sides; `&&` and `||` may skip the right side.

## Tasks
- [ ] Print the truth tables of `&`, `|` and `^` with loops.
- [ ] Show a `NullPointerException` with `&` that disappears with `&&`.
- [ ] Count side effects: put a method that prints on both sides of each logical operator.

## Predict the output
Write your answer down before you run it. Save as `Main.java`.

```java
import java.util.*;
import java.time.*;
import java.time.temporal.*;

public class Main {
    public static void main(String[] args) throws Exception {
        int n = 0;
        boolean a = false && ++n > 0;
        boolean b = false & ++n > 0;
        boolean c = true || ++n > 0;
        System.out.println(n + " " + a + b + c);
        Object o = null;
        System.out.println(o instanceof String);
        System.out.println(5 == 5.0);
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
1 falsefalsetrue
false
true
```
</details>

## Why does each fail to compile?
Each is the body of `main`, on its own.

1. `boolean b = 1 == true;`
2. `String s = "a"; boolean b = s == 1;`
3. `Integer i = 1; boolean b = i instanceof String;`

<details><summary>Compiler's answer</summary>

1. incomparable types: int and boolean
2. bad operand types for binary operator '=='
3. incompatible types: Integer cannot be converted to String
</details>

**Done when:** every box is ticked and you can explain each output line.

## In Minecraft
- [ ] A block that only works for a survival player, holding your ruby, during the day. Print which condition failed.

**Java idea in play:** `&&`, `||` and short-circuiting. When it works, point at the lines in your mod that use today's idea and explain them.
