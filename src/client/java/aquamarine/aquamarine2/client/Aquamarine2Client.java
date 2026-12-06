package aquamarine.aquamarine2.client;

import aquamarine.aquamarine2.client.config.Config;
import aquamarine.aquamarine2.client.gui.ClickGuiScreen;
import aquamarine.aquamarine2.client.hud.Hud;
import aquamarine.aquamarine2.client.module.Module;
import aquamarine.aquamarine2.client.module.ModuleManager;
import aquamarine.aquamarine2.client.module.setting.KeybindSetting;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import org.lwjgl.glfw.GLFW;

import java.util.ArrayDeque;
import java.util.Deque;

public class Aquamarine2Client implements ClientModInitializer {
    public static long sessionTicks;

    private static long lastNano;
    private static float cachedDelta = 0.016f;
    private static boolean prevGuiKey;
    private static boolean prevLeft;
    private static boolean prevRight;
    private static final Deque<Long> leftClicks = new ArrayDeque<>();
    private static final Deque<Long> rightClicks = new ArrayDeque<>();

    @Override
    public void onInitializeClient() {
        Config.load();
        ModuleManager.register();
        HudRenderCallback.EVENT.register((ctx, tickCounter) -> Hud.render(ctx));
        ClientTickEvents.END_CLIENT_TICK.register(this::tick);
    }

    private void tick(MinecraftClient mc) {
        Config.tick();
        if (mc.player != null) sessionTicks++;

        // ClickGUI keybind (edge-detected GLFW poll, source of truth = module setting)
        Module cg = ModuleManager.get("clickgui");
        int code = GLFW.GLFW_KEY_RIGHT_SHIFT;
        if (cg != null) {
            KeybindSetting kb = cg.get("Keybind");
            if (kb != null) code = kb.code;
        }
        boolean pressed = code != GLFW.GLFW_KEY_UNKNOWN && code != 0
                && GLFW.glfwGetKey(mc.getWindow().getHandle(), code) == GLFW.GLFW_PRESS;
        if (pressed && !prevGuiKey && mc.currentScreen == null) {
            mc.setScreen(new ClickGuiScreen());
        }
        prevGuiKey = pressed;

        // CPS tracking
        long now = System.currentTimeMillis();
        boolean left = GLFW.glfwGetMouseButton(mc.getWindow().getHandle(), GLFW.GLFW_MOUSE_BUTTON_LEFT) == GLFW.GLFW_PRESS;
        boolean right = GLFW.glfwGetMouseButton(mc.getWindow().getHandle(), GLFW.GLFW_MOUSE_BUTTON_RIGHT) == GLFW.GLFW_PRESS;
        if (left && !prevLeft) leftClicks.addLast(now);
        if (right && !prevRight) rightClicks.addLast(now);
        prevLeft = left;
        prevRight = right;
        while (!leftClicks.isEmpty() && now - leftClicks.peekFirst() > 1000) leftClicks.pollFirst();
        while (!rightClicks.isEmpty() && now - rightClicks.peekFirst() > 1000) rightClicks.pollFirst();
    }

    public static int cpsLeft() {
        return leftClicks.size();
    }

    public static int cpsRight() {
        return rightClicks.size();
    }

    /** Frame delta in seconds (cached within a frame, clamped). */
    public static float frameDelta() {
        long now = System.nanoTime();
        long diff = now - lastNano;
        if (diff > 1_000_000L) {
            cachedDelta = Math.min(0.1f, diff / 1e9f);
            lastNano = now;
        }
        return cachedDelta;
    }
}
