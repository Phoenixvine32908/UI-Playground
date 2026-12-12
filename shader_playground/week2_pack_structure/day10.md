# Day 10: Terrain and lighting

**Goal:** Touch the world geometry, not just the finished image.

## Docs (open these first, 10 minutes)
- Iris gbuffers: https://shaders.properties/current/reference/programs/gbuffers/

## Read
- `gbuffers_terrain`: vertex and fragment shader for blocks. Inputs like `gl_Color`, `lmcoord`, `texcoord`.
- Lightmap: block light vs sky light, two numbers per vertex.

## Do
1. Add `gbuffers_terrain.vsh/.fsh` that just reproduces vanilla (texture times colour times lightmap).
2. Tint terrain by `pft_discipline`.
3. Make block light warmer and sky light cooler.
4. Add `gbuffers_basic`, `gbuffers_textured`, `gbuffers_entities` copies so nothing goes black.

## You're done when
The world still looks normal, with your tint and warm torches. Entities and the sky still render.

## Stretch
Fake ambient occlusion by darkening low lightmap values.

## Notes
(write what surprised you)
