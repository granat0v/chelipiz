package aquamarine.aquamarine2.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.util.Identifier;
import org.lwjgl.glfw.GLFW;

public class Aquamarine2Client implements ClientModInitializer {
    @Override public void onInitializeClient() {
        GpuUi.init();
        Backdrop.init();
        ClientConfig.load();
        KeyBinding key = KeyBindingHelper.registerKeyBinding(new KeyBinding("key.aquamarine2.menu", GLFW.GLFW_KEY_RIGHT_SHIFT, KeyBinding.Category.create(Identifier.of("aquamarine2", "general"))));
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (key.wasPressed()) {
                if (client.currentScreen instanceof ClickGui) client.currentScreen.close();
                else if (client.currentScreen == null && client.player != null) client.setScreen(new ClickGui());
            }
        });
        HudElementRegistry.attachElementBefore(VanillaHudElements.CHAT, Identifier.of("aquamarine2", "hud"), (context, tickCounter) -> Hud.draw(context));
        ClientLifecycleEvents.CLIENT_STOPPING.register(client -> { ClientConfig.INSTANCE.save(); FontAtlas.close(); Backdrop.close(); });
    }
}
