# Day 11: Blur and bloom

**Goal:** Learn how to read neighbouring pixels, and why that costs.

## Docs (open these first, 10 minutes)
- ShaderDoc passes folder (composite and index): https://github.com/IrisShaders/ShaderDoc/tree/master/passes
- Iris composite: https://shaders.properties/current/reference/programs/composite/

## Read
- Gaussian blur: sample a few pixels either side with weights. Separable means horizontal then vertical, not both at once.
- Bloom = pick the bright parts, blur them, add back.

## Do
1. Write a 9 tap horizontal blur in one composite pass and a vertical in the next.
2. Add a brightness threshold pass before them.
3. Add the blurred result back on top of the picture.
4. Count texture reads per pixel and see how it scales with the number of taps.

## You're done when
Bright things (lava, your sealed A grid lines, the black hole disk) glow.

## Stretch
Downscale the blur buffer to half resolution with `composite` render scale in `shaders.properties`.

## Notes
(write what surprised you)
