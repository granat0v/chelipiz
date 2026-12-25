package zombie.client.render.fx;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.texture.GlTexture;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.math.BlockPos;
import org.joml.Matrix4f;
import org.lwjgl.BufferUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import zombie.client.module.impl.Optimazer;
import zombie.client.module.impl.visual.Ambience;
import zombie.client.render.gl.GlStateBackup;
import zombie.client.render.gl.ShaderProgram;
import zombie.client.render.world.WorldProjection;

import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.util.Random;

import static org.lwjgl.opengl.GL33C.*;

/**
 * Ultra-optimized GPU-instanced 3D falling snow and genuine 3D dendritic hexagonal snowflakes.
 * <p>
 * Draws two static indexed meshes via {@code glDrawElementsInstanced} with zero per-frame CPU
 * particle loops, zero buffer uploads, and zero GC allocations:
 * <ul>
 *   <li><b>Snow grains:</b> tiny faceted 3D octahedrons ({@code 0.8–2.0 cm}) wrapping seamlessly
 *       in a {@code 28×14×28 m} camera-locked world volume.</li>
 *   <li><b>3D Snowflakes:</b> miniature beveled 6-pointed dendritic ice crystals ({@code 2.2–4.8 cm})
 *       with a faceted hexagonal bipyramid core, 6 diamond-ridge arms, and 12 angled side dendrite
 *       spurs tumbling on 3 axes inside a {@code 16×10×16 m} foreground volume.</li>
 * </ul>
 * Quantized motion speeds with LCM period {@code 4.0} keep wrapping jump-free forever while
 * double-precision modulo on the CPU guarantees sub-millimeter precision even at extreme coordinates.
 */
public final class Snow3DPass {
    private static final Logger LOGGER = LoggerFactory.getLogger("Zombie/Snow3D");

    private static final int GRAIN_MAX = 4000;
    private static final int CRYSTAL_MAX = 760;
    private static final float GRAIN_BOX_XZ = 16.0f;
    private static final float GRAIN_BOX_Y = 10.0f;
    private static final float CRYSTAL_BOX_XZ = 11.0f;
    private static final float CRYSTAL_BOX_Y = 7.5f;
    private static final double WRAP_PERIOD = 4.0;

    private static final float[] SPEED_TIERS = {0.75f, 1.0f, 1.25f, 1.5f};
    private static final float[] DRIFT_TIERS = {0.75f, 1.0f, 1.25f};

    private static final GlStateBackup STATE = new GlStateBackup();
    private static final FloatBuffer MAT_BUF = BufferUtils.createFloatBuffer(16);
    private static final BlockPos.Mutable MUT = new BlockPos.Mutable();

    private static ShaderProgram program;
    private static int framebuffer;
    private static int validatedColorId;
    private static int validatedDepthId;
    private static int depthAttachmentPoint = GL_DEPTH_ATTACHMENT;

    private static Mesh grainMesh;
    private static Mesh crystalMesh;
    private static boolean loggedFirstDraw;
    private static boolean broken;
    private static long retryAt;
    private static int failures;

    private static double grainWindX, grainWindZ, grainFall;
    private static double crystalWindX, crystalWindZ, crystalFall;
    private static long lastFrameNs;
    private static long lastSkyCheckNs;
    private static float targetOutdoor = 1f;
    private static float outdoorFade = 1f;

    private static final class Mesh {
        int vao;
        int vbo;
        int ebo;
        int instVbo;
        int indexCount;
        int vertCount;
        int maxInstances;
    }

    private Snow3DPass() {
    }

