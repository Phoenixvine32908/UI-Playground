# Week 1, day 3 (Mon 14 Dec): Constructors, initializers and fields

**Warm-up (5 min):** redo one miss from `mistakes.md`, and say yesterday's main rule out loud.

## Know
- A constructor has the class name and no return type. `void Chick()` is a method, not a constructor.
- Order: fields and instance initializer blocks in the order written, then the constructor.
- You cannot read a field above its declaration from an initializer.
- Read and write fields directly or through methods.

## Tasks
- [ ] Write `Egg` with a field, two initializer blocks and a constructor that each print and change the field. Predict the order.
- [ ] Move one block below the constructor. Does the output change?
- [ ] Add a `void Egg()` method. Call both and see which runs on `new`.

## Predict the output
Write your answer down before you run it. Save as `Main.java`.

```java
import java.util.*;
import java.time.*;
import java.time.temporal.*;

public class Main {
    static class Chick {
        String name = "Fluffy";
        { System.out.println(name); }
        Chick() { name = "Tiny"; System.out.println("constructor"); }
        void Chick() { name = "Not a constructor"; }
    }
    public static void main(String[] args) throws Exception {
        Chick c = new Chick();
        System.out.println(c.name);
        c.Chick();
        System.out.println(c.name);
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
Fluffy
constructor
Tiny
Not a constructor
```
</details>

## Why does each fail to compile?
Each is the body of `main`, on its own.

1. `class A { { x = y; } int x; int y; }`

<details><summary>Compiler's answer</summary>

1. illegal forward reference
</details>

**Done when:** every box is ticked and you can explain each output line.

## In Minecraft
- [ ] UI day 5: `EditBox`.

**Java idea in play:** constructors, initialization order, reading and writing fields. When it works, point at the lines in your mod that use today's idea and explain them.
