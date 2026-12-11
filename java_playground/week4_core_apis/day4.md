# Week 4, day 4 (Tue 05 Jan): Arrays, sorting, searching, comparing, varargs

**Warm-up (5 min):** redo one miss from `mistakes.md`, and say yesterday's main rule out loud.

## Know
- Arrays have a fixed length and a `length` field.
- `Arrays.sort` on strings puts digits before uppercase before lowercase.
- `binarySearch` needs sorted input; a miss returns `-(insertion point) - 1`.
- `Arrays.equals`, `compare` and `mismatch` look at contents; `==` and `equals` on an array do not.
- Varargs is an array, and must be the last parameter.

## Tasks
- [ ] Sort `{"10", "9", "Ab", "aa"}` and explain the order.
- [ ] Search for present and absent values and predict the negative results.
- [ ] Build 2D and jagged arrays and print them with nested loops.
- [ ] Call a varargs method with zero, two and an array argument.

## Predict the output
Write your answer down before you run it. Save as `Main.java`.

```java
import java.util.*;
import java.time.*;
import java.time.temporal.*;

public class Main {
    public static void main(String[] args) throws Exception {
        String[] s = {"10", "9", "Ab", "aa"};
        Arrays.sort(s);
        System.out.println(Arrays.toString(s));
        int[] n = {2, 4, 6, 8};
        System.out.println(Arrays.binarySearch(n, 6) + " " + Arrays.binarySearch(n, 5) + " " + Arrays.binarySearch(n, 9));
        System.out.println(Arrays.compare(new int[] {1}, new int[] {1, 2}) < 0);
        System.out.println(Arrays.mismatch(n, new int[] {2, 4, 7}));
        int[][] jag = new int[3][];
        System.out.println(jag.length + " " + jag[0]);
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
[10, 9, Ab, aa]
2 -3 -5
true
2
3 null
```
</details>

## Why does each fail to compile?
Each is the body of `main`, on its own.

1. `int[] a = new int[];`
2. `int[][] g = new int[][3];`

<details><summary>Compiler's answer</summary>

1. array dimension missing
2. ']' expected
</details>

**Done when:** every box is ticked and you can explain each output line.

## In Minecraft
- [ ] `/top`: keep scores in an array, sort them and show the best three.

**Java idea in play:** arrays, sorting and searching. When it works, point at the lines in your mod that use today's idea and explain them.
