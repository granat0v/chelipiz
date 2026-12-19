package aquamarine.aquamarine2.client.module.impl.render;

import aquamarine.aquamarine2.client.module.Category;
import aquamarine.aquamarine2.client.module.Module;
import aquamarine.aquamarine2.client.module.setting.BindSetting;
import aquamarine.aquamarine2.client.module.setting.BoolSetting;
import aquamarine.aquamarine2.client.module.setting.ModeSetting;
import aquamarine.aquamarine2.client.module.setting.NumberSetting;
import net.minecraft.client.option.Perspective;
import net.minecraft.util.math.MathHelper;
import org.lwjgl.glfw.GLFW;

/**
 * Free camera look: while active the mouse turns only the camera, the player keeps walking and facing the same way.
 * On release the camera glides back behind the player's eyes. The module itself is a normal switch (on by default):
 * while it is on, the look key frees the camera. The key is a setting of its own, not the module's keybind, so it is
 * not listed among the keybinds.
 */
public final class FreeLook extends Module {
    private static FreeLook instance;

    private final BindSetting lookKey = add(new BindSetting("Look key", GLFW.GLFW_KEY_LEFT_ALT));
    private final ModeSetting activation = add(new ModeSetting("Activation", "Hold", "Hold", "Toggle")
            .describe("Hold: look around while the key is held. Toggle: one press frees the camera, the next one "
                    + "returns it"));
    private final ModeSetting view = add(new ModeSetting("View", "Third person", "Third person", "Current")
            .describe("Third person: switch to the view from behind while looking around. Current: keep the "
                    + "current view"));
    private final NumberSetting sensitivity = add(new NumberSetting("Sensitivity", 1.0, 0.1, 3.0, 0.05).suffix("x")
            .describe("Turn speed of the free camera"));
    private final BoolSetting invertY = add(new BoolSetting("Invert vertical", false)
            .describe("Moving the mouse up looks down"));
    private final BoolSetting limitPitch = add(new BoolSetting("Limit up and down", true)
            .describe("Stop at straight up and straight down like the normal camera"));
    private final BoolSetting smoothReturn = add(new BoolSetting("Smooth return", true)
            .describe("On release the camera glides back to where you are facing"));
    private final NumberSetting returnSpeed = add(new NumberSetting("Return speed", 1.0, 0.3, 3.0, 0.1).suffix("x")
            .visibleWhen(() -> smoothReturn.isEnabled()));

    /** Looking around right now (the module being on only makes the key work). */
    private boolean active;

    private float yaw;
    private float pitch;
    private boolean returning;
    /** The glide back: the camera's offset from the player's view at release, eased to zero over a fixed time. */
    private float returnYaw;
    private float returnPitch;
    private float returnT;
    /** View before we switched to third person, or null if we did not switch. */
    private Perspective restore;

    public FreeLook() {
        super("FreeLook", "Look around freely without turning the player", Category.VISUALS);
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
        return activation.get();
    }

    @Override
    public void onKeyPressed(int key) {
        if (lookKey.isBound() && key == lookKey.getKey()) {
            setActive(activation.is("Hold") || !active);
        }
    }

    @Override
    public void onKeyReleased(int key) {
        if (lookKey.isBound() && key == lookKey.getKey() && activation.is("Hold")) {
            setActive(false);
        }
    }

    @Override
    protected void onDisable() {
        setActive(false);
    }

    /** Frees the camera or lets it glide back (the look key; previews). */
    public void setActive(boolean state) {
        if (state == active || state && (!isEnabled() || mc.player == null)) {
            return;
        }
        active = state;
        if (state) {
            start();
        } else {
            stop();
        }
    }

    public boolean isActive() {
        return active;
    }

