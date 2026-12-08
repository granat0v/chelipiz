package aquamarine.aquamarine2.client.module.impl.visual;

import aquamarine.aquamarine2.client.module.Category;
import aquamarine.aquamarine2.client.module.Module;
import aquamarine.aquamarine2.client.render.fx.FxOverlay;
import aquamarine.aquamarine2.client.render.fx.WorldFx;
import aquamarine.aquamarine2.client.module.setting.ColorSetting;
import aquamarine.aquamarine2.client.module.setting.ModeSetting;
import aquamarine.aquamarine2.client.ui.Theme;
import aquamarine.aquamarine2.client.fxutil.ColorUtil;
import net.minecraft.entity.Entity;

/**
 * Base of the visual effects: hooks into the batched world pass ({@link WorldFx}) and the screen overlay
 * ({@link FxOverlay}), and gives every effect the same colour choice (theme gradient, custom pair, rainbow).
 */
public abstract class VisualModule extends Module implements WorldFx.Source, FxOverlay.Source {
    public final ModeSetting colors;
    public final ColorSetting color1;
    public final ColorSetting color2;

    protected VisualModule(String name, String description) {
        this(name, description, true);
    }

    protected VisualModule(String name, String description, boolean withColors) {
        this(name, description, Category.VISUALS, withColors);
    }

    protected VisualModule(String name, String description, Category category) {
        this(name, description, category, true);
    }

    protected VisualModule(String name, String description, Category category, boolean withColors) {
        super(name, description, category);
        if (withColors) {
            colors = add(new ModeSetting("Colours", "Theme", "Theme", "Custom", "Rainbow")
                    .describe("Theme: the client accent gradient. Custom: your two colours. Rainbow: cycling hues"));
            color1 = add(new ColorSetting("Colour 1", 0xFF4FE3C1, false).visibleWhen(() -> colors.is("Custom")));
            color2 = add(new ColorSetting("Colour 2", 0xFF5B8CFF, false).visibleWhen(() -> colors.is("Custom")));
        } else {
            colors = null;
            color1 = null;
            color2 = null;
        }
        WorldFx.register(this);
        FxOverlay.register(this);
    }

    // ------------------------------------------------------------------ hooks

    @Override
    public boolean fxActive() {
        return isEnabled() && mc.world != null;
    }

    @Override
    public void renderFx(float tickDelta) {
    }

    @Override
    public boolean overlayActive() {
        return false;
    }

    @Override
    public void renderOverlay(float width, float height, float tickDelta) {
    }

    // ------------------------------------------------------------------ colours

    /** While non-zero, every colour of this module is the friend colour (set around drawing a friend). */
    protected int friendTint;

    /** First colour (opaque). */
    public int colorA() {
        if (friendTint != 0) {
            return friendTint | 0xFF000000;
        }
        if (colors == null || colors.is("Theme")) {
            return Theme.accent | 0xFF000000;
        }
        if (colors.is("Rainbow")) {
            return ColorUtil.hsv((WorldFx.time() * 0.12f) % 1f, 0.6f, 1f);
        }
        return color1.getArgb() | 0xFF000000;
    }

    /** Second colour (opaque). */
    public int colorB() {
        if (friendTint != 0) {
            return ColorUtil.lerp(friendTint | 0xFF000000, 0xFFFFFFFF, 0.4f);
        }
        if (colors == null || colors.is("Theme")) {
            return Theme.ACCENT_2 | 0xFF000000;
        }
        if (colors.is("Rainbow")) {
            return ColorUtil.hsv((WorldFx.time() * 0.12f + 0.33f) % 1f, 0.6f, 1f);
        }
        return color2.getArgb() | 0xFF000000;
    }

    /**
     * A colour of the gradient at {@code t} (0..1, wraps): A -> B -> A, so closed rings have no seam. Rainbow walks
     * the hue wheel instead.
     */
    public int gradient(float t) {
        t = t - (float) Math.floor(t);
        if (friendTint == 0 && colors != null && colors.is("Rainbow")) {
            return ColorUtil.hsv((t + WorldFx.time() * 0.12f) % 1f, 0.6f, 1f);
        }
        float k = t < 0.5f ? t * 2f : (1f - t) * 2f;
        // smooth so the turnaround points are not visible
        k = k * k * (3f - 2f * k);
        return ColorUtil.lerp(colorA(), colorB(), k);
    }

    // ------------------------------------------------------------------ entities

    /** Interpolated position of {@code e} this frame. */
    protected static double ix(Entity e, float t) {
        return e.lastX + (e.getX() - e.lastX) * t + aquamarine.aquamarine2.client.camera.CameraController.bodyOffX(e);
    }

    protected static double iy(Entity e, float t) {
        return e.lastY + (e.getY() - e.lastY) * t + aquamarine.aquamarine2.client.camera.CameraController.bodyOffY(e);
    }

    protected static double iz(Entity e, float t) {
        return e.lastZ + (e.getZ() - e.lastZ) * t + aquamarine.aquamarine2.client.camera.CameraController.bodyOffZ(e);
    }

    /** False for ourselves in first person (an effect on our own body would sit in the camera). */
    protected static boolean visibleBody(Entity e) {
        if (KillEffect.hides(e)) {
            return false;
        }
        return e != mc.player || !mc.options.getPerspective().isFirstPerson();
    }

    /** {@code argb} with its alpha multiplied by {@code alpha} (0..1). */
    protected static int alpha(int argb, float alpha) {
        float a = ((argb >>> 24) & 0xFF) / 255f * Math.max(0f, Math.min(1f, alpha));
        return ((int) (a * 255f + 0.5f) << 24) | (argb & 0xFFFFFF);
    }
}
