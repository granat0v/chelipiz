package zombie.client.render.chams;

import zombie.client.module.impl.visual.TargetEsp;
import zombie.client.render.gl.GlStateBackup;
import zombie.client.render.gl.KawaseBlur;
import zombie.client.render.gl.RenderTarget;
import zombie.client.render.gl.ShaderProgram;
import zombie.client.render.world.WorldProjection;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.SimpleFramebuffer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.command.OrderedRenderCommandQueueImpl;
import net.minecraft.client.render.command.RenderDispatcher;
import net.minecraft.client.render.entity.EntityRenderManager;
import net.minecraft.client.render.entity.state.EntityRenderState;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.client.render.state.WorldRenderState;
import net.minecraft.client.texture.GlTexture;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.text.Text;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.List;

import static org.lwjgl.opengl.GL33C.*;

/**
 * TargetESP "Scan" on the model itself: the target is drawn once more, alone, into a mask (its own colour and depth);
 * {@code target_scan} then adds a moving band of light onto the visible part of that model - a core line, a wash with
 * the skin's pixel rows behind it, a flaring rim - plus a halo blurred from the band (one blur, no seams).
 */
public final class TargetScanRenderer {
    private static final Logger LOGGER = LoggerFactory.getLogger("Zombie/TargetScan");
    private static final GlStateBackup STATE = new GlStateBackup();
    private static final RenderTarget PREP = new RenderTarget(false, false, GL_RGBA16F);
    private static final float[] MATRIX = new float[16];
    private static final Matrix4f INV_PROJ = new Matrix4f();
    private static final Matrix4f INV_VIEW = new Matrix4f();
    private static final zombie.client.render.gl.ScreenRect RECT =
            new zombie.client.render.gl.ScreenRect();

    private static boolean broken;
    private static long retryAt;
    private static int failures;
    private static long lastDrawn;
    private static SimpleFramebuffer mask;
    private static ShaderProgram program;
    private static KawaseBlur blur;
    private static int vertexArray;
    private static int linear;
    private static int nearest;
    private static int framebuffer;

    private TargetScanRenderer() {
    }

    public static boolean isBroken() {
        return broken;
    }

    /** Whether the band was drawn on a model in the last few frames (otherwise TargetESP draws a fallback ring). */
    public static boolean drewRecently() {
        return !broken && System.nanoTime() - lastDrawn < 200_000_000L;
    }

    public static void afterEntities(WorldRenderState state, EntityRenderManager manager,
                                     OrderedRenderCommandQueueImpl queue, RenderDispatcher dispatcher,
                                     VertexConsumerProvider.Immediate immediate) {
        TargetEsp.ScanRequest req = TargetEsp.SCAN;
        MinecraftClient mc = MinecraftClient.getInstance();
        Entity target = req.entity;
        if (broken && failures < 6 && System.nanoTime() > retryAt) {
            broken = false;
        }
        if (broken || target == null || System.nanoTime() - req.nanos > 150_000_000L || req.alpha < 0.005f
                || mc.world == null || !WorldProjection.isReady()) {
            return;
        }
        EntityRenderState found = find(state, target);
        if (found == null) {
            return;
        }
        Framebuffer main = mc.getFramebuffer();
        int width = main.textureWidth;
        int height = main.textureHeight;
        if (width <= 0 || height <= 0) {
            return;
        }
        try {
            immediate.draw();
            if (mask == null) {
                mask = new SimpleFramebuffer("Zombie target scan", width, height, true);
            } else if (mask.textureWidth != width || mask.textureHeight != height) {
                mask.resize(width, height);
            }
            RenderSystem.getDevice().createCommandEncoder().clearColorAndDepthTextures(mask.getColorAttachment(), 0,
                    mask.getDepthAttachment(), 1.0);
            drawMask(state, found, manager, queue, dispatcher, immediate);
        } catch (Throwable t) {
            fail(t);
            return;
        }
        if (mask.getColorAttachment() instanceof GlTexture maskColour
                && mask.getDepthAttachment() instanceof GlTexture maskDepth
                && main.getColorAttachment() instanceof GlTexture colour
                && main.getDepthAttachment() instanceof GlTexture depth) {
            Vec3d cam = state.cameraRenderState.pos;
            composite(req, found, cam, width, height, colour.getGlId(), depth.getGlId(), maskColour.getGlId(),
                    maskDepth.getGlId());
            lastDrawn = System.nanoTime();
        }
    }

