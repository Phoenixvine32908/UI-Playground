# Week 3, day 2 (Sun 27 Dec): Pattern matching with instanceof

**Warm-up (5 min):** redo one miss from `mistakes.md`, and say yesterday's main rule out loud.

## Know
- `o instanceof Integer n` tests and binds.
- Flow scoping: the name exists only where the compiler knows the test passed, including after an early `return`.
- In Java 17, testing against the same or a wider type than the declared one does not compile.

## Tasks
- [ ] Write `describe(Object)` handling `Integer`, `String`, `int[]` and `null`.
- [ ] Rewrite it with `if (!(o instanceof String s)) return;` and use `s` below.
- [ ] Combine a pattern with `&&`, then try `||`.

## Predict the output
Write your answer down before you run it. Save as `Main.java`.

```java
import java.util.*;
import java.time.*;
import java.time.temporal.*;

public class Main {
    static void print(Object o) {
        if (!(o instanceof String s)) {
            System.out.println("not a string: " + o);
            return;
        }
        System.out.println(s.length());
    }
    public static void main(String[] args) throws Exception {
        print(5);
        print("five");
        print(null);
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
not a string: 5
4
not a string: null
```
</details>

## Why does each fail to compile?
Each is the body of `main`, on its own.

1. `Object o = 1; if (o instanceof Integer i || i > 0) { }`
2. `Integer n = 1; if (n instanceof Integer m) { }`

<details><summary>Compiler's answer</summary>

1. cannot find symbol
2. expression type Integer is a subtype of pattern type Integer
</details>

**Done when:** every box is ticked and you can explain each output line.

## In Minecraft
- [ ] A scanner item that describes whatever you click: your ruby, a block item, a tool or an empty hand (`useOn`, `getItemInHand`).

**Java idea in play:** pattern matching with `instanceof`. When it works, point at the lines in your mod that use today's idea and explain them.
