# Day 5: Depth and the sky

**Goal:** Find out which pixels are sky, and turn a pixel into a direction in the world.

## Docs (open these first, 10 minutes)
- Iris uniforms overview, the matrices subsection: https://shaders.properties/current/reference/uniforms/overview/

## Read
- `depthtex0`: 1.0 means nothing was drawn there (sky), less than 1.0 is terrain or entities.
- `rayFromUv` in the pack: unproject the pixel with `gbufferProjectionInverse` then rotate with `gbufferModelViewInverse`.
- Why the sky is a direction, not a position.

## Do
1. Show depth as grayscale. It looks almost all white. Explain why (depth is not linear).
2. Paint only the sky pixels (depth >= 1.0) a flat colour.
3. Make a vertical gradient sky using the ray direction's `y`, only in the normal world.
4. Add a sun disc in a fixed direction using `dot(rayDir, sunDir)` and `smoothstep`.

## You're done when
Terrain is untouched, sky shows your gradient and a sun that stays fixed in the world when you turn.

## Stretch
Make the sun direction a uniform driven by the in-game time.

## Notes
(write what surprised you)
