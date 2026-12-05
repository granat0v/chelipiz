package aquamarine.aquamarine2.client.module;

import aquamarine.aquamarine2.client.render.SpriteAtlas;
import aquamarine.aquamarine2.client.util.I18nClient;

/**
 * Represents the 8 circular dock pages in Aquamarine's ClickGUI.
 * The first 4 are functional gameplay/visual module categories; the next 4 are dedicated client studio pages.
 */
public enum Category {
    COMBAT("Бой", "Combat", SpriteAtlas.Icon.COMBAT, true),
    MOVEMENT("Движение", "Movement", SpriteAtlas.Icon.MOVEMENT, true),
    VISUALS("Визуалы", "Visuals", SpriteAtlas.Icon.VISUALS, true),
    PLAYER("Игрок", "Player", SpriteAtlas.Icon.PLAYER, true),
    HUD("HUD", "HUD", SpriteAtlas.Icon.HUD, false),
    THEMES("Темы", "Themes", SpriteAtlas.Icon.THEMES, false),
    CONFIGS("Конфиги", "Configs", SpriteAtlas.Icon.CONFIGS, false),
    SETTINGS("Настройки", "Settings", SpriteAtlas.Icon.SETTINGS, false);

    private final String ru;
    private final String en;
    private final SpriteAtlas.Icon icon;
    private final boolean modulePage;

    Category(String ru, String en, SpriteAtlas.Icon icon, boolean modulePage) {
        this.ru = ru;
        this.en = en;
        this.icon = icon;
        this.modulePage = modulePage;
    }

    public String title() {
        return I18nClient.tr(ru, en);
    }

    public SpriteAtlas.Icon icon() {
        return icon;
    }

    public boolean isModulePage() {
        return modulePage;
    }
}
