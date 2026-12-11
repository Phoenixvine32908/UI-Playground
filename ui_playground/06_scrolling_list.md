# Day 6 (Tue 15 Dec): scrolling and clipping

**Review question:** which object owns a widget's position, and why?

This is the hardest day. Two days is fine.

## Idea
- Items live in "content space". On screen: `itemY = viewTop + i * rowH - scroll`.
- `maxScroll = Math.max(0, count * rowH - viewH)`.
- Clip drawing to the view with `g.enableScissor(x1, y1, x2, y2)` ... `g.disableScissor()`.

The scroll method depends on the Minecraft version:
```java
// 1.21.x
public boolean mouseScrolled(double mouseX, double mouseY, double scrollX, double scrollY)
// 1.20.1
public boolean mouseScrolled(double mouseX, double mouseY, double delta)
```

Clamp: `scroll = Mth.clamp(scroll - (int) (scrollAmount * 10), 0, maxScroll);`

## Tasks
1. Draw 30 numbered rows in a panel that fits about 6.
2. Scroll them with the wheel, clamped at both ends.
3. Clicking a row highlights it. A click outside the view must not hit a hidden row.

<details><summary>Hint for task 3</summary>

First check the mouse is inside the view. Then `index = (int) ((mouseY - viewTop + scroll) / rowH)`, and check `index < count`.
</details>

**Done when:** 30 items scroll, stay clipped, and the right one highlights after scrolling.
