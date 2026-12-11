package net.example.uiplayground;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import org.lwjgl.glfw.GLFW;

/** Client only: a key (default P) that opens the playground screen. */
@EventBusSubscriber(modid = UiPlayground.MOD_ID, value = Dist.CLIENT)
public class ClientSetup {

    private static final KeyMapping OPEN = new KeyMapping("key.ui_playground.open",
            InputConstants.Type.KEYSYM,
            GLFW.GLFW_KEY_P, "key.categories.misc");
    private static final KeyMapping OPEN2 = new KeyMapping("key,ui.playground.open2",
            InputConstants.Type.KEYSYM,
            GLFW.GLFW_KEY_K, "key.categories.misc");

    @SubscribeEvent
    public static void registerKeys(RegisterKeyMappingsEvent event) {
        event.register(OPEN);
    }

    @SubscribeEvent
    public static void onTick(ClientTickEvent.Post event) {
        Minecraft mc = Minecraft.getInstance();
        // only while in a world with no other screen open
        while (OPEN.consumeClick()) {
            if (mc.player != null && mc.screen == null) mc.setScreen(new PlaygroundScreen());
        }
        while (OPEN2.consumeClick()) {
            if (mc.player != null && mc.screen == null) mc.setScreen(new Playground2Screen());
        }
    }
}
