# UI Playground

A tiny NeoForge 1.21.1 mod for practising Minecraft UIs. No dependencies other than NeoForge, no registries, no menu,
no server code: the whole thing is one client-side `Screen`.
Companion to `Phoenix-Forge-Technologies/docs/making-minecraft-uis.md`.

## Run it

```powershell
$env:JAVA_HOME = "C:/Program Files/Eclipse Adoptium/jdk-21.0.8.9-hotspot"
./gradlew runClient
```

In a world, press **P** (rebindable under Options > Controls > Miscellaneous).

## What is in it

| File | What it shows |
|---|---|
| `UiPlayground.java` | The (empty) mod class |
| `ClientSetup.java` | A keybind that opens the screen |
| `PlaygroundScreen.java` | Everything else: named colours and sizes, bevels, tabs, buttons with hover and tooltips, a progress bar, a vanilla `Button` widget, clicks, shared layout helpers |

Read `PlaygroundScreen.java` top to bottom. It is about 230 lines, mostly comments.

## Things to try (easiest first)

1. Change the colour constants at the top and reopen the screen.
2. Move things by editing the layout helpers (`plusX()`, `barY()`...).
3. Make the progress bar change colour when it is full.
4. Add a third tab with its own content.
5. Add a second vanilla widget (an `EditBox`, or a `Checkbox`) in `init()`.
6. Make the + button hold-to-repeat (`mouseClicked` + `tick()`).
7. Draw everything on a scaled canvas (`g.pose().scale(...)`) and divide the mouse by the same scale.
8. Build a list that scrolls (`mouseScrolled`).

When you are comfortable with this, the next step is a container screen (`AbstractContainerMenu` +
`AbstractContainerScreen`), which adds slots and the server/client split. The tutorial in the pack docs covers it.
