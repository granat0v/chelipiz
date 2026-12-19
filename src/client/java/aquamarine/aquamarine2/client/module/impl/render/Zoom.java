package aquamarine.aquamarine2.client.module.impl.render;

import aquamarine.aquamarine2.client.module.Category;
import aquamarine.aquamarine2.client.module.Module;
import aquamarine.aquamarine2.client.module.setting.BindSetting;
import aquamarine.aquamarine2.client.module.setting.BoolSetting;
import aquamarine.aquamarine2.client.module.setting.ModeSetting;
import aquamarine.aquamarine2.client.module.setting.NumberSetting;
import org.lwjgl.glfw.GLFW;

/**
 * Optical zoom on a key. The view narrows smoothly (in log space, so 2x → 4x feels like 1x → 2x), the mouse wheel
 * zooms further in or out while the key is down, and the mouse slows down with the zoom so aiming stays precise.
 * The module itself is a normal switch (on by default): while it is on, the zoom key zooms. The key is a setting of
 * its own, not the module's keybind, so it is not listed among the keybinds.
 */
public final class Zoom extends Module {
    private static Zoom instance;

    private static final double MAX_FACTOR = 64.0;

    private final BindSetting zoomKey = add(new BindSetting("Zoom key", GLFW.GLFW_KEY_C));
    private final ModeSetting activation = add(new ModeSetting("Activation", "Hold", "Hold", "Toggle")
            .describe("Hold: zoom while the key is held. Toggle: one press zooms in, the next one zooms out"));
    private final NumberSetting level = add(new NumberSetting("Zoom", 4.0, 1.5, 30.0, 0.5).suffix("x")
            .describe("How many times closer the view gets"));
    private final BoolSetting smooth = add(new BoolSetting("Smooth zoom", true)
            .describe("The view glides in and out instead of jumping"));
    private final NumberSetting speed = add(new NumberSetting("Zoom speed", 1.0, 0.3, 3.0, 0.1).suffix("x")
            .visibleWhen(() -> smooth.isEnabled()));
    private final BoolSetting wheel = add(new BoolSetting("Mouse wheel", true)
            .describe("While zooming, the wheel zooms in and out instead of switching slots"));
    private final NumberSetting wheelStep = add(new NumberSetting("Wheel step", 1.25, 1.05, 2.0, 0.05).suffix("x")
            .visibleWhen(() -> wheel.isEnabled()));
    private final BoolSetting remember = add(new BoolSetting("Remember level", false)
            .describe("Start the next zoom at the level set with the wheel last time")
            .visibleWhen(() -> wheel.isEnabled()));
    private final BoolSetting slowMouse = add(new BoolSetting("Slower mouse", true)
            .describe("Turning slows down with the zoom so aiming stays precise"));
    private final BoolSetting cinematic = add(new BoolSetting("Cinematic camera", false)
            .describe("Smooth, floaty mouse movement while zoomed"));
    private final BoolSetting hideHand = add(new BoolSetting("Hide hand", true)
            .describe("Hide the hand and the held item while zoomed"));

    /** Zooming right now (the module being on only makes the key work). */
    private boolean active;

    /** Wheel multiplier on top of {@link #level}. */
    private double wheelMul = 1.0;
    /** Current (animated) zoom, 1 = none. */
    private double current = 1.0;
    private boolean cinematicSaved;
    private boolean cinematicBefore;

    public Zoom() {
        super("Zoom", "Smooth zoom on a key, the mouse wheel zooms further in or out", Category.VISUALS);
        enabledByDefault();
        setDrawn(false);
        instance = this;
    }

    @Override
    public boolean listedInKeyBinds() {
        return false;
    }

    @Override
    public String getSuffix() {
        if (current <= 1.0001) {
            return activation.get();
        }
        return String.format(java.util.Locale.ROOT, current >= 10 ? "%.0fx" : "%.1fx", current);
    }

    @Override
    public void onKeyPressed(int key) {
        if (!zoomKey.isBound() || key != zoomKey.getKey()) {
            return;
        }
        setActive(activation.is("Hold") || !active);
    }

