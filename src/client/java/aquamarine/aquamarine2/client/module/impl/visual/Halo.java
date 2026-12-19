package aquamarine.aquamarine2.client.module.impl.visual;

import aquamarine.aquamarine2.client.render.fx.WorldFx;
import aquamarine.aquamarine2.client.module.setting.BoolSetting;
import aquamarine.aquamarine2.client.module.setting.ModeSetting;
import aquamarine.aquamarine2.client.module.setting.MultiSetting;
import aquamarine.aquamarine2.client.module.setting.NumberSetting;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;

import java.util.List;

/**
 * Light over the head, built as real 3D shapes and lit like glass: edges facing away from the camera glow
 * brighter (a fresnel rim), a thin hot core runs through the middle and a camera-facing glow wraps the whole shape,
 * so it reads as light from any angle with no seams.
 * <ul>
 *   <li>Halo: a glowing torus.</li>
 *   <li>Nimbus: a ring that rolls like a wave, with a soft veil of light hanging under it and sparks rising.</li>
 *   <li>Crown: a band with crystal spikes of light and glowing gems on the tips, slowly turning.</li>
 *   <li>China hat: a glassy cone with a lit rim.</li>
 *   <li>Both: the hat with the halo above it.</li>
 * </ul>
 */
public final class Halo extends VisualModule {
    private final MultiSetting mode = add(new MultiSetting("Types", List.of("Halo", "Nimbus", "Crown", "Jesus", "China hat"),
            "Halo")
            .describe("Turn on any mix — they stack neatly. Halo: a glowing ring · Nimbus: a ring rolling like a "
                    + "wave · Crown: spikes of light · Jesus: a crown of spikes like a halo · China hat: a glass cone"));
    private final MultiSetting targets = add(new MultiSetting("Targets", List.of("Self", "Players"), "Self")
            .describe("Self is drawn in third person (F5)"));
    private final NumberSetting size = add(new NumberSetting("Size", 1.0, 0.5, 2.0, 0.05).suffix("x"));
    private final NumberSetting lift = add(new NumberSetting("Height", 0.0, -0.3, 0.6, 0.02).suffix(" bl")
            .describe("Extra height above the head"));
    private static final java.util.Set<String> ONLY_HAT = java.util.Set.of("China hat");
    private final NumberSetting thickness = add(new NumberSetting("Thickness", 100, 40, 250, 5).suffix("%")
            .visibleWhen(() -> !mode.get().equals(ONLY_HAT)));
    private final NumberSetting opacity = add(new NumberSetting("Opacity", 85, 10, 100, 1).suffix("%"));
    private final NumberSetting glow = add(new NumberSetting("Glow", 60, 0, 100, 5).suffix("%")
            .describe("The soft light around the shape"));
    private final BoolSetting spin = add(new BoolSetting("Spin colours", true)
            .describe("The gradient slowly travels around"));
    private final NumberSetting waveSpeed = add(new NumberSetting("Wave speed", 100, 0, 300, 10).suffix("%")
            .visibleWhen(() -> mode.isEnabled("Nimbus")));
    private final NumberSetting waves = add(new NumberSetting("Waves", 3, 1, 6, 1)
            .visibleWhen(() -> mode.isEnabled("Nimbus")));
    private final BoolSetting sparks = add(new BoolSetting("Sparks", true)
            .describe("Little sparks rising from the nimbus")
            .visibleWhen(() -> mode.isEnabled("Nimbus")));
    private final NumberSetting spikes = add(new NumberSetting("Spikes", 8, 4, 14, 1)
            .visibleWhen(() -> mode.isEnabled("Crown")));
    private final BoolSetting bob = add(new BoolSetting("Float", true)
            .describe("The halo floats up and down a little"));

    private static final int SEG = 72;
    private static final int TUBE = 10;
    private static final double[] COS_TUBE = new double[TUBE + 1];
    private static final double[] SIN_TUBE = new double[TUBE + 1];
    static {
        for (int v = 0; v <= TUBE; v++) {
            double f = v * Math.PI * 2 / TUBE;
            COS_TUBE[v] = Math.cos(f);
            SIN_TUBE[v] = Math.sin(f);
        }
    }
    private final double[] path = new double[(SEG + 1) * 3];

    public Halo() {
        super("Halo", "A glowing halo, nimbus, crown or China hat above the head");
        instance = this;
    }

