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

        buttons.add(new Button (left() + 8, top() + 56, 60, 20,
                () -> toggled ? "On" : "Off",
                () -> toggled =! toggled));

    }

    @Override
    public void render(GuiGraphics g, int mouseX, int mouseY, float delta) {
        super.render(g, mouseX, mouseY, delta);

        Draw.panel(g, left(), top(), panelW, panelH);
        g.drawString(font, "Clicks: " + clicks, left() + 8, top()+ 8,
                clicks < 10 ? 0xFF202020 : 0xFF0000, false );

        for (Button b: buttons) {
            b.render(g, mouseX, mouseY);
        }
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        for (Button b : buttons) {
            if (b.click(mouseX, mouseY, button)) return true;
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }


 }
