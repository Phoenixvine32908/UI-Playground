# Day 12: Shadows, reading only

**Goal:** Understand how shadow maps work before you try to write one.

## Docs (open these first, 10 minutes)
- Iris programs overview, the shadow programs are listed there: https://shaders.properties/current/reference/programs/overview/
- ShaderDoc: https://github.com/IrisShaders/ShaderDoc

## Read
- The idea: render the scene from the sun, store depth, compare when shading.
- Iris shadow uniforms and `shadowtex0`, `shadowProjection`, `shadowModelView`.
- Check each pack's licence before opening its code. Read to learn the idea, and write your own.

## Do
1. Write down the steps in plain words, in your own notes.
2. Enable `shadowtex0` in a copy of your pack and show it as grayscale on screen.
3. Find where a permissively licensed pack declares its shadow settings (just the properties, not the shader).
4. List what you would need: shadow resolution, bias, soft edges.

## You're done when
A page of your own notes that a friend could follow, and the shadow map visible on screen.

## Stretch
Draw hard shadows on terrain with a fixed bias.

## Notes
(write what surprised you)
