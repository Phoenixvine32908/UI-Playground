package net.example.uiplayground;

import net.minecraft.client.gui.GuiGraphics;

public class Draw {
    public static void bevel(GuiGraphics g, int x, int y, int w, int h) {
        int light =  0xFFFFFFFF;
        int dark  = 0xFF555555;

        g.fill(x, y, x + w, y+1, light);
        g.fill(x, y, x + 1, y+h, light);
        g.fill(x, y + h -1, x+w, y+h, dark);
        g.fill(x + w -1, y, x+w, y+h, dark);

    }


    public static void panel(GuiGraphics g, int x, int y, int w, int h) {
        g.fill(x, y, x + w, y + h, 0xFFC6C6C6);
        bevel(g, x, y, w, h);
    }

}