    public static void render() {
        Ambience amb = Ambience.active();
        if (broken && failures < 6 && System.nanoTime() > retryAt) {
            broken = false;
        }
        if (broken || amb == null || !amb.snow3dActive() || !WorldProjection.isReady()) {
            lastFrameNs = 0L;
            return;
        }
        MinecraftClient mc = MinecraftClient.getInstance();
        ClientWorld world = mc.world;
        if (world == null || mc.player == null) {
            lastFrameNs = 0L;
            return;
        }

        long now = System.nanoTime();
        float dt = lastFrameNs == 0L ? 0f : Math.min(0.08f, (now - lastFrameNs) * 1.0e-9f);
        lastFrameNs = now;

        // Light 3x3 sky-visibility check (~6x/sec) so snow softly fades out under solid roofs
        if (now - lastSkyCheckNs > 160_000_000L) {
            lastSkyCheckNs = now;
            int px = mc.player.getBlockX();
            int py = mc.player.getBlockY() + 2;
            int pz = mc.player.getBlockZ();
            int open = 0;
            for (int dz = -1; dz <= 1; dz++) {
                for (int dx = -1; dx <= 1; dx++) {
                    MUT.set(px + dx, py, pz + dz);
                    if (world.isSkyVisible(MUT)) {
                        open++;
                    }
                }
            }
            targetOutdoor = open >= 3 ? 1f : (open / 3f);
        }
        outdoorFade += (targetOutdoor - outdoorFade) * Math.min(1f, dt * 4.5f);
        if (outdoorFade <= 0.01f) {
            return;
        }

        boolean blizzard = amb.snowBlizzard();
        float windStr = Math.max(0.08f, amb.windStrength());
        float wx = amb.windDirX() * windStr * (blizzard ? 5.8f : 1.35f);
        float wz = amb.windDirZ() * windStr * (blizzard ? 5.8f : 1.35f);
        float grainSpeed = blizzard ? 2.35f : 0.92f;
        float crystalSpeed = blizzard ? 1.75f : 0.68f;

        grainWindX = wrapMod(grainWindX + (wx * dt) / GRAIN_BOX_XZ);
        grainWindZ = wrapMod(grainWindZ + (wz * dt) / GRAIN_BOX_XZ);
        grainFall = wrapMod(grainFall + (grainSpeed * dt) / GRAIN_BOX_Y);

        crystalWindX = wrapMod(crystalWindX + (wx * 0.72f * dt) / CRYSTAL_BOX_XZ);
        crystalWindZ = wrapMod(crystalWindZ + (wz * 0.72f * dt) / CRYSTAL_BOX_XZ);
        crystalFall = wrapMod(crystalFall + (crystalSpeed * dt) / CRYSTAL_BOX_Y);

        Framebuffer target = mc.getFramebuffer();
        if (!(target.getColorAttachment() instanceof GlTexture color)
                || !(target.getDepthAttachment() instanceof GlTexture depth)) {
            return;
        }
        int width = target.textureWidth;
        int height = target.textureHeight;
        int colorId = color.getGlId();
        int depthId = depth.getGlId();
        if (width <= 0 || height <= 0 || colorId == 0 || depthId == 0) {
            return;
        }

        boolean lowPower = Optimazer.isLowPower();
        float dens = amb.snowDensity();
        float snowScale = FrameGovernor.snowScale();
        int grainCount = Math.min(GRAIN_MAX, Math.round(2650f * dens * snowScale));
        int crystalCount = Math.min(CRYSTAL_MAX, Math.round(480f * dens * snowScale));
        if (grainCount <= 0 && crystalCount <= 0) {
            return;
        }

        STATE.save(0, GlStateBackup.FLAG_ARRAY_BUFFER | GlStateBackup.FLAG_BLEND
                | GlStateBackup.FLAG_CULL | GlStateBackup.FLAG_PIXEL_STORE);
        try {
            GlStateBackup.neutral(true);
            ensureGlResources();

            glBindFramebuffer(GL_FRAMEBUFFER, framebuffer);
            glFramebufferTexture2D(GL_FRAMEBUFFER, GL_COLOR_ATTACHMENT0, GL_TEXTURE_2D, colorId, 0);
            glFramebufferTexture2D(GL_FRAMEBUFFER, depthAttachmentPoint, GL_TEXTURE_2D, depthId, 0);
            if (colorId != validatedColorId || depthId != validatedDepthId) {
                if (glCheckFramebufferStatus(GL_FRAMEBUFFER) != GL_FRAMEBUFFER_COMPLETE) {
                    glFramebufferTexture2D(GL_FRAMEBUFFER, depthAttachmentPoint, GL_TEXTURE_2D, 0, 0);
                    depthAttachmentPoint = (depthAttachmentPoint == GL_DEPTH_ATTACHMENT)
                            ? GL_DEPTH_STENCIL_ATTACHMENT : GL_DEPTH_ATTACHMENT;
                    glFramebufferTexture2D(GL_FRAMEBUFFER, depthAttachmentPoint, GL_TEXTURE_2D, depthId, 0);
                    if (glCheckFramebufferStatus(GL_FRAMEBUFFER) != GL_FRAMEBUFFER_COMPLETE) {
                        validatedColorId = 0;
                        validatedDepthId = 0;
                        return;
                    }
                }
                validatedColorId = colorId;
                validatedDepthId = depthId;
            }

            int prevPolyMode = glGetInteger(GL_POLYGON_MODE);
            glPolygonMode(GL_FRONT_AND_BACK, GL_FILL);
            glViewport(0, 0, width, height);
            glEnable(GL_DEPTH_TEST);
            glDepthFunc(GL_LEQUAL);
            glDepthMask(false);
            glDisable(GL_CULL_FACE);
            glEnable(GL_BLEND);
            glBlendFunc(GL_SRC_ALPHA, GL_ONE_MINUS_SRC_ALPHA);
            glColorMask(true, true, true, true);

            program.bind();
            Matrix4f view = WorldProjection.view();
            Matrix4f proj = WorldProjection.projection();
            double camX = WorldProjection.cameraX();
            double camY = WorldProjection.cameraY();
            double camZ = WorldProjection.cameraZ();
            float tickDelta = WorldProjection.tickDelta();
            float[] sun = amb.effectiveSunDirection(world, tickDelta);
            float daylight = amb.daylightFactor(world, tickDelta);
            float blizF = blizzard ? 1f : 0f;

            glUniformMatrix4fv(program.uniform("uView"), false, view.get(MAT_BUF));
            glUniformMatrix4fv(program.uniform("uProj"), false, proj.get(MAT_BUF));
            program.setFloat("uTime", WorldFx.time());
            program.setFloat("uBlizzard", blizF);
            program.setVec3("uSunDir", sun[0], sun[1], sun[2]);
            program.setFloat("uDaylight", daylight);
            program.setFloat("uOutdoor", outdoorFade);

            // 1) Fine real 3D faceted snow grains (1.4 - 2.8 cm) across tight 16x10x16m volume (4.3x denser, 0 extra verts!)
            if (grainCount > 0) {
                program.setVec3("uBoxSize", GRAIN_BOX_XZ, GRAIN_BOX_Y, GRAIN_BOX_XZ);
                program.setVec3("uCamWrap", fracDouble(camX / GRAIN_BOX_XZ),
                        fracDouble(camY / GRAIN_BOX_Y), fracDouble(camZ / GRAIN_BOX_XZ));
                program.setVec2("uWindOff", (float) grainWindX, (float) grainWindZ);
                program.setFloat("uFallOff", (float) grainFall);
                program.setFloat("uTier", 0f);
                program.setFloat("uSizeMin", 0.014f);
                program.setFloat("uSizeMax", 0.028f);
                program.setFloat("uSwayAmp", 0.34f);

                glBindVertexArray(grainMesh.vao);
                glDrawElementsInstanced(GL_TRIANGLES, grainMesh.indexCount, GL_UNSIGNED_INT, 0L, grainCount);
            }

            // 2) True 3D dendritic hexagonal crystal snowflakes (3.6 - 7.2 cm) in 11x7.5x11m foreground
            if (crystalCount > 0) {
                program.setVec3("uBoxSize", CRYSTAL_BOX_XZ, CRYSTAL_BOX_Y, CRYSTAL_BOX_XZ);
                program.setVec3("uCamWrap", fracDouble(camX / CRYSTAL_BOX_XZ),
                        fracDouble(camY / CRYSTAL_BOX_Y), fracDouble(camZ / CRYSTAL_BOX_XZ));
                program.setVec2("uWindOff", (float) crystalWindX, (float) crystalWindZ);
                program.setFloat("uFallOff", (float) crystalFall);
                program.setFloat("uTier", 1f);
                program.setFloat("uSizeMin", 0.036f);
                program.setFloat("uSizeMax", 0.072f);
                program.setFloat("uSwayAmp", 0.48f);

                glBindVertexArray(crystalMesh.vao);
                glDrawElementsInstanced(GL_TRIANGLES, crystalMesh.indexCount, GL_UNSIGNED_INT, 0L, crystalCount);
            }

            if (!loggedFirstDraw) {
                loggedFirstDraw = true;
                int err = glGetError();
                LOGGER.info("Snow3D first draw: lowPower={} bliz={} grains=(vc={},ic={},inst={}) crystals=(vc={},ic={},inst={}) outdoor={} err=0x{}",
                        lowPower, blizzard, grainMesh.vertCount, grainMesh.indexCount, grainCount,
                        crystalMesh.vertCount, crystalMesh.indexCount, crystalCount,
                        String.format("%.2f", outdoorFade), Integer.toHexString(err));
            }
            glPolygonMode(GL_FRONT_AND_BACK, prevPolyMode);
        } catch (Throwable t) {
            failures++;
            broken = true;
            retryAt = System.nanoTime() + 4_000_000_000L;
            LOGGER.warn("Snow3D pass disabled temporarily (attempt {}): {}", failures, t.toString());
        } finally {
            STATE.restore();
        }
    }

