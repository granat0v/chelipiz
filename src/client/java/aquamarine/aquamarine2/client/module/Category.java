package aquamarine.aquamarine2.client.module;

import aquamarine.aquamarine2.client.render.font.Icons;

public enum Category {
    COMBAT("Бой", Icons.SWORDS),
    MOVEMENT("Движение", Icons.WIND),
    VISUALS("Визуал", Icons.EYE),
    PLAYER("Игрок", Icons.USER),
    WORLD("Мир", Icons.GLOBE),
    CLIENT("Клиент", Icons.SETTINGS);

    private final String title;
    private final int icon;

    Category(String title, int icon) {
        this.title = title;
        this.icon = icon;
    }

    public String title() {
        return title;
    }

    public int icon() {
        return icon;
    }
}
