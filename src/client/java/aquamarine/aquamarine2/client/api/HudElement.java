package aquamarine.aquamarine2.client.api;

import aquamarine.aquamarine2.client.api.settings.ModeSetting;
import aquamarine.aquamarine2.client.util.Anim;
import aquamarine.aquamarine2.client.util.Maths;

public abstract class HudElement extends Module {

    public enum Anchor {
        TOP_LEFT("Top-Left"),
        TOP_CENTER("Top-Center"),
        TOP_RIGHT("Top-Right"),
        BOTTOM_LEFT("Bottom-Left"),
        BOTTOM_CENTER("Bottom-Center"),
        BOTTOM_RIGHT("Bottom-Right"),
        FREE("Free");

        public final String label;
        Anchor(String label) { this.label = label; }
    }

    public final ModeSetting anchorSetting;
    public float x, y, width, height;
    public float freeX = -1f, freeY = -1f; // Normalized 0..1 when Anchor.FREE
    private final Anim visibility = new Anim(0f);

    public HudElement(String name, Anchor defaultAnchor) {
        this(name, defaultAnchor, "");
    }

    public HudElement(String name, Anchor defaultAnchor, String description) {
        super(name, Category.HUD, description);
        this.anchorSetting = new ModeSetting("Anchor", defaultAnchor.label,
            "Top-Left", "Top-Center", "Top-Right", "Bottom-Left", "Bottom-Center", "Bottom-Right", "Free");
        addSetting(anchorSetting);
    }

    public Anchor anchor() {
        String v = anchorSetting.get();
        for (Anchor a : Anchor.values()) {
            if (a.label.equalsIgnoreCase(v)) return a;
        }
        return Anchor.TOP_LEFT;
    }

    public void setFreePosition(float px, float py, float screenW, float screenH) {
        anchorSetting.set("Free");
        this.freeX = Maths.clamp(px / Math.max(1f, screenW - width), 0f, 1f);
        this.freeY = Maths.clamp(py / Math.max(1f, screenH - height), 0f, 1f);
        this.x = px;
        this.y = py;
    }

    public float visibilityAlpha(float speed) {
        visibility.setTarget(enabled ? 1f : 0f);
        return visibility.update(speed);
    }

    public abstract void measure();
    public abstract void renderHud(float alpha);
}
