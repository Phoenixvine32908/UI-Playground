# Day 2: The math toolbox

**Goal:** Get comfortable with the handful of functions every shader is built from.

## Docs (open these first, 10 minutes)
- OpenGL 4 reference pages, open the function index and look up mix, smoothstep, step, clamp, fract: https://registry.khronos.org/OpenGL-Refpages/gl4/

## Read
- `mix`, `step`, `smoothstep`, `clamp`, `fract`, `length`, `abs`. One line each, in the GLSL reference.
- Look at how your own `sculkSky` uses `smoothstep` and `pow`. Don't try to follow all of it.

## Do
1. Draw a circle in the middle of the screen with `length(uv - 0.5)` and `step`.
2. Fix the aspect ratio so it is round (`viewWidth / viewHeight`). Notice it was an oval first.
3. Soften its edge with `smoothstep` instead of `step`.
4. Draw a vignette: darken toward the edges using distance from the centre.
5. Draw 8 vertical stripes with `fract(texCoord.x * 8.0)`.

## You're done when
A round soft circle and a vignette. You can explain what `smoothstep(a, b, x)` returns at x < a, between, and x > b.

## Stretch
A ring instead of a disc, then a pulsing ring using `pft_pulse`.

## Notes
(write what surprised you)
