package aquamarine.aquamarine2.client.hud;

import aquamarine.aquamarine2.client.render.Canvas;
import aquamarine.aquamarine2.client.ui.anim.Anim;

/**
 * Draggable HUD block. The position is stored as a fraction of the free space on each axis
 * (0 = touching the left/top margin, 1 = touching the right/bottom margin), so an element keeps
 * its corner when the window or its own size changes, and a centered element stays centered.
 */
public abstract class HudElement {
    public static final float MARGIN = 6f;

    private final String id;
    private final String title;
    private final int icon;
    private final float defaultX;
    private final float defaultY;

    float fx;
    float fy;
    boolean visible = true;

    /** Measured size of the current frame in logical units. */
    protected float width;
    protected float height;

    /** Fades the whole element when it has nothing to show. */
    final Anim presence = new Anim(0f, 10f);
    /** Editor hover highlight. */
    final Anim hover = new Anim(0f, 16f);
    /** Smoothed on-screen position, follows snapping and resizing. */
    final Anim drawX = new Anim(Float.NaN, 30f);
    final Anim drawY = new Anim(Float.NaN, 30f);

    protected HudElement(String id, String title, int icon, float defaultX, float defaultY) {
        this.id = id;
        this.title = title;
        this.icon = icon;
        this.defaultX = defaultX;
        this.defaultY = defaultY;
        this.fx = defaultX;
        this.fy = defaultY;
    }

    public String id() {
        return id;
    }

    public String title() {
        return title;
    }

    public int icon() {
        return icon;
    }

    public boolean visible() {
        return visible;
    }

    public void setVisible(boolean value) {
        visible = value;
    }

    void resetPosition() {
        fx = defaultX;
        fy = defaultY;
        visible = true;
    }

    /** True when the element sits in the right half, so lists grow toward the screen edge. */
    protected boolean alignRight() {
        return fx > 0.5f;
    }

    /** True when the element sits in the bottom half, so stacks grow upward. */
    protected boolean alignBottom() {
        return fy > 0.5f;
    }

    /** Whether there is real content; in the editor elements always render a preview instead. */
    protected abstract boolean hasContent(HudFrame frame);

    /**
     * Updates animations and sets {@link #width} / {@link #height}. Called every frame,
     * also while the element is hidden, so values never jump when it reappears.
     */
    protected abstract void layout(HudFrame frame);

    /** Draws the element with its box at (x, y). */
    protected abstract void render(Canvas c, HudFrame frame, float x, float y);

    float targetX(float screenW) {
        return MARGIN + fx * Math.max(0f, screenW - MARGIN * 2f - width);
    }

    float targetY(float screenH) {
        return MARGIN + fy * Math.max(0f, screenH - MARGIN * 2f - height);
    }

    void setFromPosition(float x, float y, float screenW, float screenH) {
        float freeX = Math.max(1f, screenW - MARGIN * 2f - width);
        float freeY = Math.max(1f, screenH - MARGIN * 2f - height);
        fx = Math.max(0f, Math.min(1f, (x - MARGIN) / freeX));
        fy = Math.max(0f, Math.min(1f, (y - MARGIN) / freeY));
    }
}
