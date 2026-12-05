package aquamarine.aquamarine2.client;

import aquamarine.aquamarine2.Aquamarine2;
import aquamarine.aquamarine2.client.config.ConfigManager;
import aquamarine.aquamarine2.client.gui.ClickGuiScreen;
import aquamarine.aquamarine2.client.hud.HudEditorScreen;
import aquamarine.aquamarine2.client.hud.HudManager;
import aquamarine.aquamarine2.client.module.ModuleManager;
import aquamarine.aquamarine2.client.theme.ThemeManager;
import aquamarine.aquamarine2.client.util.FriendManager;
import aquamarine.aquamarine2.client.util.TpsTracker;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.util.Identifier;
import org.lwjgl.glfw.GLFW;

public final class Aquamarine2Client implements ClientModInitializer {
    public static Aquamarine2Client INSTANCE;

    private ThemeManager themes;
    private ModuleManager modules;
    private HudManager hud;
    private ConfigManager configs;
    private ClickGuiScreen clickGui;

    private KeyBinding openGuiKey;
    private KeyBinding openHudEditorKey;

    @Override
    public void onInitializeClient() {
        INSTANCE = this;

        FriendManager.load();
        this.themes = new ThemeManager();
        this.themes.loadCustomThemes();
        this.modules = new ModuleManager();
        this.hud = new HudManager();
        this.clickGui = new ClickGuiScreen();
        this.configs = new ConfigManager();
        this.configs.loadActive();

        KeyBinding.Category keyCategory = KeyBinding.Category.create(Identifier.of(Aquamarine2.MOD_ID, "general"));
        this.openGuiKey = KeyBindingHelper.registerKeyBinding(
                new KeyBinding("key.aquamarine2.open_gui", GLFW.GLFW_KEY_RIGHT_SHIFT, keyCategory)
        );
        this.openHudEditorKey = KeyBindingHelper.registerKeyBinding(
                new KeyBinding("key.aquamarine2.hud_editor", GLFW.GLFW_KEY_H, keyCategory)
        );

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openGuiKey.wasPressed()) {
                if (client.currentScreen instanceof ClickGuiScreen) {
                    client.setScreen(null);
                } else {
                    client.setScreen(clickGui);
                }
            }
            while (openHudEditorKey.wasPressed()) {
                if (client.currentScreen instanceof HudEditorScreen) {
                    client.setScreen(null);
                } else {
                    client.setScreen(new HudEditorScreen());
                }
            }
            modules.onTick();
        });

        ClientPlayConnectionEvents.JOIN.register((handler, sender, client) -> TpsTracker.reset());

        Aquamarine2.LOGGER.info("{} {} initialized (52+ themes, custom GPU shader UI, 24 modules, 13 HUD widgets)",
                Aquamarine2.CLIENT_NAME, Aquamarine2.CLIENT_VERSION);
    }

    public ThemeManager themes() {
        return themes;
    }

    public ModuleManager modules() {
        return modules;
    }

    public HudManager hud() {
        return hud;
    }

    public ConfigManager configs() {
        return configs;
    }

    public ClickGuiScreen clickGui() {
        return clickGui;
    }

    public KeyBinding openGuiKey() {
        return openGuiKey;
    }
}
