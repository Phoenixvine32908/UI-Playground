# Day 3 (Sat 12 Dec): `Column`

**Review question:** `Runnable` vs `Supplier`, in your own words.

## Idea
A column remembers where the next widget goes. You ask for a spot, it returns one and moves down.

```java
public class Column {

    private final int x;
    private final int gap;
    private int nextY;

    public Column(int x, int y, int gap) {
        this.x = x;
        this.nextY = y;
        this.gap = gap;
    }

    public int x() {
        return x;
    }

    /** Reserves a slot of this height and returns its top y. */
    public int next(int height) {
        // TODO: remember nextY, move nextY down by height + gap, return the remembered value
        return 0;
    }
}
```

Use in `init()`:
```java
Column col = new Column(left() + 8, top() + 24, 4);
buttons.add(new Button(col.x(), col.next(20), 60, 20, "+1", () -> count++));
```

## Tasks
1. Fill in `next`.
2. Use the column for all of `CounterScreen`'s buttons.
3. Add one more button. It should need no y math.

**Done when:** adding a button is one line with no y numbers.
