# Week 1, day 4 (Tue 15 Dec): Primitives, references, wrappers, text blocks

**Warm-up (5 min):** redo one miss from `mistakes.md`, and say yesterday's main rule out loud.

## Know
- Eight primitives. Know sizes and default values. `char` is unsigned.
- Underscores are allowed between digits only. Prefixes: `0` octal, `0x` hex, `0b` binary.
- A reference can be `null`; a primitive cannot.
- Wrappers: `parseInt` returns a primitive, `valueOf` a wrapper.
- Text blocks: the opening `"""` must be followed by a line break; the leftmost line (or closing delimiter) sets the indentation. `\` joins lines, `\s` keeps a space.

## Tasks
- [ ] Print `MIN_VALUE` and `MAX_VALUE` of every numeric wrapper.
- [ ] Print the same JSON snippet from a normal string and from a text block, until `equals` is `true`.
- [ ] Move the closing `"""` left and right and watch the output.
- [ ] Parse `"12"`, `"12.5"` and `"twelve"` with `Integer.parseInt` and record what happens.

## Predict the output
Write your answer down before you run it. Save as `Main.java`.

```java
import java.util.*;
import java.time.*;
import java.time.temporal.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(0b101 + " " + 017 + " " + 0x1F + " " + 1_0_0);
        String block = """
            a "quoted" word
              indented \
            joined
            """;
        System.out.print(block);
        System.out.println(Integer.valueOf("7") + 1);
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
5 15 31 100
a "quoted" word
  indented joined
8
```
</details>

## Why does each fail to compile?
Each is the body of `main`, on its own.

1. `int a = 1_000_.0;`
2. `int n = null;`
3. `float f = 2.5;`
4. `String t = """one line""";`

<details><summary>Compiler's answer</summary>

1. illegal underscore
2. incompatible types: <null> cannot be converted to int
3. incompatible types: possible lossy conversion from double to float
4. illegal text block open delimiter sequence, missing line terminator
</details>

**Done when:** every box is ticked and you can explain each output line.

## In Minecraft
- [ ] UI day 6: the scrolling list.

**Java idea in play:** primitives against references, and `(int)` positions. When it works, point at the lines in your mod that use today's idea and explain them.