    @Override
    public String getSuffix() {
        return mode.get().size() == 1 ? mode.get().iterator().next() : mode.get().size() + "";
    }

    private static Halo instance;

    /**
     * Height (blocks) the shapes of this module take above the head of {@code e}, 0 when nothing is drawn on it.
     * Name tags start above it.
     */
    public static float heightAbove(Entity e) {
        Halo h = instance;
        if (h == null || !h.isEnabled() || mc.world == null || !visibleBody(e)) {
            return 0f;
        }
        boolean on = e == mc.player ? h.targets.isEnabled("Self")
                : e instanceof PlayerEntity p && h.targets.isEnabled("Players") && !p.isInvisible() && !p.isSpectator()
                && p.squaredDistanceTo(mc.player) < 64 * 64;
        if (!on) {
            return 0f;
        }
        float s = h.size.getFloat();
        boolean hat = h.mode.isEnabled("China hat");
        float above = 0.22f;
        if (hat) {
            above = 0.38f * s;
        }
        float base = hat ? 0.3f * s : 0.02f;
        if (h.mode.isEnabled("Crown")) {
            above = Math.max(above, base + 0.3f * s);
        }
        if (h.mode.isEnabled("Jesus")) {
            above = Math.max(above, base + 0.34f * s);
        }
        float top = above;
        if (h.mode.isEnabled("Halo")) {
            top = above + 0.06f * s;
            above += 0.12f * s;
        }
        if (h.mode.isEnabled("Nimbus")) {
            top = above + 0.1f * s;
        }
        return Math.max(0f, top + h.lift.getFloat() + 0.03f);
    }

    @Override
    public void renderFx(float tickDelta) {
        if (targets.isEnabled("Self") && visibleBody(mc.player)) {
            draw(mc.player, tickDelta);
        }
        if (targets.isEnabled("Players")) {
            for (PlayerEntity player : mc.world.getPlayers()) {
                if (player != mc.player && !player.isInvisible() && !player.isSpectator() && visibleBody(player)
                        && player.squaredDistanceTo(mc.player) < 64 * 64) {
                    draw(player, tickDelta);
                }
            }
        }
    }

    private void draw(Entity entity, float t) {
        double x = ix(entity, t);
        double z = iz(entity, t);
        double top = iy(entity, t) + entity.getHeight() + lift.getFloat();
        if (entity.isInSneakingPose()) {
            top -= 0.12;
        }
        float s = size.getFloat();
        float a = opacity.getFloat() / 100f;
        float time = WorldFx.time();
        float phase = spin.isEnabled() ? time * 0.15f : 0f;
        float floatY = bob.isEnabled() ? (float) Math.sin(time * 2.0 + entity.getId()) * 0.022f : 0f;
        // every shape is mirrored into the bloom pass: one seamless soft light instead of overlapping ribbons
        WorldFx.glow(glow.getFloat() / 100f * 1.4f);
        boolean hat = mode.isEnabled("China hat");
        boolean crown = mode.isEnabled("Crown");
        // stack upward: hat or crown on the head, then the rings above whatever is below them
        double above = top + 0.22;
        if (hat) {
            hat(x, top, z, s, a, phase);
            above = top + 0.38 * s;
        }
        if (crown) {
            crown(x, hat ? top + 0.3 * s : top + 0.02, z, s, a, phase, time);
            above = Math.max(above, (hat ? top + 0.3 * s : top + 0.02) + 0.3 * s);
        }
        if (mode.isEnabled("Jesus")) {
            // a crown of radiating spikes, like a halo of thorns, with a soft ring beneath
            jesus(x, hat ? top + 0.3 * s : top + 0.02, z, s, a, phase, time);
            above = Math.max(above, (hat ? top + 0.3 * s : top + 0.02) + 0.34 * s);
        }
        if (mode.isEnabled("Halo")) {
            halo(x, above + floatY, z, s, a, phase);
            above += 0.12 * s;
        }
        if (mode.isEnabled("Nimbus")) {
            nimbus(x, above + 0.02 + floatY, z, s, a, phase, time, entity.getId());
        }
    }

    // ------------------------------------------------------------------ shapes

    private void halo(double x, double y, double z, float s, float a, float phase) {
        float r = 0.3f * s;
        float tube = 0.028f * s * thickness.getFloat() / 100f;
        for (int i = 0; i <= SEG; i++) {
            double ang = i * Math.PI * 2 / SEG;
            path[i * 3] = x + Math.cos(ang) * r;
            path[i * 3 + 1] = y;
            path[i * 3 + 2] = z + Math.sin(ang) * r;
        }
        tube(path, SEG, tube, a, phase, x, z);
        aura(path, SEG, tube, a, phase);
    }

