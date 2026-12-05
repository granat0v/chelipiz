package aquamarine.aquamarine2.client.core;

import aquamarine.aquamarine2.client.modules.hud.ArrayListHud;
import aquamarine.aquamarine2.client.modules.hud.ClockHud;
import aquamarine.aquamarine2.client.modules.hud.InfoHud;
import aquamarine.aquamarine2.client.modules.hud.KeybindsHud;
import aquamarine.aquamarine2.client.modules.hud.PotionsHud;
import aquamarine.aquamarine2.client.modules.hud.TargetHud;
import aquamarine.aquamarine2.client.modules.hud.WatermarkHud;
import aquamarine.aquamarine2.client.modules.misc.InterfaceModule;
import aquamarine.aquamarine2.client.modules.player.AutoRespawn;
import aquamarine.aquamarine2.client.modules.render.FullBright;
import aquamarine.aquamarine2.client.modules.render.NoHurtCam;
import org.lwjgl.glfw.GLFW;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Registry of all modules.
 */
public class ModuleManager {
    private static final List<Module> modules = new ArrayList<>();

    public static void init() {
        modules.clear();

        // Render
        register(new FullBright());
        register(new NoHurtCam());

        // Player
        register(new AutoRespawn());

        // Misc
        register(new InterfaceModule());

        // HUD
        register(new WatermarkHud());
        register(new ArrayListHud());
        register(new KeybindsHud());
        register(new TargetHud());
        register(new InfoHud());
        register(new PotionsHud());
        register(new ClockHud());

        // Default HUD layout
        WatermarkHud.get().x = 14;
        WatermarkHud.get().y = 14;
        ArrayListHud.get().y = 44;
        TargetHud.get().x = 260;
        TargetHud.get().y = 14;
        InfoHud.get().y = 44;
        PotionsHud.get().y = 190;
        ClockHud.get().y = 240;
        KeybindsHud.get().y = 300;

        // Default-on HUD elements
        WatermarkHud.get().setEnabled(true, false);
        ArrayListHud.get().setEnabled(true, false);
        ClockHud.get().setEnabled(true, false);
    }

    private static void register(Module module) {
        modules.add(module);
    }

    public static List<Module> all() {
        return modules;
    }

    public static List<Module> byCategory(Category category) {
        return modules.stream().filter(m -> m.category == category).collect(Collectors.toList());
    }

    @SuppressWarnings("unchecked")
    public static <T extends Module> T get(Class<T> clazz) {
        for (Module m : modules) {
            if (m.getClass() == clazz) return (T) m;
        }
        return null;
    }

    public static Collection<Module> enabled() {
        return modules.stream().filter(Module::isEnabled).collect(Collectors.toList());
    }

    public static void tick() {
        net.minecraft.client.MinecraftClient mc = net.minecraft.client.MinecraftClient.getInstance();
        long window = org.lwjgl.glfw.GLFW.glfwGetCurrentContext();
        boolean noScreen = mc == null || mc.currentScreen == null;

        // Handle module keybinds with edge detection (outside screens only)
        for (Module module : modules) {
            if (module.key == GLFW.GLFW_KEY_UNKNOWN) continue;

            boolean down = GLFW.glfwGetKey(window, module.key) == GLFW.GLFW_PRESS;
            if (down && !module.keyWasDown && noScreen) {
                module.toggle();
            }
            module.keyWasDown = down;
        }

        for (Module module : modules) {
            if (module.isEnabled()) module.onTick();
        }
    }

    public static void setEnabledSilently(Class<? extends Module> clazz, boolean enabled) {
        Module m = get(clazz);
        if (m != null) m.setEnabled(enabled, false);
    }
}
