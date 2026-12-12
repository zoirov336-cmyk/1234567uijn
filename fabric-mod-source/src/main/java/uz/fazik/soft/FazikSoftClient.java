package uz.fazik.soft;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

public class FazikSoftClient implements ClientModInitializer {
    private static KeyBinding openGuiKey;

    @Override
    public void onInitializeClient() {
        FazikConfig.load();
        FazikHudOverlay.register();

        openGuiKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
            "key.fazik_soft.open_gui",
            InputUtil.Type.KEYSYM,
            GLFW.GLFW_KEY_RIGHT_SHIFT,
            "category.fazik_soft"
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openGuiKey.wasPressed()) {
                client.setScreen(new FazikClickGuiScreen());
            }
            if (client.player != null && FazikConfig.isEnabled("ToggleSprint") && client.options.forwardKey.isPressed()) {
                client.player.setSprinting(true);
            }
        });
    }
}
