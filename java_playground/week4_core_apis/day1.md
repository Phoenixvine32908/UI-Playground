# Week 4, day 1 (Sat 02 Jan): Strings and the important methods

**Warm-up (5 min):** redo one miss from `mistakes.md`.

## Know
- Strings are immutable: every method returns a new one.
- `+` runs left to right: numbers add until the first string appears.
- Know `charAt`, `indexOf`, `substring`, `replace`, `strip` vs `trim`, `isEmpty` vs `isBlank`, `indent`, `stripIndent`, `translateEscapes`, `formatted`.
- `indent` adds a line break at the end.

## Tasks
- [ ] Write one line for each method above and predict it first.
- [ ] Find the arguments that make `substring` and `charAt` throw.
- [ ] Chain five calls and write the value after each step.

## Predict the output
Write your answer down before you run it. Save as `Main.java`.

```java
import java.util.*;
import java.time.*;
import java.time.temporal.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(1 + 2 + "c" + 3 + 4);
        System.out.println("animals".indexOf('a', 1) + " " + "animals".substring(3, 3).isEmpty());
        String s = "  Ant ".strip().toUpperCase().replace("A", "an");
        System.out.println("[" + s + "] " + s.charAt(2));
        System.out.println("x".indent(2).length());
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
3c34
4 true
[anNT] N
4
```
</details>

## Why does each fail to compile?
Each is the body of `main`, on its own.

1. `String s = "a"; int n = s.length;`

<details><summary>Compiler's answer</summary>

1. cannot find symbol
</details>

**Done when:** every box is ticked and you can explain each output line.

## In Minecraft
- [ ] A `/greet <name>` command (`RegisterCommandsEvent`) that cleans up the name before using it.

**Java idea in play:** `String` methods and chaining. When it works, point at the lines in your mod that use today's idea and explain them.
