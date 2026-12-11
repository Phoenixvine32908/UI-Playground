package net.example.uiplayground;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class Playground2Screen  extends Screen {

    protected Playground2Screen() {
        super(Component.literal("PlaygroundScreen2"));
    }

    public int panelWidth = 120;
    public int panelHeight = 30;

    public int left() {return (width - panelWidth / 2);}

    public int top() {return (height - panelHeight/2);}

    @Override
    public void render(GuiGraphics g, int mouseX, int mouseY, float delta) {
        super.render(g, mouseX, mouseY, delta);

        g.fill(left() + 8, top() + 45, panelHeight, panelWidth, 0xFF0000 );
    }



}
