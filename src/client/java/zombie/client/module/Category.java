package zombie.client.module;

import zombie.client.render.font.Icons;

public enum Category {
    COMBAT("Бой", Icons.SWORD),
    MOVEMENT("Движение", Icons.RUN),
    VISUALS("Визуал", Icons.EYE),
    PLAYER("Игрок", Icons.USER),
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

    /** Archive-style accessors used by the aqua ClickGUI: Russian display name and PNG icon name. */
    public String getDisplayName() {
        return title;
    }

    public String getIcon() {
        return switch (this) {
            case COMBAT -> "swords";
            case MOVEMENT -> "boot_run";
            case VISUALS -> "eye";
            case PLAYER -> "user";
            case CLIENT -> "sliders_horizontal";
        };
    }

    /** The CLIENT section is pinned at the bottom of the archive sidebar. */
    public boolean isSystemSection() {
        return this == CLIENT;
    }
}
