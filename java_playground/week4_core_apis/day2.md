# Week 4, day 2 (Sun 03 Jan): StringBuilder

**Warm-up (5 min):** redo one miss from `mistakes.md`, and say yesterday's main rule out loud.

## Know
- Mutable, and most methods return the same object, so chains change it.
- `append`, `insert`, `delete`, `deleteCharAt`, `replace`, `reverse`.
- `delete` allows an end past the length; `deleteCharAt` does not allow a bad index.

## Tasks
- [ ] Build a sentence with only `insert`.
- [ ] Write a palindrome check with `reverse`.
- [ ] Use `replace` on a builder and on a string, and compare the parameters.

## Predict the output
Write your answer down before you run it. Save as `Main.java`.

```java
import java.util.*;
import java.time.*;
import java.time.temporal.*;

public class Main {
    public static void main(String[] args) throws Exception {
        var a = new StringBuilder("abc");
        var b = a.append("def");
        b.delete(1, 3).insert(1, "-").replace(0, 1, "Z");
        System.out.println(a + " " + (a == b) + " " + a.length());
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
Z-def true 5
```
</details>

## Why does each fail to compile?
Each is the body of `main`, on its own.

1. `StringBuilder b = "abc";`

<details><summary>Compiler's answer</summary>

1. incompatible types: String cannot be converted to StringBuilder
</details>

**Done when:** every box is ticked and you can explain each output line.

## In Minecraft
- [ ] A tooltip on your ruby assembled from parts (`appendHoverText`).

**Java idea in play:** `StringBuilder`. When it works, point at the lines in your mod that use today's idea and explain them.
