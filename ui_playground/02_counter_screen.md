# Day 2 (Fri 11 Dec): a screen from scratch

**Review question:** `init`, `render`, `mouseClicked`: what belongs in each?

Make `CounterScreen` without looking at `PlaygroundScreen`.

## Requirements
- A centred panel with a bevel and a title.
- A number that starts at 0.
- Buttons: **+1**, **-1**, **Reset**.
- A toggle reading **Locked** / **Unlocked**. While locked, the number cannot change.
- The number never goes below 0.
- The number turns red at 10 or more.

Reuse `Button`. Move `bevel` and `panel` into a `Draw` class with `static` methods so both screens share them.

## Answer these when it runs
1. Why are buttons created in `init` and not in `render`?
2. Why does the toggle's label use `() ->` instead of a plain string?
3. What does returning `true` from `mouseClicked` do?

If stuck, try for a few minutes, then ask about that one part. Looking up a method name is fine. Knowing what goes where is the practice.