    private static double wrapMod(double v) {
        double r = v - Math.floor(v / WRAP_PERIOD) * WRAP_PERIOD;
        return r < 0.0 ? r + WRAP_PERIOD : r;
    }

    private static float fracDouble(double v) {
        return (float) (v - Math.floor(v));
    }

    private static void ensureGlResources() {
        if (program == null) {
            program = ShaderProgram.fromResources("zombie:snow_3d",
                    "assets/zombie/fx/snow_3d.vsh",
                    "assets/zombie/fx/snow_3d.fsh");
        }
        if (framebuffer == 0) {
            framebuffer = glGenFramebuffers();
        }
        if (grainMesh == null) {
            grainMesh = buildGrainMesh();
        }
        if (crystalMesh == null) {
            crystalMesh = buildCrystalMesh();
        }
    }

    private static Mesh buildGrainMesh() {
        // Slightly squashed watertight 3D faceted octahedron (6 verts, 8 tris)
        float rx = 0.56f, ry = 0.38f, rz = 0.50f;
        float[] verts = {
                +rx, 0f, 0f,   +1f, 0f, 0f,
                -rx, 0f, 0f,   -1f, 0f, 0f,
                0f, +ry, 0f,    0f, +1f, 0f,
                0f, -ry, 0f,    0f, -1f, 0f,
                0f, 0f, +rz,    0f, 0f, +1f,
                0f, 0f, -rz,    0f, 0f, -1f
        };
        int[] indices = {
                0, 2, 4,  4, 2, 1,  1, 2, 5,  5, 2, 0,
                4, 3, 0,  1, 3, 4,  5, 3, 1,  0, 3, 5
        };
        return uploadMesh(verts, indices, GRAIN_MAX, 0x5A0F1337L);
    }