    /** The render state of the target: exact player id when available, else same type closest to its position. */
    private static EntityRenderState find(WorldRenderState state, Entity target) {
        int id = target.getId();
        EntityType<?> type = target.getType();
        if (type == EntityType.PLAYER) {
            for (EntityRenderState s : state.entityRenderStates) {
                if (s instanceof PlayerEntityRenderState ps && ps.id == id) {
                    return s;
                }
            }
            return null;
        }
        Vec3d pos = target.getLerpedPos(WorldProjection.tickDelta());
        EntityRenderState best = null;
        double bestD = 0.6 * 0.6;
        for (EntityRenderState s : state.entityRenderStates) {
            if (s.entityType != type) {
                continue;
            }
            double dx = s.x - pos.x;
            double dy = s.y - pos.y;
            double dz = s.z - pos.z;
            double d = dx * dx + dy * dy + dz * dz;
            if (d < bestD) {
                bestD = d;
                best = s;
            }
        }
        return best;
    }

    private static void drawMask(WorldRenderState state, EntityRenderState p, EntityRenderManager manager,
                                 OrderedRenderCommandQueueImpl queue, RenderDispatcher dispatcher,
                                 VertexConsumerProvider.Immediate immediate) {
        Vec3d camera = state.cameraRenderState.pos;
        Text name = null;
        Text displayName = p.displayName;
        boolean fire = p.onFire;
        // an invisible target still gets its band: the model is drawn into our mask only, never onto the frame
        boolean invisible = p.invisible;
        int outline = p.outlineColor;
        List<EntityRenderState.ShadowPiece> shadows = new ArrayList<>(p.shadowPieces);
        List<EntityRenderState.LeashData> leashes = p.leashDatas;
        RenderSystem.outputColorTextureOverride = mask.getColorAttachmentView();
        RenderSystem.outputDepthTextureOverride = mask.getDepthAttachmentView();
        try {
            if (p instanceof PlayerEntityRenderState player) {
                name = player.playerName;
                player.playerName = null;
            }
            p.displayName = null;
            p.onFire = false;
            p.invisible = false;
            p.outlineColor = 0;
            p.shadowPieces.clear();
            p.leashDatas = null;
            manager.render(p, state.cameraRenderState, p.x - camera.x, p.y - camera.y, p.z - camera.z,
                    new MatrixStack(), queue);
            dispatcher.render();
            immediate.draw();
        } finally {
            RenderSystem.outputColorTextureOverride = null;
            RenderSystem.outputDepthTextureOverride = null;
            if (p instanceof PlayerEntityRenderState player) {
                player.playerName = name;
            }
            p.displayName = displayName;
            p.onFire = fire;
            p.invisible = invisible;
            p.outlineColor = outline;
            p.shadowPieces.addAll(shadows);
            p.leashDatas = leashes;
        }
    }

    private static void composite(TargetEsp.ScanRequest req, EntityRenderState body, Vec3d cam, int width, int height,
                                  int colour, int depth, int maskColour, int maskDepth) {
        STATE.save(4, GlStateBackup.FLAG_BLEND | GlStateBackup.FLAG_CLEAR_COLOR);
        try {
            GlStateBackup.neutral(false);
            init();
            glDisable(GL_BLEND);
            glDepthMask(false);
            INV_PROJ.set(WorldProjection.projectionInverse());
            INV_VIEW.set(WorldProjection.viewInverse());
            float bodyHeight = Math.max(0.4f, body.height);
            RECT.reset();
            double hw = body.width * 0.5 + 0.6;
            RECT.add(body.x - hw, body.y - 0.4, body.z - hw, body.x + hw, body.y + bodyHeight + 0.6, body.z + hw);
            int pad = 8 + (req.glow > 0.001f ? KawaseBlur.reach(4) * 2 : 0);
            if (!RECT.visible(width, height, pad)) {
                return;
            }

            // the band at half resolution, blurred into the glow
            int lw = Math.max(1, width / 2);
            int lh = Math.max(1, height / 2);
            PREP.ensureSize(lw, lh);
            PREP.bindAsOutput();
            glClearColor(0f, 0f, 0f, 0f);
            glClear(GL_COLOR_BUFFER_BIT);
            glBindVertexArray(vertexArray);
            bind(0, depth, nearest);
            bind(1, maskColour, nearest);
            bind(2, maskDepth, nearest);
            bind(3, 0, linear);
            program.bind();
            uniforms(req, body, cam, width, height, bodyHeight, INV_PROJ, INV_VIEW);
            program.setInt("uPass", 0);
            program.setInt("uHasGlow", 0);
            boolean prepHit = RECT.apply(lw, lh, 4);
            if (prepHit) {
                glDrawArrays(GL_TRIANGLES, 0, 3);
            }
            glDisable(GL_SCISSOR_TEST);
            int glowTex = 0;
            if (prepHit && req.glow > 0.001f) {
                blur.render(PREP.texture(), lw, lh, 4, 1f, RECT, pad);
                glowTex = blur.resultTexture();
            }

            // the light, added onto the frame (same program stays bound if blur didn't run — rebind safely)
            glBindFramebuffer(GL_FRAMEBUFFER, framebuffer);
            glFramebufferTexture2D(GL_FRAMEBUFFER, GL_COLOR_ATTACHMENT0, GL_TEXTURE_2D, colour, 0);
            glViewport(0, 0, width, height);
            glEnable(GL_BLEND);
            glBlendFuncSeparate(GL_ONE, GL_ONE, GL_ZERO, GL_ONE);
            glBindVertexArray(vertexArray);
            bind(0, depth, nearest);
            bind(1, maskColour, nearest);
            bind(2, maskDepth, nearest);
            bind(3, glowTex, linear);
            glActiveTexture(GL_TEXTURE0);
            program.bind();
            program.setInt("uPass", 1);
            program.setInt("uHasGlow", glowTex != 0 ? 1 : 0);
            if (RECT.apply(width, height, pad)) {
                glDrawArrays(GL_TRIANGLES, 0, 3);
            }
            glDisable(GL_SCISSOR_TEST);
            glDisable(GL_BLEND);
            for (int unit = 3; unit >= 0; unit--) {
                bind(unit, 0, 0);
            }
        } catch (Throwable t) {
            fail(t);
        } finally {
            if (framebuffer != 0) {
                glBindFramebuffer(GL_FRAMEBUFFER, framebuffer);
                glFramebufferTexture2D(GL_FRAMEBUFFER, GL_COLOR_ATTACHMENT0, GL_TEXTURE_2D, 0, 0);
            }
            STATE.restore();
        }
    }

