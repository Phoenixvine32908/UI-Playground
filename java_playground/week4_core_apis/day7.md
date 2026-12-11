# Week 4, day 7 (Fri 08 Jan): Review and build: event log

**Warm-up (5 min):** redo one miss from `mistakes.md`, and say yesterday's main rule out loud.

## Know
- No new material.

## Tasks
- [ ] Do all chapter 4 review questions, closed book. Log each miss.
- [ ] Build an event log: an array that you grow yourself, each entry with a name and a `LocalDateTime`. Add, sort by time, search by name.
- [ ] Format the report with a `StringBuilder`, and show the `Duration` between the first and last entries.
- [ ] Reread `mistakes.md` for all four weeks and redo anything you still hesitate on.

## Predict the output
Write your answer down before you run it. Save as `Main.java`.

```java
import java.util.*;
import java.time.*;
import java.time.temporal.*;

public class Main {
    public static void main(String[] args) throws Exception {
        var sb = new StringBuilder();
        for (int i = 0; i < 3; i++) sb.append(i).append(',');
        sb.setLength(sb.length() - 1);
        System.out.println(sb + " " + String.valueOf(sb).split(",").length);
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
0,1,2 3
```
</details>

**Done when:** every box is ticked and you can explain each output line.

## In Minecraft
- [ ] An event log block entity: records who clicked and when, saves it, and lists it on your scrolling screen. Sending it to the client needs a payload; ask for help there.

**Java idea in play:** everything from the four weeks. When it works, point at the lines in your mod that use today's idea and explain them.