    private static Mesh buildCrystalMesh() {
        // Real 3D 6-pointed dendritic hexagonal snowflake (radius ~0.5, diameter ~1.0 before scale):
        //   - Central beveled hexagonal bipyramid plate (8 verts, 12 tris)
        //   - 6 diamond-cross-section primary crystal arms (5 verts, 6 tris each)
        //   - 12 angled V-shaped side dendrite spurs (5 verts, 6 tris each)
        MeshBuilder b = new MeshBuilder();

        // Central hexagonal bipyramid core
        float coreR = 0.12f;
        float coreT = 0.036f;
        int top = b.vert(0f, +coreT, 0f, 0f, +1f, 0f);
        int bot = b.vert(0f, -coreT, 0f, 0f, -1f, 0f);
        int[] rim = new int[6];
        for (int k = 0; k < 6; k++) {
            float a = (float) (k * Math.PI / 3.0);
            float cx = (float) Math.cos(a);
            float cz = (float) Math.sin(a);
            rim[k] = b.vert(cx * coreR, 0f, cz * coreR, cx, 0.25f, cz);
        }
        for (int k = 0; k < 6; k++) {
            int n = (k + 1) % 6;
            b.tri(top, rim[k], rim[n]);
            b.tri(bot, rim[n], rim[k]);
        }

        // 6 primary beveled 3D arms + 12 symmetric side dendrite spurs (crisp miniature ice thickness)
        for (int k = 0; k < 6; k++) {
            float a = (float) (k * Math.PI / 3.0);
            float dirX = (float) Math.cos(a);
            float dirZ = (float) Math.sin(a);
            float perpX = -dirZ;
            float perpZ = dirX;

            addCrystalShard(b, dirX * 0.07f, dirZ * 0.07f, dirX, dirZ, perpX, perpZ, 0.44f, 0.052f, 0.036f);

            // Side V-branches radiating outward at +-56 deg from r = 0.27
            float bx = dirX * 0.27f;
            float bz = dirZ * 0.27f;
            for (int s = -1; s <= 1; s += 2) {
                float sa = a + s * (float) Math.toRadians(56.0);
                float sdx = (float) Math.cos(sa);
                float sdz = (float) Math.sin(sa);
                addCrystalShard(b, bx, bz, sdx, sdz, -sdz, sdx, 0.205f, 0.036f, 0.026f);
            }
        }
        return uploadMesh(b.toVertArray(), b.toIndexArray(), CRYSTAL_MAX, 0xC12E98A4L);
    }

