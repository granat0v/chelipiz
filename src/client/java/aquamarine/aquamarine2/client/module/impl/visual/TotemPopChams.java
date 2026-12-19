package aquamarine.aquamarine2.client.module.impl.visual;
import aquamarine.aquamarine2.client.module.Category;

import aquamarine.aquamarine2.client.combat.TotemPops;
import aquamarine.aquamarine2.client.render.fx.WorldFx;
import aquamarine.aquamarine2.client.module.setting.BoolSetting;
import aquamarine.aquamarine2.client.module.setting.ModeSetting;
import aquamarine.aquamarine2.client.module.setting.NumberSetting;
import aquamarine.aquamarine2.client.fxutil.Easing;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * When a player pops a totem, a minimalist copy of their body — head, torso, arms and legs as clean boxes, in the
 * exact pose of that moment — floats up out of them and fades, glowing softly (like Meteor's pop chams).
 */
public final class TotemPopChams extends VisualModule {
    private static final float PX = 0.9375f / 16f;

    private final ModeSetting style = add(new ModeSetting("Style", "Both", "Both", "Fill", "Outline")
            .describe("Filled boxes, only their edges, or both"));
    private final NumberSetting duration = add(new NumberSetting("Duration", 1.6, 0.5, 4.0, 0.1).suffix(" s"));
    private final NumberSetting rise = add(new NumberSetting("Rise", 1.2, 0.0, 4.0, 0.1).suffix(" bl")
            .describe("How far the copy floats up while fading"));
    private final NumberSetting opacity = add(new NumberSetting("Opacity", 55, 10, 100, 1).suffix("%"));
    private final NumberSetting glow = add(new NumberSetting("Glow", 60, 0, 100, 1).suffix("%"));
    private final BoolSetting self = add(new BoolSetting("Self", false)
            .describe("Also for your own pops (seen in third person)"));

    private record Pop(double x, double y, double z, float bodyYaw, float headYaw, float pitch, float swing,
                       float amp, boolean sneak, long start) {
    }

    private static final int[][] FACES = {{0, 1, 3, 2}, {4, 6, 7, 5}, {0, 4, 5, 1}, {2, 3, 7, 6}, {0, 2, 6, 4}, {1, 5, 7, 3}};
    private final double[] boxVerts = new double[24];
    private net.minecraft.client.world.ClientWorld lastWorld;

    private final List<Pop> pops = new ArrayList<>();

    public TotemPopChams() {
        super("TotemPops", "A minimalist copy of the player floats up and fades when they pop a totem", Category.VISUALS);
        TotemPops.listen(this::onPop);
    }

    private void onPop(Entity e) {
        if (!isEnabled() || mc.world == null || mc.player == null || !(e instanceof PlayerEntity p)
                || (p == mc.player && !self.isEnabled())) {
            return;
        }
        float td = mc.getRenderTickCounter().getTickProgress(true);
        float amp = p.limbAnimator.getAmplitude(td);
        float swing = p.limbAnimator.getAnimationProgress(td);
        pops.add(new Pop(ix(p, td), iy(p, td), iz(p, td), p.getBodyYaw(), p.getHeadYaw(), p.getPitch(td), swing,
                Math.min(1f, amp), p.isInSneakingPose(), System.currentTimeMillis()));
        if (pops.size() > 24) {
            pops.remove(0);
        }
    }

    @Override
    protected void onDisable() {
        pops.clear();
    }

    @Override
    public void onTick() {
        if (mc.world != lastWorld) {
            pops.clear();
            lastWorld = mc.world;
        }
    }

    @Override
    public boolean fxActive() {
        return super.fxActive() && !pops.isEmpty();
    }

    @Override
    public void renderFx(float tickDelta) {
        long now = System.currentTimeMillis();
        float life = duration.getFloat() * 1000f;
        WorldFx.glow(glow.getFloat() / 100f * 1.5f);
        for (Iterator<Pop> it = pops.iterator(); it.hasNext(); ) {
            Pop p = it.next();
            float t = (now - p.start()) / life;
            if (t >= 1f) {
                it.remove();
                continue;
            }
            draw(p, t);
        }
    }

    private void draw(Pop p, float t) {
        float up = Easing.outCubic(t) * rise.getFloat();
        // fade in over the first 8 %, then out with a soft tail
        float a = Math.min(1f, t / 0.08f) * (float) Math.pow(1f - t, 1.6f) * opacity.getFloat() / 100f;
        float grow = 1f + 0.06f * Easing.outCubic(t);
        double ox = p.x();
        double oy = p.y() + up;
        double oz = p.z();
        double yaw = Math.toRadians(-p.bodyYaw());
        float leg = (float) Math.cos(p.swing() * 0.6662f) * 1.4f * p.amp();
        float arm = (float) Math.cos(p.swing() * 0.6662f + Math.PI) * p.amp();
        // arms float up a little as the copy rises — a gentle "released" feel
        float lift = Easing.outCubic(t) * 0.35f;
        float sneak = p.sneak() ? 0.5f : 0f;
        float headYaw = (float) Math.toRadians(-(p.headYaw() - p.bodyYaw()));
        float headPitch = (float) Math.toRadians(p.pitch());
        int ca = colorA();
        int cb = colorB();
        // legs
        part(ox, oy, oz, yaw, grow, 2, 12, 0, leg, 0, 0, 0, -6, 0, 2, 6, 2, ca, a);
        part(ox, oy, oz, yaw, grow, -2, 12, 0, -leg, 0, 0, 0, -6, 0, 2, 6, 2, ca, a);
        // torso
        part(ox, oy, oz, yaw, grow, 0, 18, 0, sneak, 0, 0, 0, 0, 0, 4, 6, 2, gradientMix(ca, cb, 0.4f), a);
        // arms (pivot at the shoulder)
        part(ox, oy, oz, yaw, grow, 5, 22, 0, arm - lift, 0, -lift * 0.6f, 1, -4, 0, 2, 6, 2, cb, a);
        part(ox, oy, oz, yaw, grow, -5, 22, 0, -arm - lift, 0, lift * 0.6f, -1, -4, 0, 2, 6, 2, cb, a);
        // head
        part(ox, oy, oz, yaw, grow, 0, 24, 0, headPitch, headYaw, 0, 0, 4, 0, 4, 4, 4, gradientMix(ca, cb, 0.7f), a);
    }

    private static int gradientMix(int a, int b, float k) {
        return aquamarine.aquamarine2.client.fxutil.ColorUtil.lerp(a, b, k);
    }

    /**
     * One box of the body. Pivot (px, model space), rotated by {@code rx} (pitch), {@code ry} (yaw) and {@code rz}
     * (roll) around the pivot, then by the body yaw; the box is centred at {@code c} relative to the pivot with
     * half-extents {@code h}.
     */
    private void part(double ox, double oy, double oz, double yaw, float grow,
                      float pvx, float pvy, float pvz, float rx, float ry, float rz,
                      float cx, float cy, float cz, float hx, float hy, float hz, int colour, float a) {
        double[] v = boxVerts;
        double sy = Math.sin(yaw);
        double cyw = Math.cos(yaw);
        double sx = Math.sin(rx);
        double cxr = Math.cos(rx);
        double sly = Math.sin(ry);
        double cly = Math.cos(ry);
        double sz = Math.sin(rz);
        double cz2 = Math.cos(rz);
        for (int i = 0; i < 8; i++) {
            double x = cx + ((i & 1) == 0 ? -hx : hx);
            double y = cy + ((i & 2) == 0 ? -hy : hy);
            double z = cz + ((i & 4) == 0 ? -hz : hz);
            // roll (z), pitch (x), local yaw (y)
            double x1 = x * cz2 - y * sz;
            double y1 = x * sz + y * cz2;
            double y2 = y1 * cxr - z * sx;
            double z2 = y1 * sx + z * cxr;
            double x3 = x1 * cly + z2 * sly;
            double z3 = -x1 * sly + z2 * cly;
            // to the pivot, then the body yaw
            double mx = (x3 + pvx) * PX * grow;
            double my = (y2 + pvy) * PX * grow;
            double mz = (z3 + pvz) * PX * grow;
            v[i * 3] = ox + mx * cyw - mz * sy;
            v[i * 3 + 1] = oy + my;
            v[i * 3 + 2] = oz + mx * sy + mz * cyw;
        }
        boolean fill = !style.is("Outline");
        boolean edges = !style.is("Fill");
        double dist = Math.max(1.0, WorldFx.distance(v[0], v[1], v[2]));
        float line = (float) Math.min(0.08, 0.0035 * dist);
        for (int f = 0; f < 6; f++) {
            int[] q = FACES[f];
            if (fill) {
                int c = alpha(colour, a * 0.55f);
                WorldFx.quad(true, WorldFx.FILL, v[q[0] * 3], v[q[0] * 3 + 1], v[q[0] * 3 + 2], c,
                        v[q[1] * 3], v[q[1] * 3 + 1], v[q[1] * 3 + 2], c,
                        v[q[2] * 3], v[q[2] * 3 + 1], v[q[2] * 3 + 2], c,
                        v[q[3] * 3], v[q[3] * 3 + 1], v[q[3] * 3 + 2], c);
            }
            if (edges) {
                WorldFx.edgeFace(true, WorldFx.EDGE, alpha(colour, a), line,
                        (float) len(v, q[0], q[1]), (float) len(v, q[1], q[2]),
                        v[q[0] * 3], v[q[0] * 3 + 1], v[q[0] * 3 + 2],
                        v[q[1] * 3], v[q[1] * 3 + 1], v[q[1] * 3 + 2],
                        v[q[2] * 3], v[q[2] * 3 + 1], v[q[2] * 3 + 2],
                        v[q[3] * 3], v[q[3] * 3 + 1], v[q[3] * 3 + 2]);
            }
        }
    }

    private static double len(double[] v, int a, int b) {
        double dx = v[a * 3] - v[b * 3];
        double dy = v[a * 3 + 1] - v[b * 3 + 1];
        double dz = v[a * 3 + 2] - v[b * 3 + 2];
        return Math.sqrt(dx * dx + dy * dy + dz * dz);
    }

    @Override
    public String getSuffix() {
        return style.get();
    }
}