    private void nimbus(double x, double y, double z, float s, float a, float phase, float time, int id) {
        float r = 0.32f * s;
        float tube = 0.022f * s * thickness.getFloat() / 100f;
        int n = waves.getInt();
        float speed = waveSpeed.getFloat() / 100f;
        float amp = 0.045f * s;
        for (int i = 0; i <= SEG; i++) {
            double ang = i * Math.PI * 2 / SEG;
            double wave = Math.sin(ang * n - time * 2.6 * speed) * amp
                    + Math.sin(ang * (n + 2) + time * 1.3 * speed) * amp * 0.25;
            // the radius breathes a little with the wave, so it rolls instead of just bobbing
            double rr = r * (1.0 + 0.05 * Math.cos(ang * n - time * 2.6 * speed));
            path[i * 3] = x + Math.cos(ang) * rr;
            path[i * 3 + 1] = y + wave;
            path[i * 3 + 2] = z + Math.sin(ang) * rr;
        }
        // the veil: light hanging under the ring, fading downward
        float veil = 0.2f * s;
        for (int i = 0; i < SEG; i++) {
            int j = i + 1;
            float k0 = i / (float) SEG;
            float k1 = j / (float) SEG;
            int c0 = alpha(gradient(k0 + phase), 0.32f * a);
            int c1 = alpha(gradient(k1 + phase), 0.32f * a);
            WorldFx.quad(true, WorldFx.SOLID,
                    path[i * 3], path[i * 3 + 1], path[i * 3 + 2], c0,
                    path[j * 3], path[j * 3 + 1], path[j * 3 + 2], c1,
                    path[j * 3], path[j * 3 + 1] - veil, path[j * 3 + 2], c1 & 0x00FFFFFF,
                    path[i * 3], path[i * 3 + 1] - veil, path[i * 3 + 2], c0 & 0x00FFFFFF);
        }
        tube(path, SEG, tube, a, phase, x, z);
        aura(path, SEG, tube, a, phase);
        if (sparks.isEnabled()) {
            // deterministic sparks: each has its own angle and a 1.6 s life, rising and fading
            for (int k = 0; k < 14; k++) {
                float life = 1.6f;
                float local = (time + k * 0.37f + id * 0.13f) % life;
                int cycle = (int) Math.floor((time + k * 0.37f + id * 0.13f) / life);
                float rnd = hash(k * 31 + cycle * 7 + id);
                double ang = rnd * Math.PI * 2;
                float u = local / life;
                double sx = x + Math.cos(ang) * r * (1.0 + 0.15 * u);
                double sz = z + Math.sin(ang) * r * (1.0 + 0.15 * u);
                double sy = y + u * 0.32f * s;
                float fade = (float) Math.sin(Math.PI * u);
                WorldFx.billboard(true, WorldFx.GLOW, sx, sy, sz, 0.05f * s, 0f,
                        alpha(gradient(rnd + phase), 0.85f * a * fade));
            }
        }
    }

