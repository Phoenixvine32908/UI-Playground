# Week 1, day 2 (Sun 13 Dec): Packages, imports and wildcards

**Warm-up (5 min):** redo one miss from `mistakes.md`, and say yesterday's main rule out loud.

## Know
- The `package` line comes first, then imports, then the type.
- `java.lang` is imported for you.
- A wildcard imports the types in one package, not its subpackages, and costs nothing at run time.
- A named import beats a wildcard. Two wildcards that both supply a name fail only if you use the name.
- The puzzle file imports `java.util.*`, `java.time.*` and `java.time.temporal.*`: keep that in mind below.

## Tasks
- [ ] Make `packagea/ClassA.java` and `packageb/ClassB.java`, where B uses A. Compile with `javac -d out ...` and run with `java -cp out packageb.ClassB`.
- [ ] Do it again from inside a `jar` (`jar -cvf app.jar -C out .`).
- [ ] Use `Date` with `import java.util.*; import java.sql.*;`. Fix the error two ways.

## Predict the output
Write your answer down before you run it. Save as `Main.java`.

```java
import java.util.*;
import java.time.*;
import java.time.temporal.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(Math.max(3, 9));
        System.out.println(new java.util.ArrayList<String>().size());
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
9
0
```
</details>

## Why does each fail to compile?
Each is the body of `main`, on its own.

1. `Pattern p = null;`
2. `Path q = null;`

<details><summary>Compiler's answer</summary>

1. cannot find symbol
2. cannot find symbol
</details>

**Done when:** every box is ticked and you can explain each output line.

## In Minecraft
- [ ] UI day 4: `Row` and self-sizing panels. Put the layout classes in their own package.

**Java idea in play:** packages and imports. When it works, point at the lines in your mod that use today's idea and explain them.
