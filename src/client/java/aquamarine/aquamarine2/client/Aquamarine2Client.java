package aquamarine.aquamarine2.client;

import aquamarine.aquamarine2.client.core.ModuleManager;
import aquamarine.aquamarine2.client.gui.ClickGui;
import aquamarine.aquamarine2.client.gui.HudRenderer;
import aquamarine.aquamarine2.client.gui.theme.ThemeManager;
import aquamarine.aquamarine2.client.modules.hud.HudStats;
import aquamarine.aquamarine2.client.render.AquamarineIcons;
import aquamarine.aquamarine2.client.render.Fonts;
import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.MinecraftClient;
import org.lwjgl.glfw.GLFW;

import java.util.UUID;

public class Aquamarine2Client implements ClientModInitializer {
    public static final String VERSION = "1.0";
    public static final String MOD_ID = "aquamarine2";

    /** Key that opens the ClickGui. */
    public static final int GUI_KEY = GLFW.GLFW_KEY_RIGHT_SHIFT;

    private static boolean guiKeyWasDown = false;
    private static boolean editorKeyWasDown = false;

    @Override
    public void onInitializeClient() {
        ThemeManager.get();
        ModuleManager.init();
    }

    public static net.minecraft.util.Identifier id(String path) {
        return net.minecraft.util.Identifier.of(MOD_ID, path);
    }

    /** Called at the tail of every client tick. */
    public static void onTick(MinecraftClient mc) {
        if (mc == null) return;

        // Lazy init of GPU-side resources (retries until the render device is ready)
        try {
            Fonts.init();
            AquamarineIcons.init();
        } catch (Exception ignored) {
        }

        long window = mc.getWindow().getHandle();

        // GUI open key
        boolean guiDown = GLFW.glfwGetKey(window, GUI_KEY) == GLFW.GLFW_PRESS;
        if (guiDown && !guiKeyWasDown) {
            if (mc.currentScreen instanceof ClickGui gui) {
                gui.beginClose();
            } else if (mc.currentScreen == null) {
                mc.setScreen(new ClickGui());
            }
        }
        guiKeyWasDown = guiDown;

        // Module keybinds + module ticking (keybinds are polled inside, screens-safe)
        ModuleManager.tick();
        if (mc.currentScreen == null) {
            HudStats.onTick(mc);
        }

        // HUD editor quick toggle (while GUI is open, CTRL+RSHIFT)
        boolean editorDown = guiDown
            && GLFW.glfwGetKey(window, GLFW.GLFW_KEY_LEFT_CONTROL) == GLFW.GLFW_PRESS;
        if (editorDown && !editorKeyWasDown) {
            toggleHudEditor(mc);
        }
        editorKeyWasDown = editorDown;
    }

    public static void toggleHudEditor(MinecraftClient mc) {
        HudRenderer hud = HudRenderer.INSTANCE;
        hud.setEditorMode(!hud.isEditorMode());

        if (hud.isEditorMode()) {
            if (mc.currentScreen != null) {
                mc.setScreen(null);
            }
            mc.mouse.unlockCursor();
        } else {
            mc.mouse.lockCursor();
        }
    }

    public static UUID uuid() {
        return UUID.randomUUID();
    }
}
