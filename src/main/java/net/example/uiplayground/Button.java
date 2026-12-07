package net.example.uiplayground;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

import java.util.function.Supplier;

public class Button {

    private final int x,y,w,h;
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

    public boolean contains (double mx, double my) {
        return mx >= x && mx < x + w && my >= y && my < y+ h;
    }

    public void render(GuiGraphics g, int mx, int my) {
        boolean hovered = contains(mx, my);
        String text = label.get();

        g.fill(x, y, x +w, y + h, hovered ? 0xFFC6C6C6 : 0xFF555555);
        PlaygroundScreen.bevel(g, x, y, w, h);
        var font = Minecraft.getInstance().font;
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