    private void crown(double x, double y, double z, float s, float a, float phase, float time) {
        float r = 0.27f * s;
        float tube = 0.018f * s * thickness.getFloat() / 100f;
        // the band: a slightly taller torus sitting on the head
        for (int i = 0; i <= SEG; i++) {
            double ang = i * Math.PI * 2 / SEG;
            path[i * 3] = x + Math.cos(ang) * r;
            path[i * 3 + 1] = y;
            path[i * 3 + 2] = z + Math.sin(ang) * r;
        }
        tube(path, SEG, tube, a, phase, x, z);
        // the crown's points: triangular spikes rising from the band, alternating heights for a classic crown
        int n = spikes.getInt();
        float turn = time * 0.2f;
        float camX = (float) WorldFx.cameraX();
        float camY = (float) WorldFx.cameraY();
        float camZ = (float) WorldFx.cameraZ();
        float baseW = 0.045f * s;
        for (int i = 0; i < n; i++) {
            double ang = turn + i * Math.PI * 2 / n;
            boolean tall = (i & 1) == 0;
            float h = (tall ? 0.26f : 0.17f) * s;
            float w = baseW * (tall ? 1f : 0.75f);
            double cx = x + Math.cos(ang) * r;
            double cz = z + Math.sin(ang) * r;
            // the spike is a triangular prism: two side faces (front-left, front-right) and the two back faces
            // are culled by facing; the tip catches the light
            double ax = cx;
            double ay = y + h;
            double az = cz;
            int c = gradient(i / (float) n + phase);
            for (int f = 0; f < 4; f++) {
                double a0 = ang + f * Math.PI / 2 + Math.PI / 4;
                double a1 = a0 + Math.PI / 2;
                double x0 = cx + Math.cos(a0) * w;
                double z0 = cz + Math.sin(a0) * w;
                double x1 = cx + Math.cos(a1) * w;
                double z1 = cz + Math.sin(a1) * w;
                // outward normal of this face (in the XZ plane, pointing away from the spike axis)
                double mx = (x0 + x1) * 0.5 - cx;
                double mz = (z0 + z1) * 0.5 - cz;
                float nx = (float) mx;
                float nz = (float) mz;
                float ny = (float) (w * w / h * 1.6f);
                float len = (float) Math.sqrt(nx * nx + ny * ny + nz * nz);
                nx /= len;
                ny /= len;
                nz /= len;
                float vx = (float) (cx - camX);
                float vy = (float) (y + h * 0.4 - camY);
                float vz = (float) (cz - camZ);
                float vl = (float) Math.sqrt(vx * vx + vy * vy + vz * vz) + 1e-4f;
                float facing = Math.abs((nx * vx + ny * vy + nz * vz) / vl);
                float rim = 1f - facing;
                int lit = WorldFx.shade(c, nx, ny, nz);
                int base = alpha(lit, (0.42f + 0.58f * rim * rim) * a);
                int tip = alpha(0xFFFFFFFF, 0.8f * a);
                WorldFx.triangle(true, WorldFx.SOLID, x0, y, z0, base, 0f, 0f, x1, y, z1, base, 1f, 0f,
                        ax, ay, az, tip, 0.5f, 1f);
            }
            float g = glow.getFloat() / 100f;
            WorldFx.billboard(true, WorldFx.ORB, ax, ay + 0.02 * s, az, 0.075f * s, 0f, alpha(c, a));
            if (g > 0f) {
                WorldFx.billboard(true, WorldFx.GLOW, ax, ay, az, 0.28f * s * (0.6f + 0.4f * g), 0f,
                        alpha(c, 0.5f * a * g));
            }
        }
        aura(path, SEG, tube, a, phase);
    }

    /** A crown of radiating thorn spikes around the head, glowing at the tips, with a ring of light beneath. */
    private void jesus(double x, double y, double z, float s, float a, float phase, float time) {
        float r = 0.3f * s;
        float turn = time * 0.25f;
        int n = 12;
        for (int i = 0; i < n; i++) {
            double ang = turn + i * Math.PI * 2 / n;
            float h = (0.30f + 0.12f * ((i & 1) == 0 ? 1f : 0f)) * s;
            float w = 0.035f * s;
            double cx = x + Math.cos(ang) * r;
            double cz = z + Math.sin(ang) * r;
            double ax = cx;
            double ay = y + h;
            double az = cz;
            int c = gradient(i / (float) n + phase);
            // a slim four-sided thorn: a small base prism and a sharp tip, faceted and lit
            for (int f = 0; f < 4; f++) {
                double a0 = ang + f * Math.PI / 2 + Math.PI / 4;
                double a1 = a0 + Math.PI / 2;
                double x0 = cx + Math.cos(a0) * w;
                double z0 = cz + Math.sin(a0) * w;
                double x1 = cx + Math.cos(a1) * w;
                double z1 = cz + Math.sin(a1) * w;
                float nx = (float) ((x0 + x1) * 0.5 - cx);
                float nz = (float) ((z0 + z1) * 0.5 - cz);
                float ny = (float) (w * w / h * 2f);
                float len = (float) Math.sqrt(nx * nx + ny * ny + nz * nz);
                nx /= len;
                ny /= len;
                nz /= len;
                int lit = WorldFx.shade(c, nx, ny, nz);
                int base = alpha(lit, (0.4f + 0.6f * (1f - ny * 0.5f)) * a);
                int tip = alpha(0xFFFFFFFF, 0.8f * a);
                WorldFx.triangle(true, WorldFx.SOLID, x0, y, z0, base, 0f, 0f, x1, y, z1, base, 1f, 0f,
                        ax, ay, az, tip, 0.5f, 1f);
            }
            WorldFx.billboard(true, WorldFx.ORB, ax, ay + 0.02 * s, az, 0.06f * s, 0f, alpha(c, a));
            WorldFx.billboard(true, WorldFx.GLOW, ax, ay, az, 0.2f * s, 0f, alpha(c, 0.5f * a));
        }
        // a soft ring of light around the base of the spikes
        for (int i = 0; i <= SEG; i++) {
            double ang = i * Math.PI * 2 / SEG;
            path[i * 3] = x + Math.cos(ang) * r;
            path[i * 3 + 1] = y - 0.02f * s;
            path[i * 3 + 2] = z + Math.sin(ang) * r;
        }
        float tube = 0.014f * s;
        tube(path, SEG, tube, a, phase, x, z);
        aura(path, SEG, tube, a, phase);
    }

