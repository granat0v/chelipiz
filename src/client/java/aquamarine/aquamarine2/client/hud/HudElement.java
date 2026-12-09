package aquamarine.aquamarine2.client.hud;

import aquamarine.aquamarine2.client.module.setting.BoolSetting;
import aquamarine.aquamarine2.client.module.setting.ModeSetting;
import aquamarine.aquamarine2.client.module.setting.NumberSetting;
import aquamarine.aquamarine2.client.module.setting.Setting;
import aquamarine.aquamarine2.client.render.Canvas;
import aquamarine.aquamarine2.client.ui.anim.Anim;
import aquamarine.aquamarine2.client.ui.anim.Spring;
import net.minecraft.client.gui.DrawContext;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Draggable HUD block. The position is stored as a fraction of the free space on each axis
 * (0 = touching the left/top margin, 1 = touching the right/bottom margin), so an element keeps
 * its corner when the window or its own size changes, and a centered element stays centered.
 * <p>
 * Every element owns its settings (shown in the editor panel, on the HUD page and saved in the
 * layout and in configs): a scale, and where the element supports them a view (whole, semi-split,
 * split) and an animated header.
 */
public abstract class HudElement {
    public static final float MARGIN = 6f;

    public static final String VIEW_FULL = "Цельный";
    public static final String VIEW_SEMI = "Полураздельный";
    public static final String VIEW_SPLIT = "Раздельный";

    public static final String ICONS_AUTO = "Авто";
    public static final String ICONS_LEFT = "Слева";
    public static final String ICONS_RIGHT = "Справа";

    /** How the element is cut into surfaces. */
    public enum View { FULL, SEMI, SPLIT }

    private final String id;
    private final String title;
    private final int icon;
    private final float defaultX;
    private final float defaultY;

    float fx;
    float fy;

    private final List<Setting<?>> settings = new ArrayList<>();
    /** Whether the block is on; listed under the element's own name in the general HUD settings. */
    final BoolSetting shown;
    protected final NumberSetting scale = new NumberSetting("Масштаб", 100, 50, 200, 5, "%");
    protected ModeSetting view;
    protected BoolSetting header;
    /** Side of the icon column in the semi-split view; set by dragging the column in the open chat. */
    protected ModeSetting iconSide;

    /** Measured size of the current frame in logical units, before {@link #scale()}. */
    protected float width;
    protected float height;

    /** Fades the whole element when it has nothing to show. */
    final Anim presence = new Anim(0f, 10f);
    /** Editor hover highlight. */
    final Anim hover = new Anim(0f, 16f);
    /** Lifted while dragged in the editor. */
    final Anim lift = new Anim(0f, 14f);
    /** On-screen position: springs, so the block trails the cursor and settles with a little give. */
    final Spring drawX = new Spring(0f, 260f, 32f);
    final Spring drawY = new Spring(0f, 260f, 32f);
    boolean placed;
    private final Anim shownScale = new Anim(1f, 14f);
    /** The header plays its intro again whenever the element comes back. */
    protected final HudHeader headerView = new HudHeader();

    protected HudElement(String id, String title, int icon, float defaultX, float defaultY) {
        this.id = id;
        this.title = title;
        this.icon = icon;
        this.defaultX = defaultX;
        this.defaultY = defaultY;
        this.fx = defaultX;
        this.fy = defaultY;
        this.shown = new BoolSetting(title, true);
    }

    protected <S extends Setting<?>> S add(S setting) {
        settings.add(setting);
        return setting;
    }

    /** Adds the view setting; {@code semi} enables the in-between view. */
    protected void views(boolean semi, String fallback) {
        view = semi ? add(new ModeSetting("Вид", fallback, VIEW_FULL, VIEW_SEMI, VIEW_SPLIT))
                : add(new ModeSetting("Вид", fallback, VIEW_FULL, VIEW_SPLIT));
    }

    /** Adds the header switch. */
    protected BoolSetting headerSetting(boolean on) {
        header = add(new BoolSetting("Заголовок", on));
        return header;
    }

    /** Adds the setting for the side of the icon column, shown with the semi-split view. */
    protected void iconSideSetting() {
        iconSide = add(new ModeSetting("Колонка иконок", ICONS_AUTO, ICONS_AUTO, ICONS_LEFT, ICONS_RIGHT));
        iconSide.visibleWhen(() -> view() == View.SEMI);
    }

