package aquamarine.aquamarine2.client.module.impl.visual;
import aquamarine.aquamarine2.client.module.Category;

import aquamarine.aquamarine2.client.render.fx.FxEvents;
import aquamarine.aquamarine2.client.render.fx.FxOverlay;
import aquamarine.aquamarine2.client.render.font.Fonts;
import aquamarine.aquamarine2.client.render.fx.Render2D;
import aquamarine.aquamarine2.client.module.setting.BoolSetting;
import aquamarine.aquamarine2.client.module.setting.ModeSetting;
import aquamarine.aquamarine2.client.module.setting.NumberSetting;
import aquamarine.aquamarine2.client.fxutil.Easing;
import aquamarine.aquamarine2.client.fxutil.ColorUtil;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Random;

/**
 * Damage pops out of the entity as a number that jumps up, drifts and fades. Big hits are larger and warmer;
 * healing shows in green when enabled.
 */
public final class DamageNumbers extends VisualModule implements FxEvents.Listener {
    private final ModeSetting trigger = add(new ModeSetting("Trigger", "My hits", "My hits", "Any damage"));
    private final ModeSetting format = add(new ModeSetting("Format", "Health", "Health", "Hearts")
            .describe("Health: lost health points (-3.5). Hearts: the same in hearts (-1.75)"));
    private final NumberSetting size = add(new NumberSetting("Size", 1.0, 0.5, 2.0, 0.05).suffix("x"));
    private final NumberSetting duration = add(new NumberSetting("Duration", 1.1, 0.4, 3.0, 0.1).suffix(" s"));
    private final BoolSetting self = add(new BoolSetting("Own damage", false)
            .describe("Also show the damage you take, in front of you"));
    private final BoolSetting glow = add(new BoolSetting("Glow", true)
            .describe("Soft glow around the numbers, tinted by the theme colour"));

    private static final class Pop {
        double x;
        double y;
        double z;
        float vx;
        float vz;
        float amount;
        long start;
        boolean crit;
        // cached "is this number hidden behind a block", refreshed every few frames (a raycast per frame is heavy)
        boolean occluded;
        long occludedAt;
    }

    private final List<Pop> pops = new ArrayList<>();
    private final Random random = new Random();
    private final float[] screen = new float[3];
    private net.minecraft.client.world.ClientWorld lastWorld;

    public DamageNumbers() {
        super("DamageNumbers", "Floating damage numbers over whatever gets hurt", Category.VISUALS);
        FxEvents.register(this);
    }

    @Override
    public boolean wantsEvents() {
        return isEnabled();
    }

    @Override
    protected void onDisable() {
        pops.clear();
    }

    @Override
    public void onDamage(LivingEntity entity, float amount, boolean ours) {
        boolean mine = entity == mc.player;
        if (mine ? !self.isEnabled() : trigger.is("My hits") && !ours) {
            return;
        }
        if (pops.size() > 48) {
            pops.remove(0);
        }
        Pop p = new Pop();
        p.x = entity.getX() + (random.nextDouble() - 0.5) * entity.getWidth() * 0.6;
        p.y = entity.getY() + entity.getHeight() * (mine ? 0.75 : 0.85);
        p.z = entity.getZ() + (random.nextDouble() - 0.5) * entity.getWidth() * 0.6;
        if (mine) {
            // in front of the eyes, so it is visible in first person
            double yaw = Math.toRadians(mc.player.getYaw());
            p.x = mc.player.getX() - Math.sin(yaw) * 1.6;
            p.z = mc.player.getZ() + Math.cos(yaw) * 1.6;
            p.y = mc.player.getEyeY() - 0.3;
        }
        p.vx = (random.nextFloat() - 0.5f) * 0.5f;
        p.vz = (random.nextFloat() - 0.5f) * 0.5f;
        p.amount = amount;
        p.crit = !mc.player.isOnGround() && mc.player.fallDistance > 0 && ours;
        p.start = System.currentTimeMillis();
        p.occluded = false;
        p.occludedAt = 0L;
        pops.add(p);
    }

