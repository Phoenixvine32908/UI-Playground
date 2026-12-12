# Shader playground (2 weeks)

Goal: be able to read and write GLSL, and build real effects in your own PFT shader pack.
Start Dec 12. One day a sitting, about an hour. Do the tasks, don't just read them.

## Your sandbox
- Edit the live copy: `PhoenixCore\run-1211\shaderpacks\PFT-Spike\shaders\final.fsh`
- Press R in the in-game shader screen to reload after each edit.
- Errors are in `run-1211/logs/latest.log`. Search for the line from Iris.
- Copy to the repo copy when a day works: `PhoenixCore\shaderpack\PFT-Spike\shaders\final.fsh`
- Before each day, copy the repo copy over the sandbox if the sandbox is a mess.

## Weeks
- Week 1: GLSL basics (what a pixel shader is, math, uniforms, noise, depth, debugging).
- Week 2: how a pack is built (programs, composite, terrain, bloom, shadows, performance).

## Outside reading
Checked on 2026-12-11. All of these loaded.
- The Book of Shaders: https://thebookofshaders.com/ (use chapters up to noise, then fractal brownian motion at https://thebookofshaders.com/13/)
- Iris shader docs: https://shaders.properties/ (programs, shaders.properties, dimension.properties, uniforms)
- ShaderDoc (older, independent description of the pack format): https://github.com/IrisShaders/ShaderDoc
- Inigo Quilez articles: https://iquilezles.org/articles/
- OpenGL 4 reference pages (function lookup): https://registry.khronos.org/OpenGL-Refpages/gl4/

Shadertoy and the Khronos GLSL wiki answered the checker with an error, so I left them out. They may open fine in your browser.
Check a pack's licence before reading its code, and write your own rather than copy.
See `SCHEDULE.md` for the alternating Java/MC and shader days.

## Rules
- Make one change, reload, look.
- If it goes black, output a debug colour before you guess.
- Delete code you don't understand. Rewrite it.
