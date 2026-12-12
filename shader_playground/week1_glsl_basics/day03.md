# Day 3: Uniforms: values from the game, and from your own mod

**Goal:** Know where a uniform comes from, and add a new one from Java.

## Docs (open these first, 10 minutes)
- Iris uniforms overview (subsections: camera, status, system, world, rendering, matrices): https://shaders.properties/current/reference/uniforms/overview/
- ShaderDoc uniforms list with declarations: https://github.com/IrisShaders/ShaderDoc/blob/master/uniforms.md

## Read
- `PftUniforms.java` and `CommonUniformsMixin.java` in PhoenixCore.
- Iris built-ins you already use: `viewWidth`, `viewHeight`, `frameTimeCounter`.
- A uniform is only set if the shader declares it with the exact same name and type.

## Do
1. Make the vignette turn red as `pft_health` drops (low health warning).
2. Add a new uniform in `PftUniforms.register`, for example `pft_in_water` (int, 0 or 1) from the player.
3. Use it in the shader: tint the screen blue when it is 1.
4. Break it on purpose: misspell the name in the shader. See that nothing errors and the value is just 0.

## You're done when
Low health reddens the screen edges and swimming tints the screen. You know why a misspelt uniform is silent.

## Stretch
Add `pft_time_of_day` as a float and use it to dim the picture at night.

## Notes
(write what surprised you)