    private static void addCrystalShard(MeshBuilder b, float ox, float oz,
                                        float dx, float dz, float px, float pz,
                                        float length, float halfWidth, float ridgeH) {
        int vL = b.vert(ox - px * halfWidth, 0f, oz - pz * halfWidth, -px, 0.2f, -pz);
        int vR = b.vert(ox + px * halfWidth, 0f, oz + pz * halfWidth, +px, 0.2f, +pz);
        int vT = b.vert(ox + dx * length, 0f, oz + dz * length, dx, 0f, dz);
        float mx = ox + dx * length * 0.42f;
        float mz = oz + dz * length * 0.42f;
        int vTop = b.vert(mx, +ridgeH, mz, 0f, +1f, 0f);
        int vBot = b.vert(mx, -ridgeH, mz, 0f, -1f, 0f);

        b.tri(vL, vR, vTop);
        b.tri(vR, vT, vTop);
        b.tri(vT, vL, vTop);
        b.tri(vR, vL, vBot);
        b.tri(vT, vR, vBot);
        b.tri(vL, vT, vBot);
    }

    private static Mesh uploadMesh(float[] verts, int[] indices, int maxInstances, long seed) {
        Mesh m = new Mesh();
        m.vertCount = verts.length / 6;
        m.indexCount = indices.length;
        m.maxInstances = maxInstances;

        m.vao = glGenVertexArrays();
        glBindVertexArray(m.vao);

        FloatBuffer vBuf = BufferUtils.createFloatBuffer(verts.length);
        vBuf.put(verts).flip();
        m.vbo = glGenBuffers();
        glBindBuffer(GL_ARRAY_BUFFER, m.vbo);
        glBufferData(GL_ARRAY_BUFFER, vBuf, GL_STATIC_DRAW);
        glEnableVertexAttribArray(0);
        glVertexAttribPointer(0, 3, GL_FLOAT, false, 24, 0L);
        glEnableVertexAttribArray(1);
        glVertexAttribPointer(1, 3, GL_FLOAT, false, 24, 12L);

        IntBuffer iBuf = BufferUtils.createIntBuffer(indices.length);
        iBuf.put(indices).flip();
        m.ebo = glGenBuffers();
        glBindBuffer(GL_ELEMENT_ARRAY_BUFFER, m.ebo);
        glBufferData(GL_ELEMENT_ARRAY_BUFFER, iBuf, GL_STATIC_DRAW);

        // Static per-instance seeds & quantized motion tiers (uploaded ONCE, never touched again!)
        Random rng = new Random(seed);
        FloatBuffer instBuf = BufferUtils.createFloatBuffer(maxInstances * 8);
        for (int i = 0; i < maxInstances; i++) {
            instBuf.put(rng.nextFloat());                                       // seed.x
            instBuf.put(rng.nextFloat());                                       // seed.y
            instBuf.put(rng.nextFloat());                                       // seed.z
            instBuf.put(rng.nextFloat());                                       // seed.w
            instBuf.put(SPEED_TIERS[rng.nextInt(SPEED_TIERS.length)]);          // motion.x
            instBuf.put(rng.nextFloat() * 6.283185f);                           // motion.y (phase)
            instBuf.put((rng.nextFloat() * 2f - 1f));                           // motion.z (tumble)
            instBuf.put(DRIFT_TIERS[rng.nextInt(DRIFT_TIERS.length)]);          // motion.w
        }
        instBuf.flip();

        m.instVbo = glGenBuffers();
        glBindBuffer(GL_ARRAY_BUFFER, m.instVbo);
        glBufferData(GL_ARRAY_BUFFER, instBuf, GL_STATIC_DRAW);
        glEnableVertexAttribArray(2);
        glVertexAttribPointer(2, 4, GL_FLOAT, false, 32, 0L);
        glVertexAttribDivisor(2, 1);
        glEnableVertexAttribArray(3);
        glVertexAttribPointer(3, 4, GL_FLOAT, false, 32, 16L);
        glVertexAttribDivisor(3, 1);

        glBindVertexArray(0);
        return m;
    }

