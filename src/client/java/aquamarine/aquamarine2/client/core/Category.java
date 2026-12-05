package aquamarine.aquamarine2.client.core;

/**
 * Module categories shown as pages in the ClickGui.
 */
public enum Category {
    RENDER("Render"),
    PLAYER("Player"),
    MISC("Misc"),
    HUD("HUD");

    public final String title;

    Category(String title) {
        this.title = title;
    }
}
