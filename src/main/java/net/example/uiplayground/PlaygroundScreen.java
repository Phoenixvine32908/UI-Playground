package net.example.uiplayground;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

import java.util.ArrayList;
import java.util.List;


public class PlaygroundScreen extends Screen {

    public PlaygroundScreen() {
        super(Component.literal("Playground"));
    }

  private int panelW = 100;
    private int panelH = 90;

    private int left () {
        return (width - panelW) /2;
    }

    private int top () {
        return (height - panelH) /2;
    }


    private int buttonX() {return left() + 8;}
    private int buttonY() {return top() + 30;}
    private final int buttonW = 60;
    private final int buttonH = 20;

    private int clicks = 0;

    private boolean toggled = false;

    private int toggleX() {return left() + 30;}
    private int toggleY() {return top() + 36;}
    private int toggleW = 60;
    private int toggleH = 20;

    private final List<Button> buttons = new ArrayList<>();

    @Override
    protected void init() {
        buttons.clear();
        buttons.add(new Button(left() + 8, top() + 40, 60, 20, "Click ME!", ()  -> clicks++ ));


    }

    @Override
    public void render(GuiGraphics g, int mouseX, int mouseY, float delta) {
        super.render(g, mouseX, mouseY, delta);

        panel(g, left(), top(), panelW, panelH);
        g.drawString(font, "Clicks: " + clicks, left() + 8, top()+ 8, clicks < 10 ? 0xFF202020 : 0xFF0000, false );
        button(g, buttonX(), buttonY(), buttonW, buttonH, "Click ME!", mouseX, mouseY);

        buttons.add(new Button(left() + 8, top() + 56, 60, 20,
                () -> toggled ? "On" : "Off",
                () -> toggled = !toggled));
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        boolean onButton = inside(mouseX, mouseY, buttonX(), buttonY(), buttonW, buttonH);
        boolean onToggle = inside(mouseX, mouseY, toggleX(), toggleY(), toggleW, toggleH);

        if (button == 0 && onButton && toggled) {
            clicks++;
            return true;
        }
        if (button == 0 && onToggle) {
            toggled = !toggled;
            return true;
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }
    public static void bevel(GuiGraphics g, int x, int y, int w, int h) {
        int light =  0xFFFFFFFF;
        int dark  = 0xFF555555;

        g.fill(x, y, x + w, y+1, light);
        g.fill(x, y, x + 1, y+h, light);
        g.fill(x, y + h -1, x+w, y+h, dark);
        g.fill(x + w -1, y, x+w, y+h, dark);

    }

    private boolean inside(double mx, double my, int x, int y, int w, int h) {
        return mx >= x && mx < x +w && my >= y && my < y + h;
    }

    private void panel(GuiGraphics g, int x, int y, int w, int h) {
        g.fill(x, y, x + w, y + h, 0xFFC6C6C6);
        bevel(g, x, y, w, h);
    }

    private void button(GuiGraphics g, int x, int y, int w, int h, String label, int mouseX, int mouseY) {
        boolean hovered = mouseX >= x && mouseX < x + w && mouseY >= y && mouseY < y + h;

        g.fill(x, y, x + w, y + h, hovered ? 0xFFC6C6C6 : 0xFF555555);
        bevel(g, x, y, w, h);
        g.drawString(font, label, x + (w - font.width(label))  /2, y + (h - 8), 0xFF202020, false  );
    }


 }