    private static void uniforms(TargetEsp.ScanRequest req, EntityRenderState body, Vec3d cam, int width, int height,
                                 float bodyHeight, Matrix4f inverse, Matrix4f invView) {
        program.setInt("uBands", req.bands);
        program.setFloat("uScan", req.scan);
        program.setFloat("uScan2", req.scan2);
        program.setFloat("uDir", req.dir);
        program.setFloat("uMotion", req.motion);
        program.setFloat("uThick", req.thick);
        program.setFloat("uAlpha", req.alpha);
        program.setFloat("uGlowAmount", req.glow);
        program.setFloat("uHeight", bodyHeight);
        program.setVec2("uTexel", 1f / width, 1f / height);
        int c0 = req.color;
        int c1 = req.color2;
        program.setVec3("uColor", ((c0 >> 16) & 0xFF) / 255f, ((c0 >> 8) & 0xFF) / 255f, (c0 & 0xFF) / 255f);
        program.setVec3("uColor2", ((c1 >> 16) & 0xFF) / 255f, ((c1 >> 8) & 0xFF) / 255f, (c1 & 0xFF) / 255f);
        program.setVec3("uBase", (float) (body.x - cam.x), (float) (body.y - cam.y), (float) (body.z - cam.z));
        glUniformMatrix4fv(program.uniform("uInvProj"), false, inverse.get(MATRIX));
        glUniformMatrix4fv(program.uniform("uInvView"), false, invView.get(MATRIX));
    }

    private static void bind(int unit, int texture, int sampler) {
        glActiveTexture(GL_TEXTURE0 + unit);
        glBindTexture(GL_TEXTURE_2D, texture);
        glBindSampler(unit, sampler);
    }

    private static void init() {
        if (program != null) {
            return;
        }
        program = ShaderProgram.fromResources("zombie:target_scan", "assets/zombie/fx/fullscreen.vsh",
                "assets/zombie/fx/target_scan.fsh");
        program.bind();
        program.setInt("uDepth", 0);
        program.setInt("uMask", 1);
        program.setInt("uMaskDepth", 2);
        program.setInt("uGlow", 3);
        blur = new KawaseBlur(true);
        vertexArray = glGenVertexArrays();
        linear = sampler(GL_LINEAR);
        nearest = sampler(GL_NEAREST);
        framebuffer = glGenFramebuffers();
    }

    private static int sampler(int filter) {
        int s = glGenSamplers();
        glSamplerParameteri(s, GL_TEXTURE_MIN_FILTER, filter);
        glSamplerParameteri(s, GL_TEXTURE_MAG_FILTER, filter);
        glSamplerParameteri(s, GL_TEXTURE_WRAP_S, GL_CLAMP_TO_EDGE);
        glSamplerParameteri(s, GL_TEXTURE_WRAP_T, GL_CLAMP_TO_EDGE);
        glSamplerParameteri(s, GL_TEXTURE_COMPARE_MODE, GL_NONE);
        return s;
    }

    private static void fail(Throwable t) {
        broken = true;
        failures++;
        retryAt = System.nanoTime() + 3_000_000_000L * failures;
        if (mask != null) {
            try {
                mask.delete();
            } catch (Throwable ignored) {
            }
            mask = null;
        }
        RenderSystem.outputColorTextureOverride = null;
        RenderSystem.outputDepthTextureOverride = null;
        LOGGER.error("Target scan failed (attempt {})", failures, t);
    }
}
