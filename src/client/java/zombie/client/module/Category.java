package zombie.client.module;

import zombie.client.render.font.Icons;

public enum Category {
    COMBAT("Combat", Icons.SWORD),
    MOVEMENT("Movement", Icons.RUN),
    VISUALS("Visuals", Icons.EYE),
    PLAYER("Player", Icons.USER),
    CLIENT("Client", Icons.SETTINGS);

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
