# Week 1, day 1 (Sat 12 Dec): Class structure and main

**Warm-up (5 min):** redo one miss from `mistakes.md`.

## Know
- A file can hold several top-level types, but at most one `public` one, and the file takes its name.
- Members of a class: fields and methods. Comments: `//`, `/* */`, `/** */`.
- `main` is `public static void main(String[] args)`. `String args[]`, `String... args` and a `final` parameter are also fine.
- `javac Zoo.java` makes `Zoo.class`; `java Zoo a b` runs it. `java Zoo.java a b` compiles and runs a single file.

## Tasks
- [ ] Write `Zoo.java` that prints its first two arguments. Run it with two arguments, with one, and with none. Note the exception.
- [ ] Run it with `"San Diego" Zoo` and predict `args[0]` first.
- [ ] Write four versions of the `main` signature that run, and three that compile but will not launch.

## Predict the output
Write your answer down before you run it. Save as `Main.java`.

```java
import java.util.*;
import java.time.*;
import java.time.temporal.*;

public class Main {
    static int count(String... args) { return args.length; }
    public static void main(String[] args) throws Exception {
        String[] words = {"one", "two"};
        System.out.println(words.length);
        System.out.println(count("a", "b c"));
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
2
2
```
</details>

## Why does each fail to compile?
Each is the body of `main`, on its own.

1. `int main = 1; int main = 2;`
2. `static void helper() { }`

<details><summary>Compiler's answer</summary>

1. variable main is already defined in method main(String[])
2. illegal start of expression
</details>

**Done when:** every box is ticked and you can explain each output line.

## In Minecraft
- [ ] UI day 3: the `Column` layout (`../ui_playground/03_column.md`).

**Java idea in play:** a class with fields, a constructor and methods. When it works, point at the lines in your mod that use today's idea and explain them.
