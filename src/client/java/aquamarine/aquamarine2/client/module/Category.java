package aquamarine.aquamarine2.client.module;

public enum Category {
    HUD("HUD", "layers"),
    VISUAL("Visual", "eye"),
    CLIENT("Client", "gear");

    public final String label;
    public final String icon;

    Category(String label, String icon) {
        this.label = label;
        this.icon = icon;
    }
}