    private void start() {
        if (returning) {
            // grabbed again mid-glide: continue from where the camera is now
            float e = returnEase();
            yaw = mc.player.getYaw() + returnYaw * e;
            pitch = mc.player.getPitch() + returnPitch * e;
        } else {
            yaw = mc.player.getYaw();
            pitch = mc.player.getPitch();
        }
        returning = false;
        if (view.is("Third person") && restore == null && mc.options.getPerspective().isFirstPerson()) {
            restore = mc.options.getPerspective();
            mc.options.setPerspective(Perspective.THIRD_PERSON_BACK);
        }
    }

    private void stop() {
        if (restore != null) {
            // only if the player did not pick another view meanwhile
            if (mc.options.getPerspective() == Perspective.THIRD_PERSON_BACK) {
                mc.options.setPerspective(restore);
            }
            restore = null;
        }
        returning = smoothReturn.isEnabled() && mc.player != null;
        if (returning) {
            returnYaw = MathHelper.wrapDegrees(yaw - mc.player.getYaw());
            returnPitch = pitch - mc.player.getPitch();
            returnT = 0f;
            if (Math.abs(returnYaw) < 0.5f && Math.abs(returnPitch) < 0.5f) {
                returning = false;
            }
        }
    }

    /** How much of the release offset is left (1 at release, 0 when back). */
    private float returnEase() {
        float t = Math.min(1f, returnT);
        float inv = 1f - t;
        return inv * inv * inv;
    }

    /** Once per frame (from the camera controller): the glide back after release. */
    public static void frame(float dt) {
        FreeLook self = instance;
        if (self == null) {
            return;
        }
        if (mc.player == null) {
            self.active = false;
            self.returning = false;
            self.restore = null;
            return;
        }
        if (self.active && self.activation.is("Hold") && !keyDown(self.lookKey)) {
            self.setActive(false); // the release was missed (focus lost, a screen took the key)
        }
        if (!self.returning) {
            return;
        }
        // a fixed, short glide (0.3 s at 1x): the mouse turns the view at full speed meanwhile, because the
        // offset is added to the player's live rotation instead of chasing it
        self.returnT += dt / (0.3f / (float) Math.max(0.3, self.returnSpeed.get()));
        if (self.returnT >= 1f) {
            self.returning = false;
        }
    }

    /** In Hold mode the module only lives while its key is physically down. */
    private static boolean keyDown(BindSetting bind) {
        int key = bind.getKey();
        if (!bind.isBound() || key <= 0 || key > GLFW.GLFW_KEY_LAST || mc.getWindow() == null) {
            return true;
        }
        return GLFW.glfwGetKey(mc.getWindow().getHandle(), key) == GLFW.GLFW_PRESS;
    }

    /** True while the camera does not follow the player's rotation (looking around or gliding back). */
    public static boolean overrides() {
        FreeLook self = instance;
        return self != null && (self.active || self.returning);
    }

    /** True while mouse movement turns the free camera instead of the player. */
    public static boolean capturing() {
        FreeLook self = instance;
        return self != null && self.active && mc.player != null;
    }

    /** Camera yaw; {@code vanilla} is the player's own (frame-interpolated) yaw. */
    public static float yaw(float vanilla) {
        FreeLook self = instance;
        return self.active ? self.yaw : vanilla + self.returnYaw * self.returnEase();
    }

    public static float pitch(float vanilla) {
        FreeLook self = instance;
        return self.active ? self.pitch : vanilla + self.returnPitch * self.returnEase();
    }

    /** Mouse movement in the units of {@code Entity.changeLookDirection}. */
    public static void look(double dx, double dy) {
        FreeLook self = instance;
        double s = 0.15 * self.sensitivity.get();
        self.yaw += (float) (dx * s);
        self.pitch += (float) (dy * s * (self.invertY.isEnabled() ? -1 : 1));
        if (self.limitPitch.isEnabled()) {
            self.pitch = MathHelper.clamp(self.pitch, -90f, 90f);
        } else {
            self.pitch = MathHelper.clamp(self.pitch, -180f, 180f);
        }
    }
}
