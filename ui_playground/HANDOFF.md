# Handoff: UI tutoring for Minecraft screens

Read this, then the numbered day files, before helping.

## Who and what
- I am learning Minecraft client UI in Java, in a small practice mod: package `net.example.uiplayground`, main class `PlaygroundScreen`.
- End goal: a UI styled like the quest editor / overview screen of the Chronicles quest mod.
- I mod Minecraft 1.21.1 (NeoForge) and 1.20.1 (Forge). Check which one the practice project uses before giving version-specific code (`mouseScrolled` differs).

## How I like to learn
- One step at a time. Don't run ahead.
- Give me a skeleton with TODOs and let me try; give the answer when I get stuck.
- Explain new Java concepts (for example `Runnable`) when they appear.
- I care about keeping the positioning math in my head, not just using helpers.
- A short review from memory at the start of each day.

## Where I am (as of 9 Dec 2026)
Done:
- Centred panel with a bevel (`panel`, `bevel`).
- Positioning math: `left()`, `top()`, hit testing, centred text.
- Hover, click, click counter, on/off toggle.
- Learned `Runnable` and `Supplier`, and wrote a `Button` class.

In progress:
- `PlaygroundScreen` still drew and clicked the old hand-written buttons, and added a `Button` inside `render` every frame. The fix is the three methods in `01_objects_and_buttons.md`. Not yet confirmed as applied.

Next:
- Day files 02 to 07, then dragging, then a pannable canvas with nodes.

## Moving laptops
These notes are not the code. Copy the practice project folder too (or push it to a git repository), including `PlaygroundScreen.java` and `Button.java`. The new machine needs a JDK matching the Minecraft version (17 for 1.20.1, 21 for 1.21.1).

## First message to send the new assistant
> Read HANDOFF.md and the files next to it in my ui_playground folder, then quiz me on where I am before we continue.
