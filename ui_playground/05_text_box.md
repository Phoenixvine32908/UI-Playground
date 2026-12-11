# Day 5 (Mon 14 Dec): a text box

**Review question:** why measure first, then place?

## Idea
Minecraft's `EditBox` handles typing, cursor and selection.

```java
private EditBox nameBox;
private String typed = "";

@Override
protected void init() {
    nameBox = new EditBox(font, left() + 8, top() + 24, 84, 16, Component.literal("Name"));
    nameBox.setValue(typed);                 // keep the text across window resizes
    nameBox.setResponder(text -> typed = text);
    addWidget(nameBox);                      // receives clicks and keys, but you draw it
}

// in render(), AFTER drawing your panel:
nameBox.render(g, mouseX, mouseY, delta);
```

Why `addWidget` and not `addRenderableWidget`: `super.render` would draw the box first, and your panel would then cover it.

Your `mouseClicked` must still end with `return super.mouseClicked(...)`, or the box never gets focus.

## Tasks
Type a name, press a button, and the name becomes the panel's title.

**Done when:** it works, and the typed text survives resizing the window.