    /**
     * Whether list rows put their icons on the right: in the semi-split view the side the icon column
     * was dragged to, otherwise (and on "auto") {@code auto}, the screen side the block is on.
     */
    protected boolean iconsRight(boolean auto) {
        if (iconSide != null && view() == View.SEMI) {
            if (iconSide.is(ICONS_LEFT)) {
                return false;
            }
            if (iconSide.is(ICONS_RIGHT)) {
                return true;
            }
        }
        return auto;
    }

    /** Stores the side the icon column was dropped on. */
    protected void dropIconSide(Boolean right) {
        if (right != null && iconSide != null) {
            iconSide.set(right ? ICONS_RIGHT : ICONS_LEFT);
            HudManager.save();
        }
    }

    /** Element settings in display order, the scale last. */
    public List<Setting<?>> settings() {
        List<Setting<?>> all = new ArrayList<>(settings);
        all.add(scale);
        return Collections.unmodifiableList(all);
    }

    public BoolSetting shownSetting() {
        return shown;
    }

    public View view() {
        if (view == null) {
            return View.FULL;
        }
        return switch (view.get()) {
            case VIEW_SEMI -> View.SEMI;
            case VIEW_SPLIT -> View.SPLIT;
            default -> View.FULL;
        };
    }

    /** Next view in the list, used by the quick switch in the editor. Returns false without views. */
    boolean cycleView() {
        if (view == null) {
            return false;
        }
        List<String> modes = view.modes();
        view.set(modes.get((modes.indexOf(view.get()) + 1) % modes.size()));
        return true;
    }

    public boolean headerOn() {
        return header != null && header.enabled();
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
        return shown.enabled();
    }

    public void setVisible(boolean value) {
        shown.set(value);
    }

    /** Current (animated) scale factor. */
    public float scale() {
        return shownScale.get();
    }

    void updateScale(float dt) {
        shownScale.update(dt, (float) (scale.get() / 100.0));
    }

    float targetScale() {
        return (float) (scale.get() / 100.0);
    }

    /** Size on screen. */
    float boxW() {
        return width * scale();
    }

    float boxH() {
        return height * scale();
    }

    /** Screen-space rectangle {x, y, w, h} of the block as currently drawn. */
    public float[] bounds() {
        return new float[]{drawX.get(), drawY.get(), boxW(), boxH()};
    }

    void resetPosition() {
        fx = defaultX;
        fy = defaultY;
        shown.set(true);
    }