    @Override
    public void onKeyReleased(int key) {
        if (zoomKey.isBound() && key == zoomKey.getKey() && activation.is("Hold")) {
            setActive(false);
        }
    }

    @Override
    protected void onDisable() {
        setActive(false);
    }

    /** Starts or ends zooming (the zoom key; previews). */
    public void setActive(boolean state) {
        if (state == active || state && !isEnabled()) {
            return;
        }
        active = state;
        if (state) {
            if (!remember.isEnabled()) {
                wheelMul = 1.0;
            }
        }
        syncCinematic();
    }

    /**
     * Keeps vanilla's cinematic camera in step with the zoom. Checked every frame, so a release that was missed
     * (a screen opened, the module or its setting switched off mid-zoom, a world change) can never leave the camera
     * floaty afterwards.
     */
    private void syncCinematic() {
        if (mc.options == null) {
            return;
        }
        boolean want = active && isEnabled() && cinematic.isEnabled() && mc.world != null;
        if (want && !cinematicSaved) {
            cinematicBefore = mc.options.smoothCameraEnabled;
            cinematicSaved = true;
            mc.options.smoothCameraEnabled = true;
        } else if (!want && cinematicSaved) {
            mc.options.smoothCameraEnabled = cinematicBefore;
            cinematicSaved = false;
        }
    }

    public boolean isActive() {
        return active;
    }

    private double target() {
        if (!active) {
            return 1.0;
        }
        return Math.max(1.0, Math.min(MAX_FACTOR, level.get() * wheelMul));
    }

    /** Once per frame (from the camera controller). */
    public static void frame(float dt) {
        Zoom self = instance;
        if (self == null) {
            return;
        }
        if (mc.world == null && self.active) {
            self.setActive(false);
        }
        if (self.active && self.activation.is("Hold") && !keyDown(self.zoomKey)) {
            self.setActive(false); // the release was missed (focus lost, a screen took the key)
        }
        self.syncCinematic();
        double target = self.target();
        if (!self.smooth.isEnabled()) {
            self.current = target;
            return;
        }
        double k = 1.0 - Math.exp(-dt * 11.0 * self.speed.get());
        double lc = Math.log(self.current);
        double lt = Math.log(target);
        lc += (lt - lc) * k;
        self.current = Math.abs(lc - lt) < 0.002 ? target : Math.exp(lc);
    }

    /** How many times closer the view is right now (1 = no zoom); divides the field of view. */
    public static double factor() {
        Zoom self = instance;
        return self == null ? 1.0 : self.current;
    }

    /** Mouse turn multiplier while zoomed. */
    public static double sensitivity() {
        Zoom self = instance;
        if (self == null || !self.slowMouse.isEnabled() || self.current <= 1.0001) {
            return 1.0;
        }
        return 1.0 / self.current;
    }

    /** In Hold mode the module only lives while its key is physically down. */
    private static boolean keyDown(BindSetting bind) {
        int key = bind.getKey();
        if (!bind.isBound() || key <= 0 || key > GLFW.GLFW_KEY_LAST || mc.getWindow() == null) {
            return true;
        }
        return GLFW.glfwGetKey(mc.getWindow().getHandle(), key) == GLFW.GLFW_PRESS;
    }

    public static boolean hidesHand() {
        Zoom self = instance;
        return self != null && self.hideHand.isEnabled() && self.current > 1.05;
    }

    /** Mouse wheel in game; true when the zoom took it. */
    public static boolean scroll(double vertical) {
        Zoom self = instance;
        if (self == null || !self.active || !self.wheel.isEnabled() || vertical == 0) {
            return false;
        }
        double step = Math.pow(self.wheelStep.get(), Math.signum(vertical) * Math.min(3.0, Math.abs(vertical)));
        double base = self.level.get();
        self.wheelMul = Math.max(1.0 / base, Math.min(MAX_FACTOR / base, self.wheelMul * step));
        return true;
    }
}
