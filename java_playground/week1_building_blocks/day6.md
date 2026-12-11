# Week 1, day 6 (Thu 17 Dec): Scope and destroying objects

**Warm-up (5 min):** redo one miss from `mistakes.md`, and say yesterday's main rule out loud.

## Know
- Local scope ends at the closing brace of the block. Instance variables live with the object, class variables with the program.
- An object is eligible for garbage collection once nothing reachable refers to it.
- `System.gc()` is only a request.

## Tasks
- [ ] Write a method with three nested blocks and mark on paper where each variable dies.
- [ ] Draw three references and two objects over six lines of code. Mark the line where each object becomes eligible.
- [ ] Do the chapter's review questions on scope and eligibility.

## Predict the output
Write your answer down before you run it. Save as `Main.java`.

```java
import java.util.*;
import java.time.*;
import java.time.temporal.*;

public class Main {
    public static void main(String[] args) throws Exception {
        String one = new String("a");
        String two = new String("b");
        String three = one;
        one = null;
        System.out.println(three);
        three = two;
        System.out.println(three + " " + one);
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
a
b null
```
</details>

## Why does each fail to compile?
Each is the body of `main`, on its own.

1. `{ int inner = 1; } inner++;`
2. `int q = 1; { int q = 2; }`

<details><summary>Compiler's answer</summary>

1. cannot find symbol
2. variable q is already defined in method main(String[])
</details>

**Done when:** every box is ticked and you can explain each output line.

## In Minecraft
- [ ] New ground: register a `ruby` item with `DeferredRegister.createItems` and put it in a creative tab with `BuildCreativeModeTabContentsEvent`.

**Java idea in play:** `static final` class variables, and when static initialization happens. When it works, point at the lines in your mod that use today's idea and explain them.
