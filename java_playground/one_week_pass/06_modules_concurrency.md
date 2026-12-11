# Day 6 (Thu 17 Dec): Modules and concurrency

**Chapters 12 and 13**

**Review question (answer from memory first):** What order do `close`, `catch` and `finally` happen in?

## Steps
1. Read each chapter's summary and "Exam Essentials" first, so you know what to look for.
2. Skim what you already know. Slow down on anything that surprises you.
3. Do the review questions at the end of each chapter, closed book. Mark every miss in `mistakes.md`.
4. Do the puzzle below.

## Watch for
- `module-info.java`: `requires`, `requires transitive`, `exports`, `opens`, `provides ... with`, `uses`.
- Named, automatic and unnamed modules: who can read whom.
- Command lines: `javac`, `java`, `jar`, `jdeps`, `jlink`, `jmod`. Learn the option names.
- `Runnable` returns nothing; `Callable` returns a value and may throw.
- An executor that is not shut down keeps the program alive.
- `synchronized`, atomics, concurrent collections; deadlock, starvation, livelock, race conditions.
- Parallel streams: what stays ordered, and when a reduction is wrong.

## Predict the output
Save as `Main.java`. Write your prediction on paper **before** running it.

```java
import java.util.*;
import java.util.concurrent.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        var service = Executors.newFixedThreadPool(4);
        var counter = new java.util.concurrent.atomic.AtomicInteger();
        try {
            List<Callable<Integer>> jobs = new ArrayList<>();
            for (int i = 1; i <= 5; i++) {
                final int n = i;
                jobs.add(() -> { counter.incrementAndGet(); return n * n; });
            }
            int total = 0;
            for (Future<Integer> result : service.invokeAll(jobs)) total += result.get();
            System.out.println(total + " " + counter.get());
        } finally {
            service.shutdown();
        }
        System.out.println(service.isShutdown());

        System.out.println(List.of("w", "o", "l", "f").parallelStream().reduce("", String::concat));

        var safe = new CopyOnWriteArrayList<>(List.of(1, 2, 3));
        for (Integer i : safe) safe.add(i * 10);
        System.out.println(safe);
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
55 5
true
wolf
[1, 2, 3, 10, 20, 30]
```
</details>

## Does it compile?
None of these do. Say why before opening the answer.

1. `Callable<Void> c = () -> { };`
2. `new Thread(() -> 5).start();`

<details><summary>Why</summary>

1. a `Callable` must return a value
2. a `Runnable` cannot return one
</details>

**Done when:** you can explain every line of the puzzle output, and your misses are written down.

**Tonight's question for tomorrow:** Why is the loop over `safe` allowed to add to it, when an `ArrayList` would throw?
