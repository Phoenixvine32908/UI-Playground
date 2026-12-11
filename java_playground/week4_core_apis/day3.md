# Week 4, day 3 (Mon 04 Jan): Equality and the string pool

**Warm-up (5 min):** redo one miss from `mistakes.md`, and say yesterday's main rule out loud.

## Know
- `==` is about the same object; `equals` is about content, where the class defines it.
- `StringBuilder` does not override `equals`.
- Literals and compile-time constants are pooled; strings built at run time are not, until `intern()`.

## Tasks
- [ ] Write eight string comparisons and predict each `==`.
- [ ] Make a class with no `equals`, compare two, then add `equals`.

## Predict the output
Write your answer down before you run it. Save as `Main.java`.

```java
import java.util.*;
import java.time.*;
import java.time.temporal.*;

public class Main {
    public static void main(String[] args) throws Exception {
        String a = "hello world";
        String b = "hello " + "world";
        String c = "hello ";
        c += "world";
        System.out.println((a == b) + " " + (a == c) + " " + (a == c.intern()) + " " + a.equals(c));
        System.out.println(new StringBuilder("x").equals(new StringBuilder("x")));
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
true false true true
false
```
</details>

## Why does each fail to compile?
Each is the body of `main`, on its own.

1. `boolean b = "a" == new StringBuilder("a");`

<details><summary>Compiler's answer</summary>

1. incomparable types: String and StringBuilder
</details>

**Done when:** every box is ticked and you can explain each output line.

## In Minecraft
- [ ] `/password <word>`: compare typed text with a stored word. Try `==` first and see what happens.

**Java idea in play:** `equals` against `==`. When it works, point at the lines in your mod that use today's idea and explain them.
