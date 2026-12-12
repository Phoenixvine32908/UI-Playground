# Day 8: How a shader pack is laid out

**Goal:** Know the files in a pack and what each program does.

## Docs (open these first, 10 minutes)
- Iris programs overview: https://shaders.properties/current/reference/programs/overview/
- Iris shaders.properties overview: https://shaders.properties/current/reference/shadersproperties/overview/
- Iris dimension.properties (Iris only): https://shaders.properties/current/reference/miscellaneous/dimension_properties/

## Read
- The Iris shader docs page on program names, and the `shaders.properties` page.
- Order: `gbuffers_*` draw the world into colour buffers, then `composite*` read them, then `final` goes to the screen.
- `/* DRAWBUFFERS:0 */` says which buffers this program writes to.

## Do
1. List every program in a pack you have installed (open its zip) and say what each is for.
2. Add `shaders.properties` to PFT-Spike with a `screen` entry and one slider option.
3. Add `dimension.properties` that maps your Conflux dimension ids to numbers.
4. Read the Iris log lines about your pack loading.

## You're done when
Your pack has an in-game options screen with one slider that changes the look.

## Stretch
Make a toggle for the corner debug squares.

## Notes
(write what surprised you)
