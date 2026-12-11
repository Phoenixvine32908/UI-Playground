# Day 4 (Tue 15 Dec): Lambdas, collections and generics

**Chapters 8 and 9**

**Review question (answer from memory first):** Which parts of the first line of output happen only once, however many objects you make?

## Steps
1. Read each chapter's summary and "Exam Essentials" first, so you know what to look for.
2. Skim what you already know. Slow down on anything that surprises you.
3. Do the review questions at the end of each chapter, closed book. Mark every miss in `mistakes.md`.
4. Do the puzzle below.

## Watch for
- Learn the functional interfaces cold: `Supplier`, `Consumer`, `BiConsumer`, `Predicate`, `Function`, `UnaryOperator`, `BinaryOperator` and their method names.
- Variables used in a lambda must be effectively final.
- `List.of` and `Arrays.asList` are not ordinary `ArrayList`s.
- `TreeSet` and `TreeMap` need comparable elements.
- `? extends` lets you read, `? super` lets you write.
- `compare` returns the sign that decides the order; check which side is first.

## Predict the output
Save as `Main.java`. Write your prediction on paper **before** running it.

```java
import java.util.*;
import java.util.concurrent.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        var list = new ArrayList<>(List.of(10, 20, 30));
        list.remove(1);
        list.remove(Integer.valueOf(10));
        System.out.println(list);

        var map = new TreeMap<String, Integer>();
        map.put("b", 1);
        map.merge("b", 5, Integer::sum);
        map.merge("a", 5, Integer::sum);
        map.computeIfPresent("a", (k, v) -> null);
        System.out.println(map);

        var words = new ArrayList<>(List.of("bb", "a", "ccc"));
        words.sort(Comparator.comparing(String::length).reversed());
        System.out.println(words);

        var queue = new ArrayDeque<Integer>();
        queue.push(1);
        queue.offer(2);
        queue.push(3);
        System.out.println(queue.poll() + " " + queue);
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
[30]
{b=6}
[ccc, bb, a]
3 [1, 2]
```
</details>

## Does it compile?
None of these do. Say why before opening the answer.

1. `List<Object> o = new ArrayList<String>();`
2. `int n = 0; Runnable r = () -> n++;`
3. `List<? extends Number> l = new ArrayList<Integer>(); l.add(1);`

<details><summary>Why</summary>

1. generic types are not covariant
2. `n` is not effectively final
3. you cannot add through `? extends`
</details>

**Done when:** you can explain every line of the puzzle output, and your misses are written down.

**Tonight's question for tomorrow:** `list.remove(1)` and `list.remove(Integer.valueOf(1))`: what is the difference?
