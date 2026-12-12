# Day 13: Performance

**Goal:** Be able to say why a shader is slow and what to cut.

## Docs (open these first, 10 minutes)
- Inigo Quilez articles for cheaper ways to do the same thing: https://iquilezles.org/articles/

## Read
- Cost drivers: texture reads, loops, branches that diverge, full-resolution passes.
- Your own `ShaderProfiler` in Conflux and the comments in `void_galaxy.fsh` about halving octaves.

## Do
1. Time the void sky with 3 fbm octaves, then 2, then 1. Note the fps each time.
2. Skip the star field where the nebula is bright and measure.
3. Render the sky at half resolution in a composite and compare.
4. Write 5 rules for yourself.

## You're done when
A table of change vs fps, and 5 rules in your own words.

## Stretch
Add a quality slider that picks octaves and blur taps.

## Notes
(write what surprised you)
