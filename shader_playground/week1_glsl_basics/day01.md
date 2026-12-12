# Day 1: What a fragment shader is

**Goal:** Understand that the shader runs once per pixel and returns one colour, and edit one by hand.

## Docs (open these first, 10 minutes)
- The Book of Shaders, start page and first chapters: https://thebookofshaders.com/
- Iris docs home, skim the nav only: https://shaders.properties/

## Read
- `final.fsh` top to bottom, only `main()`. Ignore the sky functions for now.
- What `texCoord` is: 0 to 1 across the screen, (0,0) bottom left.
- What `colortex0` is: the finished picture so far, read with `texture(colortex0, texCoord)`.

## Do
1. Work in the sandbox copy, not the repo copy (see README). Reload with R after every edit.
2. Make the whole screen red by replacing the final colour.
3. Invert the picture: `1.0 - color`.
4. Turn it grayscale: average, then try weighting r, g, b as 0.2126, 0.7152, 0.0722 and compare.
5. Show only the left half of the screen in grayscale using `texCoord.x < 0.5`.

## You're done when
Left half grayscale, right half normal. You can say in one sentence why the code runs 2 million times per frame.

## Stretch
Make the split line move with `frameTimeCounter`.

## Notes
(write what surprised you)
