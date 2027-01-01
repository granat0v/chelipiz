package zombie.client.aqua.hud;

import zombie.client.module.setting.BoolSetting;
import zombie.client.aqua.render.MathUtil;

import java.util.function.BooleanSupplier;

/**
 * Stores normalized anchor coordinates, live rendered bounds, header icon, and physical spring/tilt inertia
 * for one draggable HUD element.
 */
public final class HudPanelBox {
    private final String id;
    private final String englishTitle;
    private final String headerIcon;
    private final BooleanSupplier enabledSupplier;
    private final BoolSetting headerSetting;
    private final float defaultNormX;
    private final float defaultNormY;

    private float normX;
    private float normY;

    /** Per-element scale from the HUD editor (1.0 = default size). */
    private float scale = 1.0f;

    private float lastX;
    private float lastY;
    private float lastW;
    private float lastH;

    // Physical drag spring & velocity-driven tilt inertia
    private float physicsX = Float.NaN;
    private float physicsY = Float.NaN;
    private float tiltRadians = 0.0f;
    private float dragScaleAnim = 0.0f;

    private float presenceAnim = 0.0f;
    private float headerAnim = 1.0f;

    public HudPanelBox(
            String id,
            String englishTitle,
            String headerIcon,
            BoolSetting enabledSetting,
            BoolSetting headerSetting,
            float defaultNormX,
            float defaultNormY
    ) {
        this(id, englishTitle, headerIcon, enabledSetting::getValue, headerSetting, defaultNormX, defaultNormY);
    }

    public HudPanelBox(
            String id,
            String englishTitle,
            String headerIcon,
            BooleanSupplier enabledSupplier,
            BoolSetting headerSetting,
            float defaultNormX,
            float defaultNormY
    ) {
        this.id = id;
        this.englishTitle = englishTitle;
        this.headerIcon = headerIcon;
        this.enabledSupplier = enabledSupplier;
        this.headerSetting = headerSetting;
        this.defaultNormX = defaultNormX;
        this.defaultNormY = defaultNormY;
        this.normX = defaultNormX;
        this.normY = defaultNormY;
        this.headerAnim = (headerSetting == null || headerSetting.getValue()) ? 1.0f : 0.0f;
    }

    public String getId() {
        return id;
    }

    public String getEnglishTitle() {
        return englishTitle;
    }

    public String getHeaderIcon() {
        return headerIcon;
    }

    public boolean isEnabled() {
        return enabledSupplier.getAsBoolean();
    }

    public BoolSetting getHeaderSetting() {
        return headerSetting;
    }

    public boolean isHeaderEnabled() {
        return headerSetting != null && headerSetting.getValue();
    }

    public void toggleHeader() {
        if (headerSetting != null) {
            headerSetting.toggle();
        }
    }

    public float getNormX() {
        return normX;
    }

    public void setNormX(float normX) {
        this.normX = MathUtil.clamp(normX, 0.0f, 1.0f);
    }

    public float getNormY() {
        return normY;
    }

    public void setNormY(float normY) {
        this.normY = MathUtil.clamp(normY, 0.0f, 1.0f);
    }

    public float getScale() {
        return scale;
    }

    public void setScale(float scale) {
        this.scale = MathUtil.clamp(scale, 0.45f, 1.6f);
    }

    public void resetPosition() {
        this.normX = defaultNormX;
        this.normY = defaultNormY;
        this.physicsX = Float.NaN;
        this.physicsY = Float.NaN;
        this.tiltRadians = 0.0f;
    }

    public float resolveX(float screenW, float width) {
        float free = Math.max(0.0f, screenW - width - 12.0f);
        return 6.0f + free * normX;
    }

    public float resolveY(float screenH, float height) {
        float free = Math.max(0.0f, screenH - height - 12.0f);
        return 6.0f + free * normY;
    }

    /**
     * Steps spring position & physical tilt inertia based on target pixel position and active drag state.
     */
    public void stepPhysics(float targetX, float targetY, boolean activelyDragged, boolean smooth, float dt) {
        if (Float.isNaN(physicsX) || Float.isNaN(physicsY) || !smooth) {
            physicsX = targetX;
            physicsY = targetY;
            tiltRadians = 0.0f;
            dragScaleAnim = activelyDragged ? 1.0f : 0.0f;
            return;
        }

        float prevX = physicsX;
        float followSpeed = activelyDragged ? 24.0f : 18.0f;
        physicsX = MathUtil.approach(physicsX, targetX, followSpeed, dt);
        physicsY = MathUtil.approach(physicsY, targetY, followSpeed, dt);

        float vx = (physicsX - prevX) / Math.max(0.004f, dt);
        float targetTilt = activelyDragged ? MathUtil.clamp(vx * 0.00024f, -0.115f, 0.115f) : 0.0f;
        tiltRadians = MathUtil.approach(tiltRadians, targetTilt, activelyDragged ? 15.0f : 12.0f, dt);
        dragScaleAnim = MathUtil.approach(dragScaleAnim, activelyDragged ? 1.0f : 0.0f, 14.0f, dt);
    }

    public float getPhysicsX() {
        return physicsX;
    }

    public float getPhysicsY() {
        return physicsY;
    }

    public float getTiltRadians() {
        return tiltRadians;
    }

    public float getDragScaleAnim() {
        return dragScaleAnim;
    }

    public void setPositionFromPixels(float px, float py, float screenW, float screenH, float width, float height) {
        float freeX = Math.max(1.0f, screenW - width - 12.0f);
        float freeY = Math.max(1.0f, screenH - height - 12.0f);
        this.normX = MathUtil.clamp((px - 6.0f) / freeX, 0.0f, 1.0f);
        this.normY = MathUtil.clamp((py - 6.0f) / freeY, 0.0f, 1.0f);
    }

    public void recordBounds(float x, float y, float w, float h) {
        this.lastX = x;
        this.lastY = y;
        // Bounds are stored at the element's own scale: hit-tests, drags and
        // the editor's resize handle all work in visual (scaled) pixels.
        this.lastW = w * scale;
        this.lastH = h * scale;
        if (w <= 0.5f || h <= 0.5f) {
            this.physicsX = Float.NaN;
            this.physicsY = Float.NaN;
            this.tiltRadians = 0.0f;
        }
    }

    public boolean contains(double mx, double my) {
        return lastW > 1.0f && lastH > 1.0f
                && mx >= lastX && mx <= lastX + lastW
                && my >= lastY && my <= lastY + lastH;
    }

    public float getLastX() {
        return lastX;
    }

    public float getLastY() {
        return lastY;
    }

    public float getLastW() {
        return lastW;
    }

    public float getLastH() {
        return lastH;
    }

    public float getPresenceAnim() {
        return presenceAnim;
    }

    public void setPresenceAnim(float presenceAnim) {
        this.presenceAnim = presenceAnim;
    }

    public float getHeaderAnim() {
        return headerAnim;
    }

    public void setHeaderAnim(float headerAnim) {
        this.headerAnim = headerAnim;
    }
}