    @Override
    public boolean fxActive() {
        return false;
    }

    @Override
    public boolean overlayActive() {
        return isEnabled() && !pops.isEmpty();
    }

    @Override
    public void renderOverlay(float width, float height, float tickDelta) {
        if (mc.player == null || mc.world == null) {
            pops.clear();
            lastWorld = null;
            return;
        }
        if (mc.world != lastWorld) {
            pops.clear();
            lastWorld = mc.world;
            return;
        }
        long now = System.currentTimeMillis();
        float life = duration.getFloat() * 1000f;
        pops.removeIf(p -> now - p.start > life);
        for (Pop p : pops) {
            float t = (now - p.start) / life;
            // a quick jump, then a slow drift up
            double rise = 0.55 * Easing.outCubic(Math.min(1f, t * 1.6f)) + 0.25 * t;
            double x = p.x + p.vx * t;
            double z = p.z + p.vz * t;
            double y = p.y + rise;
            // true 3D: hide the number behind solid blocks, and scale it by real distance
            float eyeX = (float) mc.player.getX();
            float eyeY = (float) mc.player.getEyeY();
            float eyeZ = (float) mc.player.getZ();
            float dx = (float) (x - eyeX);
            float dy = (float) (y - eyeY);
            float dz = (float) (z - eyeZ);
            double len = Math.sqrt(dx * dx + dy * dy + dz * dz);
            if (len > 160) {
                continue;
            }
            if (!FxOverlay.toScreen(x, y, z, screen)) {
                continue;
            }
            // raycast from the eyes to the number: if a block is in between, it is hidden (3D depth).
            // refreshed every ~120 ms so a raycast per frame is avoided
            if (now - p.occludedAt > 120L) {
                p.occludedAt = now;
                Vec3d from = new Vec3d(eyeX, eyeY, eyeZ);
                Vec3d to = new Vec3d(x, y, z);
                HitResult hit = mc.world.raycast(new RaycastContext(from, to,
                        RaycastContext.ShapeType.COLLIDER, RaycastContext.FluidHandling.NONE, mc.player));
                p.occluded = hit.getType() == HitResult.Type.BLOCK;
            }
            if (p.occluded) {
                continue;
            }
            float dist = Math.max(1f, screen[2]);
            float pop = t < 0.12f ? Easing.outBack(t / 0.12f) : 1f;
            float heavy = Math.min(1f, p.amount / 10f);
            // perspective: closer numbers are bigger, fading into the distance like real 3D
            float s = size.getFloat() * (14f + 8f * heavy) * Math.max(0.4f, Math.min(1.5f, 18f / dist)) * pop;
            float a = t < 0.7f ? 1f : 1f - (t - 0.7f) / 0.3f;
            float value = format.is("Hearts") ? p.amount / 2f : p.amount;
            String text = (value >= 10f ? String.valueOf(Math.round(value))
                    : String.format(Locale.ROOT, "%.1f", value)) + (p.crit ? "!" : "");
            // crit stays gold so it reads instantly; normal damage walks the theme gradient, warming toward red
            // on heavier hits so big numbers feel impactful without losing the client accent
            int base = gradient((p.start / 1000f + t) % 1f);
            int color = p.crit ? 0xFFFFC24A
                    : ColorUtil.lerp(base, 0xFFFF4D5E, 0.35f + 0.65f * heavy);
            if (glow.isEnabled()) {
                Render2D.textBlurred(text, screen[0], screen[1], Fonts.TEXT_BOLD, s,
                        alpha(base, a * 0.5f), Render2D.CENTER, s * 1.4f);
            }
            Render2D.text(text, screen[0] + 1f, screen[1] + 1.2f, Fonts.TEXT_BOLD, s, alpha(0xAA000000, a),
                    Render2D.CENTER);
            Render2D.text(text, screen[0], screen[1], Fonts.TEXT_BOLD, s, alpha(color, a), Render2D.CENTER);
        }
    }
}