    public void resetSettings() {
        for (Setting<?> setting : settings()) {
            setting.reset();
        }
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

    /** Draws the element with its box at (x, y), in unscaled units. */
    protected abstract void render(Canvas c, HudFrame frame, float x, float y);

    float targetX(float screenW) {
        float f = fixedPosition() ? defaultX : fx;
        return MARGIN + f * Math.max(0f, screenW - MARGIN * 2f - boxW());
    }

    float targetY(float screenH) {
        float f = fixedPosition() ? defaultY : fy;
        return MARGIN + f * Math.max(0f, screenH - MARGIN * 2f - boxH());
    }

    /** Whether the block can be picked by the layout editor inside the open chat (not the chat itself). */
    protected boolean editableInChat() {
        return true;
    }

    /**
     * Left click on the block while the chat is open, in local units: blocks with their own controls
     * (the media player) take it here, otherwise the layout editor gets it. Return true when used.
     */
    protected boolean click(float lx, float ly) {
        return false;
    }

    /**
     * The left button has been held still on the block for a moment (open chat): blocks with parts
     * that can be rearranged take the gesture here; then {@link #clickDrag} and {@link #clickRelease}
     * follow. Return false to leave it to the layout editor.
     */
    protected boolean hold(float lx, float ly) {
        return false;
    }

    /** The mouse moved with the button held after {@link #click} returned true. */
    protected void clickDrag(float lx, float ly) {
    }

    /** The button was released after {@link #click} returned true; NaN coordinates mean the gesture was cancelled. */
    protected void clickRelease(float lx, float ly) {
    }

    /** Whether a control sits under this local point, for the cursor and to keep the editor outline away. */
    protected boolean overControl(float lx, float ly) {
        return false;
    }

    /** Whether the block takes the mouse at this local point (blocks with empty room in their box say no there). */
    protected boolean hit(float lx, float ly) {
        return true;
    }

    /** Whether a plain left click in the editor switches the view (the chat would rather keep it). */
    protected boolean cycleOnClick() {
        return true;
    }

    /** Converts a screen point (logical units) to the block's local units. */
    public float localX(float sx) {
        return (sx - drawX.get()) / Math.max(0.01f, scale());
    }

    public float localY(float sy) {
        return (sy - drawY.get()) / Math.max(0.01f, scale());
    }

    /** Converts local units back to the screen. */
    public float screenX(float lx) {
        return drawX.get() + lx * scale();
    }

    public float screenY(float ly) {
        return drawY.get() + ly * scale();
    }

    /** Blocks with a fixed place (the hotbar) can be resized and set up but not moved. */
    protected boolean fixedPosition() {
        return false;
    }

    boolean movable() {
        return !fixedPosition();
    }

    void setFromPosition(float x, float y, float screenW, float screenH) {
        if (fixedPosition()) {
            return;
        }
        float freeX = Math.max(1f, screenW - MARGIN * 2f - boxW());
        float freeY = Math.max(1f, screenH - MARGIN * 2f - boxH());
        fx = Math.max(0f, Math.min(1f, (x - MARGIN) / freeX));
        fy = Math.max(0f, Math.min(1f, (y - MARGIN) / freeY));
    }

    /**
     * Vanilla pieces drawn on top of the panel (items, faces, entity models), in local units: the
     * matrix maps them like {@link #draw} does; {@link HudFrame#gx}/{@link HudFrame#gy} convert local
     * coordinates for the calls that ignore the matrix. Called after layout, before the panels.
     */
    protected void drawVanilla(DrawContext context, HudFrame frame) {
    }

    /**
     * Pieces drawn after the game's GUI pass, on top of the vanilla items (stack counts, durability),
     * in the same local units as {@link #render}. Only called while no screen covers the HUD.
     */
    protected void renderOver(Canvas c, HudFrame frame, float x, float y) {
    }

    void drawOver(Canvas c, HudFrame frame) {
        float k = scale() * (1f + 0.035f * lift.get()) * entrance();
        float gx = drawX.get() - (k - scale()) * width * 0.5f;
        float gy = drawY.get() - (k - scale()) * height * 0.5f;
        c.pushTransform(gx, gy, k);
        renderOver(c, frame, 0f, 0f);
        c.popTransform();
    }

    void vanilla(DrawContext context, HudFrame frame, float g) {
        float k = scale() * (1f + 0.035f * lift.get()) * entrance();
        float x = drawX.get() - (k - scale()) * width * 0.5f;
        float y = drawY.get() - (k - scale()) * height * 0.5f;
        frame.vx = x * g;
        frame.vy = y * g;
        frame.vk = k * g;
        context.getMatrices().pushMatrix();
        context.getMatrices().translate(x * g, y * g);
        context.getMatrices().scale(k * g, k * g);
        drawVanilla(context, frame);
        context.getMatrices().popMatrix();
    }

    /**
     * Blocks come and go with a short settle instead of a bare fade: they grow from 95% while fading in (and
     * shrink back while fading out), around their center, so nothing pops at the threshold of the fade.
     */
    float entrance() {
        float p = Math.max(0f, Math.min(1f, presence.get()));
        float e = 1f - (1f - p) * (1f - p) * (1f - p);
        return 0.95f + 0.05f * e;
    }

    /** Opacity for the current presence: a smooth curve, so the fade neither starts nor ends abruptly. */
    float opacity() {
        float p = Math.max(0f, Math.min(1f, presence.get()));
        return p * p * (3f - 2f * p);
    }

    /** Draws at the current spring position with the element's scale. */
    void draw(Canvas c, HudFrame frame) {
        float k = scale() * (1f + 0.035f * lift.get()) * entrance();
        float x = drawX.get();
        float y = drawY.get();
        // lifted blocks grow around their center
        float gx = x - (k - scale()) * width * 0.5f;
        float gy = y - (k - scale()) * height * 0.5f;
        c.pushTransform(gx, gy, k);
        render(c, frame, 0f, 0f);
        c.popTransform();
    }
}
