package aquamarine.aquamarine2;

import aquamarine.aquamarine2.config.Config;
import aquamarine.aquamarine2.gui.ClickGuiScreen;
import aquamarine.aquamarine2.hud.HudManager;
import aquamarine.aquamarine2.render.FontRenderer;
import aquamarine.aquamarine2.theme.ThemeManager;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.util.Identifier;

/**
 * Aquamarine2 — client-side visual mod.
 * Entry point: registers the ClickGUI keybind; rendering is driven from mixins.
 */
@Environment(EnvType.CLIENT)
public final class Aquamarine2Client implements ClientModInitializer {
    public static final String NAME = "aquamarine2";
    public static Aquamarine2Client instance;

    public KeyBinding guiKey;
    public boolean ready;

    private Config config;
    private ThemeManager themes;
    private HudManager hud;
    private FontRenderer fonts;

    @Override
    public void onInitializeClient() {
        instance = this;

        this.config = Config.load();
        this.themes = new ThemeManager(config);
        this.themes.load();
        this.hud = new HudManager(config);
        this.fonts = new FontRenderer();

        this.guiKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.aquamarine2.clickgui",
                InputUtil.Type.KEYSYM,
                344 /* GLFW_KEY_RIGHT_SHIFT */,
                KeyBinding.Category.create(Identifier.of(NAME, "main"))));

        this.ready = true;
        System.out.println("[aquamarine2] init OK - build v0.3 - custom-GL renderer");
    }

    public Config config() { return config; }
    public ThemeManager themes() { return themes; }
    public HudManager hud() { return hud; }
    public FontRenderer fonts() { return fonts; }

    /** Called from MinecraftClientMixin when the ClickGUI key is pressed. */
    public void handleKeyPoll() {
        MinecraftClient client = MinecraftClient.getInstance();
        while (guiKey.wasPressed()) {
            if (client.currentScreen == null) {
                System.out.println("[aquamarine2] opening ClickGui (keybind poll)");
                client.setScreen(new ClickGuiScreen());
            }
        }
    }

    /** Fonts must be (re)built lazily — AWT is only safe once the game is up. */
    public void ensureFonts() {
        if (fonts != null && !fonts.isBuilt()) {
            fonts.build();
        }
    }

    public static Aquamarine2Client get() {
        return instance;
    }
}
