# Week 1, day 5 (Wed 16 Dec): Variables and var

**Warm-up (5 min):** redo one miss from `mistakes.md`, and say yesterday's main rule out loud.

## Know
- Local variables have no default value and must be assigned on every path before use.
- Class variables are `static`; instance variables are not. Both get defaults.
- `var`: local only, initialized in the same statement, one per statement, no bare `null`.
- Identifiers may use letters, digits, `$` and `_`; they cannot start with a digit or be a lone `_`.

## Tasks
- [ ] Declare one of each: class, instance, local, constructor parameter, method parameter. Print every default you can.
- [ ] Make a local variable assigned in only one branch of an `if`. Read the error, then fix it two ways.
- [ ] List ten identifiers, guess which are legal, then compile them.

## Predict the output
Write your answer down before you run it. Save as `Main.java`.

```java
import java.util.*;
import java.time.*;
import java.time.temporal.*;

public class Main {
    public static void main(String[] args) throws Exception {
        var count = 10;
        count = 'a';
        System.out.println(count);
        var var = "legal";
        System.out.println(var);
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
97
legal
```
</details>

## Why does each fail to compile?
Each is the body of `main`, on its own.

1. `int x; System.out.println(x);`
2. `var a = 1, b = 2;`
3. `var z; z = 1;`
4. `int 2fast = 0;`
5. `int _ = 1;`

<details><summary>Compiler's answer</summary>

1. variable x might not have been initialized
2. 'var' is not allowed in a compound declaration
3. cannot infer type for local variable z
4. not a statement
5. as of release 9, '_' is a keyword, and may not be used as an identifier
</details>

**Done when:** every box is ticked and you can explain each output line.

## In Minecraft
- [ ] UI day 7: the to-do list screen.

**Java idea in play:** variable scope: which values are fields and which are locals, and why. When it works, point at the lines in your mod that use today's idea and explain them.
