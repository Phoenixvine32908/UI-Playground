# Day 9: Moving work into composite

**Goal:** Put effects in the right pass, and use more than one buffer.

## Docs (open these first, 10 minutes)
- Iris composite: https://shaders.properties/current/reference/programs/composite/
- Iris final: https://shaders.properties/current/reference/programs/final/

## Read
- Why `final` is the wrong place for most effects (nothing after it, no extra buffers).
- Add `composite.vsh` and `composite.fsh`. Their `/* DRAWBUFFERS */` decides what they write.

## Do
1. Move the sky painting and fog from `final` to `composite`. `final` should only draw the debug squares.
2. Write to `colortex1` in composite and read it in final to prove the chain works.
3. Use `colortex1` for a mask: mark sky pixels, and use the mask in final.
4. Check performance did not change.

## You're done when
Identical picture to week 1, but the work is in composite and the final pass is tiny.

## Stretch
Add a second composite pass that reads the first.

## Notes
(write what surprised you)
