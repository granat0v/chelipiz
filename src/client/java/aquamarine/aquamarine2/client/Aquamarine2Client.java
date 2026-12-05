package aquamarine.aquamarine2.client;

import aquamarine.aquamarine2.client.config.Config;
import aquamarine.aquamarine2.client.font.FontManagerAq;
import aquamarine.aquamarine2.client.gui.ClickGuiScreen;
import aquamarine.aquamarine2.client.module.Module;
import aquamarine.aquamarine2.client.module.ModuleManager;
import aquamarine.aquamarine2.client.render.ClientPipelines;
import aquamarine.aquamarine2.client.render.FullScreenAq;
import aquamarine.aquamarine2.client.theme.ThemeManager;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.util.Identifier;
import org.lwjgl.glfw.GLFW;

/**
 * Client entrypoint: loads config and fonts, registers the ClickGUI
 * keybinding and drives per-tick module logic.
 */
public class Aquamarine2Client implements ClientModInitializer {
    public static final String MOD_ID = "aquamarine2";

    private static KeyBinding openGuiKey;

    @Override
    public void onInitializeClient() {
        FontManagerAq.init();
        Config.load();

        // Build the fullscreen quad once the device exists.
        FullScreenAq.init();

        KeyBinding.Category category = KeyBinding.Category.create(Identifier.of(MOD_ID, "main"));
        openGuiKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
            "key.aquamarine2.open",
            InputUtil.Type.KEYSYM,
            GLFW.GLFW_KEY_RIGHT_SHIFT,
            category
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openGuiKey.wasPressed()) {
                if (client.currentScreen instanceof ClickGuiScreen) {
                    client.setScreen(null);
                } else if (client.currentScreen == null) {
                    client.setScreen(new ClickGuiScreen());
                }
            }

            for (Module module : ModuleManager.all()) {
                if (module.isEnabled()) module.onTick();
            }
        });

        ClientLifecycleEvents.CLIENT_STOPPING.register(client -> Config.save());
    }
}
