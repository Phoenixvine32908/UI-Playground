# Week 2, day 3 (Mon 21 Dec): Arithmetic and numeric promotion

**Warm-up (5 min):** redo one miss from `mistakes.md`, and say yesterday's main rule out loud.

## Know
- The smaller type is promoted to the larger; an integer meeting a floating value becomes floating.
- `byte`, `short` and `char` become `int` in any binary arithmetic.
- The result has the promoted type.
- Integer division drops the remainder; `%` takes the sign of the left side.
- Integer division by zero throws; floating division gives `Infinity` or `NaN`.

## Tasks
- [ ] For eight pairs of types, write the result type, then check with `var r = a + b;` and an overload that prints the type.
- [ ] Print `%` and `/` for all four sign combinations of 7 and 3.
- [ ] Divide by `0` and `0.0`.

## Predict the output
Write your answer down before you run it. Save as `Main.java`.

```java
import java.util.*;
import java.time.*;
import java.time.temporal.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(7 / 2 + " " + 7 / 2.0 + " " + -7 % 3 + " " + 7 % -3);
        System.out.println(1.0 / 0 + " " + 0.0 / 0);
        System.out.println('a' + 1);
        short s = 10, t = 3;
        System.out.println(s * t);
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
3 3.5 -1 1
Infinity NaN
98
30
```
</details>

## Why does each fail to compile?
Each is the body of `main`, on its own.

1. `short s = 10, t = 3; short u = s * t;`
2. `long x = 1; int y = x + 1;`

<details><summary>Compiler's answer</summary>

1. incompatible types: possible lossy conversion from int to short
2. incompatible types: possible lossy conversion from long to int
</details>

**Done when:** every box is ticked and you can explain each output line.

## In Minecraft
- [ ] A tool that reports which chunk you are in and your position inside it. Do it with `/` and `%`, then with `>>` and `&`, at negative coordinates too.

**Java idea in play:** integer division and the sign of `%`. When it works, point at the lines in your mod that use today's idea and explain them.
