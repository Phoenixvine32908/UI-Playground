# Week 1, day 7 (Fri 18 Dec): Review and build: animal registry

**Warm-up (5 min):** redo one miss from `mistakes.md`, and say yesterday's main rule out loud.

## Know
- No new material. Today shows what stuck.

## Tasks
- [ ] Do all of the chapter 1 review questions, closed book. Log each miss in `mistakes.md`.
- [ ] Build `registry` with two packages: `model.Animal` (fields, a constructor, an initializer block that counts instances) and `app.Main`.
- [ ] Take names and ages from `args`, parse the ages, and print them with a text-block header.
- [ ] Compile with `javac -d` and package it as a runnable jar.

## Predict the output
Write your answer down before you run it. Save as `Main.java`.

```java
import java.util.*;
import java.time.*;
import java.time.temporal.*;

public class Main {
    public static void main(String[] args) throws Exception {
        int total = Integer.parseInt("40") + Integer.valueOf("2");
        System.out.println(total + "" + total);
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
4242
```
</details>

**Done when:** every box is ticked and you can explain each output line.

## In Minecraft
- [ ] Add a second item, a block with its block item, models and English names. Break one model on purpose and find the log line.

**Java idea in play:** text blocks: build one of the JSON files as a Java string and compare. When it works, point at the lines in your mod that use today's idea and explain them.
