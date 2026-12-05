package aquamarine.aquamarine2.client.module;

import aquamarine.aquamarine2.client.Aquamarine;
import aquamarine.aquamarine2.client.api.Category;
import aquamarine.aquamarine2.client.api.Module;
import aquamarine.aquamarine2.client.api.settings.KeybindSetting;
import aquamarine.aquamarine2.client.manager.NotificationManager;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.ScreenshotRecorder;
import org.lwjgl.glfw.GLFW;

/** Captures a screenshot and displays a sleek Aquamarine toast notification. */
public final class ScreenshotModule extends Module {
    public final KeybindSetting triggerKey = new KeybindSetting("Capture Key", GLFW.GLFW_KEY_UNKNOWN);

    public ScreenshotModule() {
        super("Screenshot", Category.MISC, "Instant screenshot capture with toast confirmation");
        addSetting(triggerKey);
        enabled = false;
    }

    @Override
    protected void onToggle(boolean enabled) {
        if (!enabled) return;
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.getFramebuffer() != null) {
            ScreenshotRecorder.saveScreenshot(mc.runDirectory, mc.getFramebuffer(), msg ->
                    Aquamarine.get().notifications().push("Screenshot", msg.getString(), NotificationManager.Kind.SUCCESS)
            );
        }
        this.enabled = false;
    }
}