    private void hat(double x, double top, double z, float s, float a, float phase) {
        float r = 0.62f * s;
        double base = top - 0.08;
        double apex = base + 0.3 * s;
        float camX = (float) WorldFx.cameraX();
        float camY = (float) WorldFx.cameraY();
        float camZ = (float) WorldFx.cameraZ();
        int seg = 64;
        float slope = (float) (0.3 * s / r);
        for (int i = 0; i < seg; i++) {
            double a0 = i * Math.PI * 2 / seg;
            double a1 = (i + 1) * Math.PI * 2 / seg;
            double am = (a0 + a1) * 0.5;
            // normal of the cone surface at this segment
            float nx = (float) Math.cos(am) * slope;
            float ny = 1f;
            float nz = (float) Math.sin(am) * slope;
            float nl = (float) Math.sqrt(nx * nx + ny * ny + nz * nz);
            nx /= nl;
            ny /= nl;
            nz /= nl;
            double mx = x + Math.cos(am) * r * 0.5;
            double mz = z + Math.sin(am) * r * 0.5;
            float vx = (float) (mx - camX);
            float vy = (float) ((base + apex) * 0.5 - camY);
            float vz = (float) (mz - camZ);
            float vl = (float) Math.sqrt(vx * vx + vy * vy + vz * vz) + 1e-4f;
            float facing = Math.abs((nx * vx + ny * vy + nz * vz) / vl);
            float rim = 1f - facing;
            int c0 = gradient(i / (float) seg + phase);
            int c1 = gradient((i + 1) / (float) seg + phase);
            int body0 = alpha(WorldFx.shade(c0, nx, ny, nz), (0.38f + 0.3f * rim) * a);
            int body1 = alpha(WorldFx.shade(c1, nx, ny, nz), (0.38f + 0.3f * rim) * a);
            int apexC = alpha(gradient(i / (float) seg + phase + 0.25f), 0.25f * a);
            WorldFx.triangle(false, WorldFx.SOLID,
                    x + Math.cos(a0) * r, base, z + Math.sin(a0) * r, body0, 0f, 0f,
                    x + Math.cos(a1) * r, base, z + Math.sin(a1) * r, body1, 1f, 0f,
                    x, apex, z, apexC, 0.5f, 1f);
            // a sheen line running up the cone where it turns away from the light
            int sheen = alpha(0xFFFFFFFF, 0.22f * rim * rim * a);
            WorldFx.triangle(true, WorldFx.SOLID,
                    x + Math.cos(a0) * r, base, z + Math.sin(a0) * r, sheen, 0f, 0f,
                    x + Math.cos(a1) * r, base, z + Math.sin(a1) * r, sheen, 1f, 0f,
                    x, apex, z, 0, 0.5f, 1f);
        }
        // the rim: a thin glowing tube along the edge
        for (int i = 0; i <= SEG; i++) {
            double ang = i * Math.PI * 2 / SEG;
            path[i * 3] = x + Math.cos(ang) * r;
            path[i * 3 + 1] = base;
            path[i * 3 + 2] = z + Math.sin(ang) * r;
        }
        float tube = 0.016f * s;
        tube(path, SEG, tube, a, phase, x, z);
        aura(path, SEG, tube * 0.8f, a, phase);
    }

    // ------------------------------------------------------------------ building blocks

