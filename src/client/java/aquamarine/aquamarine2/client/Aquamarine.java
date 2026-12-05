package aquamarine.aquamarine2.client;

import aquamarine.aquamarine2.client.api.Module;
import aquamarine.aquamarine2.client.manager.*;
import aquamarine.aquamarine2.client.module.NotificationsModule;
import aquamarine.aquamarine2.client.module.TpsModule;
import aquamarine.aquamarine2.client.render.Renderer;
import aquamarine.aquamarine2.client.theme.ThemeManager;
import aquamarine.aquamarine2.client.theme.ThemeSettings;
import aquamarine.aquamarine2.client.ui.clickgui.ClickGuiScreen;
import aquamarine.aquamarine2.client.util.Time;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

import java.util.HashMap;
import java.util.Map;

/**
 * Central Aquamarine client singleton owning all managers, frame rendering, and tick dispatch.
 */
public final class Aquamarine {

    private static Aquamarine instance;

    private final ThemeManager themeManager;
    private final FontManager fontManager;
    private final ModuleManager moduleManager;
    private final NotificationManager notificationManager;
    private final BlurManager blurManager;
    private final ConfigManager configManager;
    private final HudManager hudManager;
    private ClickGuiScreen clickGuiScreen;
    private boolean initialized = false;

    private final Map<Module, Boolean> keyLatch = new HashMap<>();

    private Aquamarine() {
        this.themeManager = new ThemeManager();
        this.fontManager = new FontManager();
        this.notificationManager = new NotificationManager();
        this.blurManager = new BlurManager();
        this.hudManager = new HudManager();
        this.configManager = new ConfigManager();
        this.moduleManager = new ModuleManager();
    }

    public static Aquamarine get() {
        if (instance == null) {
            instance = new Aquamarine();
        }
        return instance;
    }

    public static Aquamarine peek() {
        return instance;
    }

    public void finishInit() {
        if (initialized) return;
        configManager.load();
        initialized = true;
    }

    public boolean isInitialized() {
        return initialized;
    }

    public void openClickGui() {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (clickGuiScreen == null) {
            clickGuiScreen = new ClickGuiScreen();
        }
        clickGuiScreen.onOpen();
        mc.setScreen(clickGuiScreen);
    }

    public void onClientTick(MinecraftClient mc) {
        if (!initialized) return;

        // Always sample server TPS even when TPS card itself is hidden (used by CornerInfo)
        TpsModule tpsMod = moduleManager.get(TpsModule.class);
        if (tpsMod != null && !tpsMod.enabled) {
            tpsMod.sampleWorldTick();
        }

        // Poll module keybinds when no text-input screen is open
        if (mc.currentScreen == null && mc.getWindow() != null) {
            for (Module m : moduleManager.all()) {
                if (m.keybind != null && m.keybind.key != GLFW.GLFW_KEY_UNKNOWN && m.keybind.key > 0) {
                    if (m instanceof aquamarine.aquamarine2.client.module.ClickGuiModule) continue;
                    boolean down = InputUtil.isKeyPressed(mc.getWindow(), m.keybind.key);
                    boolean wasDown = keyLatch.getOrDefault(m, false);
                    if (down && !wasDown) {
                        m.toggle();
                        configManager.markDirty();
                    }
                    keyLatch.put(m, down);
                }
            }
        }

        for (Module m : moduleManager.all()) {
            if (m.enabled) {
                m.onClientTick();
            }
        }
        configManager.tickSave();
    }

    /**
     * Pure OpenGL 3.2 Core post-blit overlay pass.
     */
    public void onRenderFrame() {
        Time.update();
        MinecraftClient mc = MinecraftClient.getInstance();
        boolean guiOpen = mc.currentScreen instanceof ClickGuiScreen;
        boolean inWorld = mc.world != null;
        if (!guiOpen && !inWorld) return;

        ThemeSettings ts = themeManager.settings();
        if (ts.blur && (guiOpen || (inWorld && ts.hudBlur && !mc.options.hudHidden))) {
            blurManager.captureAndBlur(ts.blurRadius);
        }

        Renderer.beginFrame();
        try {
            if (guiOpen && mc.currentScreen instanceof ClickGuiScreen gui) {
                gui.renderCustomGl();
            } else if (inWorld && !mc.options.hudHidden) {
                hudManager.render(false, -1, -1);
            }

            NotificationsModule notifMod = moduleManager.get(NotificationsModule.class);
            if (notifMod == null || notifMod.enabled) {
                notificationManager.render();
            }
        } finally {
            Renderer.endFrame();
        }
    }

    public ThemeManager themes() { return themeManager; }
    public FontManager fonts() { return fontManager; }
    public ModuleManager modules() { return moduleManager; }
    public NotificationManager notifications() { return notificationManager; }
    public BlurManager blur() { return blurManager; }
    public ConfigManager config() { return configManager; }
    public HudManager hud() { return hudManager; }
}
