package aquamarine.aquamarine2.client.module;

import aquamarine.aquamarine2.client.api.Category;
import aquamarine.aquamarine2.client.api.Module;
import aquamarine.aquamarine2.client.api.settings.BooleanSetting;
import aquamarine.aquamarine2.client.api.settings.KeybindSetting;
import net.minecraft.client.MinecraftClient;
import org.lwjgl.glfw.GLFW;

/** Automatically sprints whenever moving forward without obstructions. */
public final class SprintModule extends Module {
    public final BooleanSetting safeCheck = new BooleanSetting("Respect Hunger & Walls", true);
    public final KeybindSetting bind = new KeybindSetting("Keybind", GLFW.GLFW_KEY_UNKNOWN);

    public SprintModule() {
        super("Sprint", Category.MOVEMENT, "Automatically engages sprint when moving forward");
        addSetting(safeCheck);
        addSetting(bind);
        enabled = true;
    }

    @Override
    public void onClientTick() {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (!enabled || mc.player == null) return;
        if (mc.player.forwardSpeed > 0f && !mc.player.isSneaking()) {
            if (!safeCheck.get() || (!mc.player.horizontalCollision && mc.player.getHungerManager().getFoodLevel() > 6)) {
                mc.player.setSprinting(true);
            }
        }
    }
}
