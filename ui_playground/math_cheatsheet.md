# Math cheatsheet

## The chain
1. **Given:** `width`, `height` (the window, in GUI pixels). `x` grows right, `y` grows **down**.
2. **You choose:** `panelW`, `panelH`.
3. **Centre the panel:** `left = (width - panelW) / 2`, `top = (height - panelH) / 2`.
4. **Place inside it:** `x = left + 8`, `y = top + 30`.
5. **Hit test:** `mx >= x && mx < x + w && my >= y && my < y + h`.

Centring anything: `start + (outer - inner) / 2`.
Centred label: `x + (w - font.width(label)) / 2`, `y + (h - 8) / 2` (8 is about the text height).

## Fill
`g.fill(x1, y1, x2, y2, colour)`: x first, and the last two are the **opposite corner**, not a size.
So a box of size `w` x `h` is `g.fill(x, y, x + w, y + h, colour)`.

Colours are `0xAARRGGBB`. Include the alpha: `0xFFFF0000` is solid red.

## Drills (do from memory)
1. Centre a box of width `w` inside a parent at `px` with width `pw`.
2. Find the y of the 4th item in a column with item height `h` and gap `gap`.
3. Write the point-inside-rectangle test.
4. Total height of `n` items with gaps between them.

<details><summary>Answers</summary>

1. `px + (pw - w) / 2`
2. `startY + 3 * (h + gap)`
3. `mx >= x && mx < x + w && my >= y && my < y + h`
4. `n * h + (n - 1) * gap` (when `n >= 1`)
</details>

## Coming later
- Scrolling: `screenY = contentY - scroll`
- Pan and zoom: `screenX = worldX * zoom + panX`

Clicking means running these backwards.
