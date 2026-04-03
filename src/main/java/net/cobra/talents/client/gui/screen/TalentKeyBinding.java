package net.cobra.talents.client.gui.screen;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import org.lwjgl.glfw.GLFW;

public class TalentKeyBinding {

    public static final KeyBinding TALENT_SCREEN_KEY = KeyBindingHelper.registerKeyBinding(new KeyBinding("key.talents", GLFW.GLFW_KEY_V, KeyBinding.MISC_CATEGORY));

    public static void register() {
        ClientTickEvents.END_CLIENT_TICK.register(minecraftClient ->  {
            while (TALENT_SCREEN_KEY.wasPressed()) {
                    minecraftClient.setScreen(new TalentScreen(minecraftClient.player));
            }
        });
    }
}
