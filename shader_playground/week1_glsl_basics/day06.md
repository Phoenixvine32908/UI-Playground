# Day 6: Debugging shaders

**Goal:** Have a method for when it is wrong, since there are no breakpoints or prints.

## Docs (open these first, 10 minutes)
- Iris final program page: https://shaders.properties/current/reference/programs/final/
- Iris programs overview: https://shaders.properties/current/reference/programs/overview/

## Read
- Output a value as colour to see it. Use `vec3(x)` for a float, and `abs(v)` or `v * 0.5 + 0.5` for something that can be negative.
- The compile error is in `run-1211/logs/latest.log`. Find the line with the Iris error and read the line number it gives.
- Bisect: comment half the shader out.

## Do
1. Visualise: linear depth, the ray direction, and `texCoord` itself.
2. Introduce 3 compile errors one at a time (missing semicolon, wrong type `float x = vec3(1)`, undeclared name) and find each in the log.
3. Write a tiny `debug(float)` helper that shows values on screen as a red-to-green bar.
4. Find the cause of a wrong result by isolating one function's output at a time.

## You're done when
You can turn any intermediate value into a visible colour in under a minute, and read a log error to a line number.

## Stretch
Visualise `pft_discipline` as five distinct colours.

## Notes
(write what surprised you)
