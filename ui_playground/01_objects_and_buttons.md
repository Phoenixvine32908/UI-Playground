# Day 1 (Thu 10 Dec): objects and buttons

**Review question:** why does the hit test use `>=` on the near edge and `<` on the far edge?

## Idea
A `Button` object owns its rectangle, label and click action. Drawing and clicking read the same fields, so they cannot drift apart.

- `Runnable`: code that **does** something (`onClick.run()`).
- `Supplier<String>`: code that **gives back** something (`label.get()`), so the label stays current.
- `init()` creates widgets (it runs on open and on resize). `render()` only draws. It runs every frame.
- `mouseClicked` returning `true` means "this click is used, stop looking".

## `Button.java` (check yours against this)
```java
public class Button {

    private final int x, y, w, h;
    private final Supplier<String> label;
    private final Runnable onClick;

    public Button(int x, int y, int w, int h, Supplier<String> label, Runnable onClick) {
        this.x = x;
        this.y = y;
        this.w = w;
        this.h = h;
        this.label = label;
        this.onClick = onClick;
    }

    public Button(int x, int y, int w, int h, String label, Runnable onClick) {
        this(x, y, w, h, () -> label, onClick);
    }

    public boolean contains(double mx, double my) {
        return mx >= x && mx < x + w && my >= y && my < y + h;
    }

    public void render(GuiGraphics g, int mx, int my) {
        g.fill(x, y, x + w, y + h, contains(mx, my) ? 0xFFC6C6C6 : 0xFF555555);
        PlaygroundScreen.bevel(g, x, y, w, h);
        var font = Minecraft.getInstance().font;
        String text = label.get();
        g.drawString(font, text, x + (w - font.width(text)) / 2, y + (h - 8) / 2, 0xFF202020, false);
    }

    public boolean click(double mx, double my, int mouseButton) {
        if (mouseButton == 0 && contains(mx, my)) {
            onClick.run();
            return true;
        }
        return false;
    }
}
```

## Task: replace these three methods in `PlaygroundScreen`
```java
@Override
protected void init() {
    buttons.clear();
    buttons.add(new Button(left() + 8, top() + 30, 60, 20, "Click ME!",
            () -> { if (toggled) clicks++; }));
    buttons.add(new Button(left() + 8, top() + 56, 60, 20,
            () -> toggled ? "On" : "Off",
            () -> toggled = !toggled));
}

@Override
public void render(GuiGraphics g, int mouseX, int mouseY, float delta) {
    super.render(g, mouseX, mouseY, delta);

    panel(g, left(), top(), panelW, panelH);
    g.drawString(font, "Clicks: " + clicks, left() + 8, top() + 8,
            clicks < 10 ? 0xFF202020 : 0xFFFF0000, false);

    for (Button b : buttons) b.render(g, mouseX, mouseY);
}

@Override
public boolean mouseClicked(double mouseX, double mouseY, int button) {
    for (Button b : buttons) {
        if (b.click(mouseX, mouseY, button)) return true;
    }
    return super.mouseClicked(mouseX, mouseY, button);
}
```

Then delete `buttonX/Y/W/H`, `toggleX/Y/W/H`, `inside` and the `button` method. Keep `bevel` (now `public static`) and `panel`.

**Done when:** "Click ME!" only counts while the toggle says "On", and the toggle's text flips.
