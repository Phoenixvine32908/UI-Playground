# Day 3 (Mon 14 Dec): Class design and beyond classes

**Chapters 6 and 7**

**Review question (answer from memory first):** Why does `sb` change but `s` does not?

## Steps
1. Read each chapter's summary and "Exam Essentials" first, so you know what to look for.
2. Skim what you already know. Slow down on anything that surprises you.
3. Do the review questions at the end of each chapter, closed book. Mark every miss in `mistakes.md`.
4. Do the puzzle below.

## Watch for
- Initialisation order: static once, then for each object instance blocks and fields, then the constructor; parent before child.
- Methods are overridden; static methods and fields are only hidden.
- An override cannot narrow access or throw broader checked exceptions.
- Interfaces: `default`, `static` and `private` methods have different rules.
- Records, enums, sealed classes (`permits`, and `final`, `sealed` or `non-sealed` children).
- Which nested class can use which variables?

## Predict the output
Save as `Main.java`. Write your prediction on paper **before** running it.

```java
import java.util.*;
import java.util.concurrent.*;
import java.util.stream.*;

public class Main {
    static class Parent {
        String name = "parent";
        static { System.out.print("A "); }
        { System.out.print("B "); }
        Parent() { System.out.print("C "); }
        String hello() { return "hi from parent"; }
        static String kind() { return "static parent"; }
    }
    static class Child extends Parent {
        String name = "child";
        static { System.out.print("D "); }
        { System.out.print("E "); }
        Child() { super(); System.out.print("F "); }
        @Override String hello() { return "hi from child"; }
        static String kind() { return "static child"; }
    }
    record Point(int x, int y) {}

    public static void main(String[] args) throws Exception {
        Parent p = new Child();
        System.out.println(p.name + " " + p.hello() + " " + p.kind());

        var r = new Point(1, 2);
        System.out.println(r);
        System.out.println(r.equals(new Point(1, 2)));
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
A D B C E F parent hi from child static parent
Point[x=1, y=2]
true
```
</details>

## Does it compile?
None of these do. Say why before opening the answer.

1. `record R(int a) { int b; }`
2. `final class A {} class B extends A {}`
3. `abstract class C { abstract void go() {} }`

<details><summary>Why</summary>

1. a record cannot declare extra instance fields
2. `A` is final
3. an abstract method has no body
</details>

**Done when:** you can explain every line of the puzzle output, and your misses are written down.

**Tonight's question for tomorrow:** Which parts of the first line of output happen only once, however many objects you make?
