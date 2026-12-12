# Day 4: Noise and fbm

**Goal:** Know how clouds, nebulae and haze are made from random numbers.

## Docs (open these first, 10 minutes)
- Book of Shaders, Noise: https://thebookofshaders.com/11/
- Book of Shaders, Fractal Brownian Motion (octaves, ridges, domain warping): https://thebookofshaders.com/13/

## Read
- `vgHash`, `vgNoise`, `vgFbm` in the pack. Hash gives a random number per grid cell, noise blends neighbours, fbm adds smaller copies on top.
- The Book of Shaders chapters on random, noise and fractal brownian motion.

## Do
1. Draw `vgNoise(vec3(uv * 8.0, 0.0))` as grayscale. Change the 8.0 and see the scale change.
2. Draw `vgFbm` with 1, 2, then 3 octaves (copy the function and change the loop count). See detail appear.
3. Animate it with `frameTimeCounter` as the third coordinate.
4. Overlay it as drifting mist: `mix(color, vec3(0.8), fbm * 0.3)`.

## You're done when
A moving mist overlay. You can say what each octave adds.

## Stretch
Warp the coordinates with a second fbm, the way `void_galaxy` does, and compare.

## Notes
(write what surprised you)
