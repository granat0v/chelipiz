package aquamarine.aquamarine2.client.module.impl;

import aquamarine.aquamarine2.client.module.Category;
import aquamarine.aquamarine2.client.module.Module;
import aquamarine.aquamarine2.client.module.ModuleManager;
import aquamarine.aquamarine2.client.module.setting.ActionSetting;
import aquamarine.aquamarine2.client.module.setting.BindSetting;
import aquamarine.aquamarine2.client.module.setting.BoolSetting;
import aquamarine.aquamarine2.client.module.setting.ColorSetting;
import aquamarine.aquamarine2.client.module.setting.ModeSetting;
import aquamarine.aquamarine2.client.module.setting.MultiSetting;
import aquamarine.aquamarine2.client.module.setting.NumberSetting;
import aquamarine.aquamarine2.client.module.setting.Setting;
import aquamarine.aquamarine2.client.render.font.Icons;
import aquamarine.aquamarine2.client.sound.UiSounds;
import aquamarine.aquamarine2.client.sound.UiSounds.Sfx;
import aquamarine.aquamarine2.client.ui.clickgui.ClickGuiScreen;
import aquamarine.aquamarine2.client.ui.clickgui.SettingsHistory;
import net.minecraft.client.gui.screen.ChatScreen;

import java.util.List;

/**
 * Interface sounds of our own (synthesised, not Minecraft's): switches, slider ticks, mode clicks, the menu opening
 * and closing, pages, modules switching on and off and the island's notifications.
 */
public final class Sounds extends Module {
    private final ModeSetting pack = add(new ModeSetting("Pack", "Soft", "Soft", "Glass", "Tactile")
            .describe("Soft: warm rounded plucks. Glass: bright bell tones. Tactile: keyboard-like clicks"));
    private final NumberSetting volume = add(new NumberSetting("Volume", 55, 0, 100, 1, "%"));
    private final MultiSetting events = add(new MultiSetting("Events",
            List.of("Modules", "Switches", "Sliders", "Menu", "Notifications"),
            "Modules", "Switches", "Sliders", "Menu", "Notifications")
            .describe("Which actions make a sound"));
    private final BoolSetting variation = add(new BoolSetting("Variation", true)
            .describe("A slightly different pitch every time, so repeats do not sound mechanical"));
    private final ActionSetting preview = add(new ActionSetting("Preview", Icons.PLAY,
            () -> play(Sfx.MODULE_ON, 1f, true)));

    private static Sounds instance;
    private long lastTick;
    private long lastClick;

    public Sounds() {
        super("Sounds", "Own interface sounds: switches, sliders, menu, toggles", Category.PLAYER);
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
        return org.lwjgl.glfw.GLFW.glfwGetMouseButton(w, org.lwjgl.glfw.GLFW.GLFW_MOUSE_BUTTON_LEFT) == org.lwjgl.glfw.GLFW.GLFW_PRESS
                || org.lwjgl.glfw.GLFW.glfwGetMouseButton(w, org.lwjgl.glfw.GLFW.GLFW_MOUSE_BUTTON_RIGHT) == org.lwjgl.glfw.GLFW.GLFW_PRESS;
    }

    private static boolean inMenu() {
        return mc.currentScreen instanceof ClickGuiScreen || mc.currentScreen instanceof ChatScreen
                || mc.currentScreen instanceof aquamarine.aquamarine2.client.ui.mainmenu.MainMenuScreen;
    }

    private void onSetting(Setting<?> setting, Object before, Object after) {
        if (!isEnabled() || !inMenu() || setting == preview || !userActive()
                || java.util.Objects.equals(before, after)) {
            return;
        }
        long now = System.currentTimeMillis();
        if (setting instanceof BoolSetting) {
            if (events.has("Switches")) {
                play(Boolean.TRUE.equals(after) ? Sfx.SWITCH_ON : Sfx.SWITCH_OFF, 1f, true);
            }
        } else if (setting instanceof NumberSetting number) {
            if (events.has("Sliders") && now - lastTick > 38) {
                lastTick = now;
                double span = number.max() - number.min();
                float k = span <= 0 ? 0.5f : (float) ((number.get() - number.min()) / span);
                play(Sfx.TICK, 0.8f, 0.85f + 0.4f * k, false);
            }
        } else if (setting instanceof ColorSetting) {
            if (events.has("Sliders") && now - lastTick > 70) {
                lastTick = now;
                play(Sfx.TICK, 0.5f, true);
            }
        } else if (setting instanceof ModeSetting || setting instanceof MultiSetting || setting instanceof BindSetting) {
            if (events.has("Switches") && now - lastClick > 25) {
                lastClick = now;
                play(Sfx.CLICK, 1f, true);
            }
        }
    }

    private void onToggle(Module module, boolean on) {
        if (!isEnabled() || !events.has("Modules") || mc.player == null && !inMenu() || !userActive()) {
            return;
        }
        if (module == this && !on) {
            // our own switch-off still sounds, played directly
            UiSounds.play(pack.get(), Sfx.MODULE_OFF, volume.getFloat() / 100f, 1f);
            return;
        }
        play(on ? Sfx.MODULE_ON : Sfx.MODULE_OFF, 1f, true);
    }

    private void play(Sfx sfx, float gain, boolean vary) {
        play(sfx, gain, 1f, vary);
    }

    private void play(Sfx sfx, float gain, float pitch, boolean vary) {
        if (vary && variation.isEnabled()) {
            pitch *= 0.97f + (float) Math.random() * 0.06f;
        }
        UiSounds.play(pack.get(), sfx, volume.getFloat() / 100f * gain, pitch);
    }

    // ------------------------------------------------------------------ hooks for the interface

    /** The ClickGui opening, closing, switching pages. */
    public static void menu(Sfx sfx) {
        Sounds s = instance;
        if (s != null && s.isEnabled() && s.events.has("Menu")) {
            s.play(sfx, 0.9f, sfx == Sfx.PAGE);
        }
    }

    /** An island notification or warning. */
    public static void notification() {
        Sounds s = instance;
        long now = System.currentTimeMillis();
        if (s != null && s.isEnabled() && s.events.has("Notifications")
                && (mc.player != null || mc.currentScreen instanceof aquamarine.aquamarine2.client.ui.mainmenu.MainMenuScreen)
                && now - lastNotify > 1200L) {
            lastNotify = now;
            s.play(Sfx.NOTIFY, 0.8f, false);
        }
    }

    /** Undo / redo in the ClickGui. */
    public static void undo() {
        Sounds s = instance;
        if (s != null && s.isEnabled() && s.events.has("Menu")) {
            s.play(Sfx.UNDO, 1f, false);
        }
    }

    static Sounds get() {
        return instance != null ? instance : ModuleManager.get(Sounds.class);
    }

    static {
        // the undo history must not count our own preview button
        SettingsHistory.ignore(s -> s instanceof ActionSetting);
    }
}
