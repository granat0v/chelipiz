package aquamarine.aquamarine2.client.ui.mainmenu;

import aquamarine.aquamarine2.client.module.impl.MainMenu;
import net.minecraft.client.MinecraftClient;
import net.minecraft.text.StyleSpriteSource;
import net.minecraft.util.Identifier;

import java.util.HashMap;
import java.util.Map;

/**
 * The look of every vanilla menu (options, worlds, servers, the menus of other mods): the game keeps drawing its own
 * screens with all their logic, only the sprites of buttons, sliders, fields, checkboxes, tabs and scroll bars, the
 * list backgrounds and separators and the font are ours. Swapped at draw time, so the "Custom menus" switch works
 * at once and nothing of the resource packs is touched.
 */
public final class MenuSkin {
    private static final Map<Identifier, Identifier> SPRITES = new HashMap<>();
    private static final Map<Identifier, Identifier> TEXTURES = new HashMap<>();
    private static final StyleSpriteSource.Font FONT = new StyleSpriteSource.Font(Identifier.of("aquamarine2", "ui"));

    static {
        for (String name : new String[]{"button", "button_highlighted", "button_disabled", "slider", "slider_highlighted",
                "slider_handle", "slider_handle_highlighted", "text_field", "text_field_highlighted", "checkbox",
                "checkbox_highlighted", "checkbox_selected", "checkbox_selected_highlighted", "scroller",
                "scroller_background", "tab", "tab_highlighted", "tab_selected", "tab_selected_highlighted", "locked_button", "locked_button_highlighted",
                "locked_button_disabled", "unlocked_button", "unlocked_button_highlighted", "unlocked_button_disabled"}) {
            SPRITES.put(Identifier.ofVanilla("widget/" + name), Identifier.of("aquamarine2", "menu/" + name));
        }
        texture("menu_list_background", "list_background");
        texture("inworld_menu_list_background", "list_background");
        texture("menu_background", "background");
        texture("inworld_menu_background", "background");
        texture("header_separator", "header_separator");
        texture("inworld_header_separator", "header_separator");
        texture("footer_separator", "footer_separator");
        texture("inworld_footer_separator", "footer_separator");
    }

    private static void texture(String vanilla, String ours) {
        TEXTURES.put(Identifier.ofVanilla("textures/gui/" + vanilla + ".png"),
                Identifier.of("aquamarine2", "textures/gui/menu/" + ours + ".png"));
    }

    private MenuSkin() {
    }

    public static boolean on() {
        return MainMenu.skinOn();
    }

    public static Identifier sprite(Identifier id) {
        if (id == null || !on() || aquamarine.aquamarine2.client.ui.menu.MenuChrome.dropsSprite(id)) {
            return id;
        }
        Identifier ours = SPRITES.get(id);
        return ours != null ? ours : id;
    }

    public static Identifier texture(Identifier id) {
        if (id == null || !on() || aquamarine.aquamarine2.client.ui.menu.MenuChrome.dropsTexture(id)) {
            return id;
        }
        Identifier ours = TEXTURES.get(id);
        return ours != null ? ours : id;
    }

    private static Object lastScreen;
    private static boolean lastMenu;

    /** In a world only the pause menu and the option screens are menus; signs, books and inventories are not. */
    public static boolean menuInWorld(net.minecraft.client.gui.screen.Screen screen) {
        if (screen != lastScreen) {
            lastScreen = screen;
            String name = screen.getClass().getName();
            lastMenu = screen instanceof net.minecraft.client.gui.screen.GameMenuScreen
                    || screen instanceof net.minecraft.client.gui.screen.option.GameOptionsScreen
                    || screen instanceof net.minecraft.client.gui.screen.option.OptionsScreen
                    || screen instanceof net.minecraft.client.gui.screen.StatsScreen
                    || screen instanceof net.minecraft.client.gui.screen.OpenToLanScreen
                    // These option subpages are independent Screen subclasses in some Minecraft versions.
                    || name.startsWith("net.minecraft.client.gui.screen.option.")
                    || name.startsWith("net.minecraft.client.gui.screen.pack.");
        }
        return lastMenu;
    }

    /**
     * Text of the menus in our font: everything outside a world (only menus draw text there), and in a world the
     * pause menu and the option screens (they blur the world behind them). Chat, signs, books and the HUD keep the
     * default font.
     */
    public static StyleSpriteSource font(StyleSpriteSource source) {
        if (source != StyleSpriteSource.DEFAULT && !StyleSpriteSource.DEFAULT.equals(source)) {
            return source;
        }
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc == null || !on() || mc.world != null && !menuInWorld(mc.currentScreen)) {
            return source;
        }
        return FONT;
    }
}
