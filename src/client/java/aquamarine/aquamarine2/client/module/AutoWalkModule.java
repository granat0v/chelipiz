package aquamarine.aquamarine2.client.module;

import aquamarine.aquamarine2.client.api.Category;
import aquamarine.aquamarine2.client.api.Module;
import aquamarine.aquamarine2.client.api.settings.KeybindSetting;
import net.minecraft.client.MinecraftClient;
import org.lwjgl.glfw.GLFW;

/** Holds forward movement automatically while active. */
public final class AutoWalkModule extends Module {
    public final KeybindSetting bind = new KeybindSetting("Keybind", GLFW.GLFW_KEY_UNKNOWN);

    public AutoWalkModule() {
        super("AutoWalk", Category.MOVEMENT, "Walks forward hands-free until toggled off");
        addSetting(bind);
        enabled = false;
    }

    @Override
    protected void onToggle(boolean enabled) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (!enabled && mc.options != null) {
            mc.options.forwardKey.setPressed(false);
        }
    }

    @Override
    public void onClientTick() {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (enabled && mc.player != null && mc.currentScreen == null) {
            mc.options.forwardKey.setPressed(true);
        }
    }
}