    private static final class MeshBuilder {
        private float[] verts = new float[128 * 6];
        private int[] tris = new int[192 * 3];
        private int vc;
        private int ic;

        int vert(float x, float y, float z, float nx, float ny, float nz) {
            int idx = vc++;
            int o = idx * 6;
            if (o + 6 > verts.length) {
                float[] n = new float[verts.length * 2];
                System.arraycopy(verts, 0, n, 0, verts.length);
                verts = n;
            }
            float nl = (float) Math.sqrt(nx * nx + ny * ny + nz * nz);
            float inv = nl > 1e-5f ? 1f / nl : 1f;
            verts[o] = x;
            verts[o + 1] = y;
            verts[o + 2] = z;
            verts[o + 3] = nx * inv;
            verts[o + 4] = ny * inv;
            verts[o + 5] = nz * inv;
            return idx;
        }

        void tri(int a, int b, int c) {
            if (ic + 3 > tris.length) {
                int[] n = new int[tris.length * 2];
                System.arraycopy(tris, 0, n, 0, tris.length);
                tris = n;
            }
            tris[ic++] = a;
            tris[ic++] = b;
            tris[ic++] = c;
        }

        float[] toVertArray() {
            float[] out = new float[vc * 6];
            System.arraycopy(verts, 0, out, 0, out.length);
            return out;
        }

        int[] toIndexArray() {
            int[] out = new int[ic];
            System.arraycopy(tris, 0, out, 0, out.length);
            return out;
        }
    }
}
