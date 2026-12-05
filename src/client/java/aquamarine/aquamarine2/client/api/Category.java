package aquamarine.aquamarine2.client.api;

/**
 * Functional module groups shown as icons in the dock. Only categories that contain
 * at least one module are displayed, so the dock never shows an empty group.
 */
public enum Category {
    COMBAT("C", "Combat"),
    MOVEMENT("M", "Movement"),
    PLAYER("P", "Player"),
    RENDER("R", "Render"),
    HUD("H", "HUD"),
    MISC("X", "Misc"),
    THEME("T", "Themes");

    public final String icon;
    public final String label;

    Category(String icon, String label) {
        this.icon = icon;
        this.label = label;
    }
}
