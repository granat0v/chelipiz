package aquamarine.aquamarine2.client.module.impl;

import aquamarine.aquamarine2.client.module.Category;
import aquamarine.aquamarine2.client.module.Module;
import aquamarine.aquamarine2.client.module.ModuleManager;
import aquamarine.aquamarine2.client.module.setting.BoolSetting;
import aquamarine.aquamarine2.client.module.setting.NumberSetting;
import aquamarine.aquamarine2.client.module.setting.Setting;
import aquamarine.aquamarine2.client.sound.UiSounds;
import aquamarine.aquamarine2.client.sound.UiSounds.Sfx;
import aquamarine.aquamarine2.client.ui.clickgui.ClickGuiScreen;
import net.minecraft.client.gui.screen.ChatScreen;

/**
 * Interface sounds of our own (not Minecraft's): only switching things on and off makes a sound, a wooden "tock" up
 * or down, and notifications a soft little bell. Sliders, lists and pages stay silent.
 */
public final class Sounds extends Module {
    private final NumberSetting volume = add(new NumberSetting("Volume", 60, 0, 100, 1, "%"));

    private static Sounds instance;

    public Sounds() {
        super("Sounds", "Soft sounds when modules and switches turn on and off", Category.PLAYER);
        enabledByDefault();
        instance = this;
        Setting.watch(this::onSetting);
        Module.watchToggles(this::onToggle);
    }

    private static long lastInput;
    private static long lastNotify;

    /** Called on real input (clicks, keys, wheel, binds): only changes right after it make a sound. */
    public static void userInput() {
        lastInput = System.currentTimeMillis();
    }

    /** True while the user is acting: a mouse button held, or input within the last moment. */
    private static boolean userActive() {
        if (System.currentTimeMillis() - lastInput < 350L) {
            return true;
        }
        long w = mc.getWindow().getHandle();
        return org.lwjgl.glfw.GLFW.glfwGetMouseButton(w, org.lwjgl.glfw.GLFW.GLFW_MOUSE_BUTTON_LEFT) == org.lwjgl.glfw.GLFW.GLFW_PRESS;
    }

    private static boolean inMenu() {
        return mc.currentScreen instanceof ClickGuiScreen || mc.currentScreen instanceof ChatScreen
                || mc.currentScreen instanceof aquamarine.aquamarine2.client.ui.mainmenu.MainMenuScreen;
    }

    private void onSetting(Setting<?> setting, Object before, Object after) {
        if (!isEnabled() || !inMenu() || !userActive() || java.util.Objects.equals(before, after)) {
            return;
        }
        if (setting instanceof BoolSetting) {
            play(Boolean.TRUE.equals(after) ? Sfx.SWITCH_ON : Sfx.SWITCH_OFF, 0.9f);
        }
    }

    private void onToggle(Module module, boolean on) {
        if (mc.player == null && !inMenu() || !userActive()) {
            return;
        }
        if (module == this) {
            // our own switch: still heard when it goes off
            UiSounds.play(on ? Sfx.MODULE_ON : Sfx.MODULE_OFF, volume.getFloat() / 100f, 1f);
            return;
        }
        if (isEnabled()) {
            play(on ? Sfx.MODULE_ON : Sfx.MODULE_OFF, 1f);
        }
    }

    private void play(Sfx sfx, float gain) {
        float pitch = 0.985f + (float) Math.random() * 0.03f;
        UiSounds.play(sfx, volume.getFloat() / 100f * gain, pitch);
    }

    // ------------------------------------------------------------------ hooks for the interface

    /** Menus: only what switches something on or off is heard. */
    public static void menu(Sfx sfx) {
        Sounds s = instance;
        if (s != null && s.isEnabled() && UiSounds.audible(sfx)) {
            s.play(sfx, 0.85f);
        }
    }

    /** A quiet, differently pitched bell note when one of the title-screen flowers is touched. */
    public static void flowerNote(int step) {
        Sounds s = instance;
        if (s == null || !s.isEnabled()) {
            return;
        }
        float[] scale = {0.78f, 0.88f, 0.99f, 1.11f, 1.25f, 1.4f};
        float pitch = scale[Math.floorMod(step, scale.length)];
        UiSounds.play(Sfx.NOTIFY, s.volume.getFloat() / 100f * 0.28f, pitch);
    }

    /** An island notification or warning. */
    public static void notification() {
        Sounds s = instance;
        long now = System.currentTimeMillis();
        if (s != null && s.isEnabled()
                && (mc.player != null || mc.currentScreen instanceof aquamarine.aquamarine2.client.ui.mainmenu.MainMenuScreen)
                && now - lastNotify > 1200L) {
            lastNotify = now;
            s.play(Sfx.NOTIFY, 0.75f);
        }
    }

    /** Undo / redo in the ClickGui: silent. */
    public static void undo() {
    }

    static Sounds get() {
        return instance != null ? instance : ModuleManager.get(Sounds.class);
    }
}
