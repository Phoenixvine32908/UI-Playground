# Day 4 (Sun 13 Dec): `Row`, and sizing panels from contents

**Review question:** rewrite `Column.next` on paper.

## Tasks
1. Write `Row`: the same as `Column`, but it moves **right** by `width + gap`. Put +1 and -1 side by side.
2. Give `Column` a `bottom()` method and set the panel height from it instead of guessing.

## The problem you will hit
`top()` depends on `panelH`. If you set `panelH` after placing the buttons, they are off-centre.

The fix is **measure first, then place**. Try it before reading on.

<details><summary>Hint</summary>

Work out the total height from the number of rows before creating anything:
`panelH = padding + title + rows * h + (rows - 1) * gap + padding`.
Then compute `top()` and place the widgets.
</details>

**Done when:** adding or removing a row resizes the panel and keeps it centred, with no hand-typed height.
