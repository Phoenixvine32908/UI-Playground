# Week 4, day 6 (Thu 07 Jan): Dates, times, periods, durations, instants, DST

**Warm-up (5 min):** redo one miss from `mistakes.md`, and say yesterday's main rule out loud.

## Know
- `LocalDate`, `LocalTime`, `LocalDateTime`, `ZonedDateTime`: made with `of`, never `new`. All are immutable.
- `Period` is years, months and days; `Duration` is time-based. Using the wrong one on a type throws.
- `of...` methods are static: chaining them keeps only the last.
- An `Instant` is a point on the timeline with no zone of its own.
- Daylight saving: an hour is skipped in spring and repeated in autumn.

## Tasks
- [ ] Print your age as a `Period` and the days until your next birthday with `ChronoUnit`.
- [ ] Add one hour at a time across 13 March 2022 and 6 November 2022 in `America/New_York`; print the offsets.
- [ ] Convert a `ZonedDateTime` to an `Instant` and compare two zones for the same moment.

## Predict the output
Write your answer down before you run it. Save as `Main.java`.

```java
import java.util.*;
import java.time.*;
import java.time.temporal.*;

public class Main {
    public static void main(String[] args) throws Exception {
        var date = LocalDate.of(2022, 1, 31);
        date.plusDays(1);
        System.out.println(date + " " + date.plusMonths(1));
        System.out.println(Period.ofYears(1).ofWeeks(1) + " " + Duration.ofDays(1));
        var z = ZonedDateTime.of(2022, 3, 13, 1, 30, 0, 0, ZoneId.of("America/New_York"));
        System.out.println(z.plusHours(1).toLocalTime() + " " + z.plusHours(1).getOffset());
        try { date.plus(Duration.ofHours(1)); }
        catch (UnsupportedTemporalTypeException e) { System.out.println("no hours on a date"); }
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
2022-01-31 2022-02-28
P7D PT24H
03:30 -04:00
no hours on a date
```
</details>

## Why does each fail to compile?
Each is the body of `main`, on its own.

1. `var d = new LocalDate(2022, 1, 1);`

<details><summary>Compiler's answer</summary>

1. LocalDate(int,int,int) has private access in LocalDate
</details>

**Done when:** every box is ticked and you can explain each output line.

## In Minecraft
- [ ] A clock block: show the in-game day and time from `getDayTime`, and the real time you placed it.

**Java idea in play:** `Duration`, `Instant` and why game time is different. When it works, point at the lines in your mod that use today's idea and explain them.
