package zombie.client.ui.clickgui;

import zombie.client.render.Canvas;
import zombie.client.ui.anim.Easing;

/**
 * One page of the ClickGui. The screen owns scrolling and transitions; a page lays out and draws
 * its content inside the given column and reports how tall that content is.
 */
abstract class Page {
    abstract String title();

    abstract int icon();

    /** Small number next to the title, or null. */
    String counter() {
        return null;
    }

    /**
     * Draws the content with its top at {@code y} (already shifted by the scroll offset).
     * Returns the full content height.
     */
    abstract float render(Canvas c, float x, float y, float w, float viewH, float mx, float my, float dt, boolean live);

    boolean mouseClicked(float mx, float my, int button) {
        return false;
    }

    void mouseDragged(float mx, float my) {
    }

    void mouseReleased() {
    }

    boolean keyPressed(int key, boolean ctrl) {
        return false;
    }

    boolean charTyped(String text) {
        return false;
    }

    /** True while the page wants every key press, for example while a key is being bound. */
    boolean capturesKeys() {
        return false;
    }

    /** Pointer cursor over clickable things. */
    boolean wantsPointer(float mx, float my) {
        return false;
    }

    /** True once after the page switched to different content that should start at the top. */
    boolean takeScrollReset() {
        return false;
    }

    /** The screen is about to leave this page. */
    void hidden() {
    }

    private float revealProgress = 1f;

    final float revealProgress() {
        return revealProgress;
    }

    final void revealProgress(float value) {
        revealProgress = Easing.clamp01(value);
    }

    final void updateReveal(float dt) {
        if (revealProgress < 1f) {
            revealProgress = Math.min(1f, revealProgress + dt / 0.48f);
        }
    }
}