    /**
     * A tube of radius {@code r} along a closed path (point SEG == point 0), around the centre (cx, cz). Lit like
     * glass: brighter where the surface turns away from the camera, with a white core.
     */
    private void tube(double[] p, int seg, float r, float a, float phase, double cx, double cz) {
        double camX = WorldFx.cameraX();
        double camY = WorldFx.cameraY();
        double camZ = WorldFx.cameraZ();
        for (int i = 0; i < seg; i++) {
            int j = i + 1;
            // frame at both ends of the segment: outward radial N, up-ish binormal B
            double n0x = p[i * 3] - cx;
            double n0z = p[i * 3 + 2] - cz;
            double l0 = Math.sqrt(n0x * n0x + n0z * n0z) + 1e-6;
            n0x /= l0;
            n0z /= l0;
            double n1x = p[j * 3] - cx;
            double n1z = p[j * 3 + 2] - cz;
            double l1 = Math.sqrt(n1x * n1x + n1z * n1z) + 1e-6;
            n1x /= l1;
            n1z /= l1;
            int c0 = gradient(i / (float) seg + phase);
            int c1 = gradient(j / (float) seg + phase);
            for (int v = 0; v < TUBE; v++) {
                double cf0 = COS_TUBE[v];
                double sf0 = SIN_TUBE[v];
                double cf1 = COS_TUBE[v + 1];
                double sf1 = SIN_TUBE[v + 1];
                // corners: (segment i/j) x (ring angle f0/f1)
                double ax = p[i * 3] + n0x * cf0 * r;
                double ay = p[i * 3 + 1] + sf0 * r;
                double az = p[i * 3 + 2] + n0z * cf0 * r;
                double bx = p[j * 3] + n1x * cf0 * r;
                double by = p[j * 3 + 1] + sf0 * r;
                double bz = p[j * 3 + 2] + n1z * cf0 * r;
                double ccx = p[j * 3] + n1x * cf1 * r;
                double ccy = p[j * 3 + 1] + sf1 * r;
                double ccz = p[j * 3 + 2] + n1z * cf1 * r;
                double dx = p[i * 3] + n0x * cf1 * r;
                double dy = p[i * 3 + 1] + sf1 * r;
                double dz = p[i * 3 + 2] + n0z * cf1 * r;
                WorldFx.quad(true, WorldFx.SOLID,
                        ax, ay, az, rimColour(c0, n0x * cf0, sf0, n0z * cf0, ax - camX, ay - camY, az - camZ, a),
                        bx, by, bz, rimColour(c1, n1x * cf0, sf0, n1z * cf0, bx - camX, by - camY, bz - camZ, a),
                        ccx, ccy, ccz, rimColour(c1, n1x * cf1, sf1, n1z * cf1, ccx - camX, ccy - camY, ccz - camZ, a),
                        dx, dy, dz, rimColour(c0, n0x * cf1, sf1, n0z * cf1, dx - camX, dy - camY, dz - camZ, a));
            }
        }
        // white-hot core: a thin camera-facing line through the middle
        WorldFx.ribbon(true, WorldFx.BEAM, p, seg + 1, r * 0.9f, k -> alpha(0xFFFFFFFF, 0.55f * a));
    }

    private static int rimColour(int c, double nx, double ny, double nz, double vx, double vy, double vz, float a) {
        double vl = Math.sqrt(vx * vx + vy * vy + vz * vz) + 1e-6;
        float facing = (float) Math.abs((nx * vx + ny * vy + nz * vz) / vl);
        float rim = 1f - facing;
        // the top of the tube catches a little more light
        float top = (float) Math.max(0.0, ny) * 0.15f;
        return alpha(c, Math.min(1f, (0.18f + 0.82f * rim * rim + top) * a));
    }

    /** The soft glow around the shape: wide camera-facing ribbons, so it looks the same from any side. */
    private void aura(double[] p, int seg, float r, float a, float phase) {
        // the halo of light is the bloom pass now (WorldFx.glow): a blur of the picture, so no seams at all.
        // Only a faint wide body of colour stays, drawn into the bloom alone, so it can't double up either.
        float g = glow.getFloat() / 100f;
        if (g <= 0f) {
            return;
        }
        WorldFx.glowOnly(true);
        WorldFx.ribbon(true, WorldFx.STRIP, p, seg + 1, r * 5f, k -> alpha(gradient(k + phase), 0.5f * a * g));
        WorldFx.glowOnly(false);
    }

    private static float hash(int n) {
        n = (n << 13) ^ n;
        return ((n * (n * n * 15731 + 789221) + 1376312589) & 0x7fffffff) / (float) 0x7fffffff;
    }
}
