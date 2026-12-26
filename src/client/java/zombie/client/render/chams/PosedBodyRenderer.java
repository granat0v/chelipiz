package zombie.client.render.chams;

import zombie.client.module.impl.visual.KillEffect;
import zombie.client.module.impl.visual.KillPoses;
import zombie.client.render.gl.GlStateBackup;
import zombie.client.render.gl.KawaseBlur;
import zombie.client.render.gl.RenderTarget;
import zombie.client.render.gl.ShaderProgram;
import zombie.client.render.world.WorldProjection;
import com.mojang.blaze3d.systems.RenderSystem;
import java.util.List;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.SimpleFramebuffer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.WorldRenderer;
import net.minecraft.client.render.command.OrderedRenderCommandQueueImpl;
import net.minecraft.client.render.command.RenderDispatcher;
import net.minecraft.client.render.entity.EntityRenderManager;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.client.render.state.WorldRenderState;
import net.minecraft.client.texture.GlTexture;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static org.lwjgl.opengl.GL33C.*;

/**
 * KillEffect's acted-out deaths with the real model: the snapshot of the dead entity is drawn by the game's own
 * entity renderer (skin, second layer, armour, cape, the weapon), posed by {@link KillPoses}.
 * <ul>
 *     <li>While it is solid it goes straight into the frame, lit and depth-tested like any entity;</li>
 *     <li>burning away (Harakiri's end) and the Hologram go through a mask of our own (colour + depth) and the
 *     {@code posed_body} shader: the burn eats the model with glowing edges, the hologram turns it into scanning
 *     light; the glow around the hologram is one blur of its coverage, so it never shows seams.</li>
 * </ul>
 */
public final class PosedBodyRenderer {
    private static final Logger LOGGER = LoggerFactory.getLogger("Zombie/KillEffect");
    private static final GlStateBackup STATE = new GlStateBackup();
    private static final RenderTarget PREP = new RenderTarget(false, false, GL_RGBA16F);
    private static final float[] MATRIX = new float[16];
    private static final Matrix4f INV_PROJ = new Matrix4f();
    private static final Matrix4f INV_VIEW = new Matrix4f();
    private static final BlockPos.Mutable CURSOR = new BlockPos.Mutable();

    private static boolean broken;
    private static long retryAt;
    private static int failures;
    private static SimpleFramebuffer mask;
    /** Pixels the composite can change (see {@link zombie.client.render.gl.ScreenRect}). */
    private static final zombie.client.render.gl.ScreenRect RECT =
            new zombie.client.render.gl.ScreenRect();
    /** The composite compiled per mode (burn / hologram): no dead branch in either. */
    private static ShaderProgram burn;
    private static ShaderProgram holo;

    private static ShaderProgram burnProgram() {
        if (burn == null) {
            burn = ShaderProgram.fromResources("zombie:posed_body_burn", "assets/zombie/fx/fullscreen.vsh",
                    "assets/zombie/fx/posed_body.fsh", "#define MODE 0");
        }
        return burn;
    }

    private static ShaderProgram hologramProgram() {
        if (holo == null) {
            holo = ShaderProgram.fromResources("zombie:posed_body_holo", "assets/zombie/fx/fullscreen.vsh",
                    "assets/zombie/fx/posed_body.fsh", "#define MODE 1");
        }
        return holo;
    }

    private static ShaderProgram composite;
    private static ShaderProgram prepProgram;
    private static KawaseBlur blur;
    private static int vertexArray;
    private static int linear;
    private static int nearest;
    private static int framebuffer;

    private PosedBodyRenderer() {
    }

    public static void afterEntities(WorldRenderState state, EntityRenderManager manager,
                                     OrderedRenderCommandQueueImpl queue, RenderDispatcher dispatcher,
                                     VertexConsumerProvider.Immediate immediate) {
        List<KillPoses.Body> bodies = KillEffect.posedBodies();
        MinecraftClient mc = MinecraftClient.getInstance();
        if (broken && failures < 6 && System.nanoTime() > retryAt) {
            broken = false;
        }
        if (broken || bodies.isEmpty() || mc.world == null || !WorldProjection.isReady()) {
            return;
        }
        long now = System.currentTimeMillis();
        Vec3d camera = state.cameraRenderState.pos;
        try {
            // solid bodies: straight into the frame
            boolean any = false;
            MatrixStack matrices = new MatrixStack();
            for (KillPoses.Body body : bodies) {
                KillPoses.pose(body, now);
                if (body.masked()) {
                    continue;
                }
                prepare(body, mc);
                manager.render(body.state, state.cameraRenderState, body.state.x - camera.x,
                        body.state.y - camera.y, body.state.z - camera.z, matrices, queue);
                any = true;
            }
            if (any) {
                dispatcher.render();
                immediate.draw();
            }
            // burning away and holograms: one at a time through the mask
            for (KillPoses.Body body : bodies) {
                if (body.masked() && visibleAtAll(body)) {
                    prepare(body, mc);
                    masked(body, state, manager, queue, dispatcher, immediate, camera);
                }
            }
        } catch (Throwable t) {
            fail(t);
        }
    }

    private static boolean visibleAtAll(KillPoses.Body body) {
        if (body.type == KillPoses.HOLOGRAM) {
            return body.holoAlpha > 0.01f && body.wipe > 0.005f;
        }
        return body.dissolve < 0.999f;
    }

    /** Where it is drawn this frame and the light there (it may hang two blocks up on the cross). */
    private static void prepare(KillPoses.Body body, MinecraftClient mc) {
        LivingEntityRenderState s = body.state;
        s.x = body.x;
        s.y = body.y;
        s.z = body.z;
        s.outlineColor = 0;
        s.displayName = null;
        s.shadowPieces.clear();
        s.light = body.type == KillPoses.HOLOGRAM ? 0xF000F0
                : WorldRenderer.getLightmapCoordinates(mc.world,
                        CURSOR.set(body.x, body.y + Math.max(0.0, body.height * 0.5), body.z));
    }

    private static void masked(KillPoses.Body body, WorldRenderState state, EntityRenderManager manager,
                               OrderedRenderCommandQueueImpl queue, RenderDispatcher dispatcher,
                               VertexConsumerProvider.Immediate immediate, Vec3d camera) {
        MinecraftClient mc = MinecraftClient.getInstance();
        Framebuffer main = mc.getFramebuffer();
        int width = main.textureWidth;
        int height = main.textureHeight;
        if (width <= 0 || height <= 0) {
            return;
        }
        immediate.draw(net.minecraft.client.render.RenderLayers.waterMask());
        immediate.draw();
        if (mask == null) {
            mask = new SimpleFramebuffer("Zombie posed bodies", width, height, true);
        } else if (mask.textureWidth != width || mask.textureHeight != height) {
            mask.resize(width, height);
        }
        RenderSystem.getDevice().createCommandEncoder().clearColorAndDepthTextures(mask.getColorAttachment(), 0,
                mask.getDepthAttachment(), 1.0);
        boolean fire = body.state.onFire;
        List<net.minecraft.client.render.entity.state.EntityRenderState.LeashData> leashes = body.state.leashDatas;
        RenderSystem.outputColorTextureOverride = mask.getColorAttachmentView();
        RenderSystem.outputDepthTextureOverride = mask.getDepthAttachmentView();
        try {
            body.state.onFire = false;
            body.state.leashDatas = null;
            manager.render(body.state, state.cameraRenderState, body.state.x - camera.x, body.state.y - camera.y,
                    body.state.z - camera.z, new MatrixStack(), queue);
            dispatcher.render();
            immediate.draw();
        } finally {
            RenderSystem.outputColorTextureOverride = null;
            RenderSystem.outputDepthTextureOverride = null;
            body.state.onFire = fire;
            body.state.leashDatas = leashes;
        }
        if (mask.getColorAttachment() instanceof GlTexture maskColour
                && mask.getDepthAttachment() instanceof GlTexture maskDepth
                && main.getColorAttachment() instanceof GlTexture colour
                && main.getDepthAttachment() instanceof GlTexture depth) {
            composite(body, camera, width, height, colour.getGlId(), depth.getGlId(), maskColour.getGlId(),
                    maskDepth.getGlId());
        }
    }

    private static void composite(KillPoses.Body body, Vec3d camera, int width, int height, int colour, int depth,
                                  int maskColour, int maskDepth) {
        STATE.save(4, GlStateBackup.FLAG_BLEND | GlStateBackup.FLAG_CLEAR_COLOR);
        try {
            GlStateBackup.neutral(false);
            init();
            glDisable(GL_BLEND);
            glDepthMask(false);
            INV_PROJ.set(WorldProjection.projectionInverse());
            boolean hologram = body.type == KillPoses.HOLOGRAM;
            double baseY = body.y + (hologram ? bodyLift(body) : 0.0);
            // only around the body (posed bodies may lie or kneel: a box as wide as the body is tall)
            RECT.reset();
            double hw = Math.max(1.0, body.height * 0.75) + 0.4;
            RECT.add(body.x - hw, body.y - 0.6, body.z - hw, body.x + hw,
                    baseY + Math.max(0.5f, body.height) + 0.8, body.z + hw);
            int pad = 10 + (hologram ? KawaseBlur.reach(4) * 2 : 0);
            if (!RECT.visible(width, height, pad)) {
                return;
            }
            int glowTex = 0;
            if (hologram) {
                // visible coverage at half resolution, blurred: the soft light around the hologram
                int lw = Math.max(1, width / 2);
                int lh = Math.max(1, height / 2);
                PREP.ensureSize(lw, lh);
                PREP.bindAsOutput();
                glClearColor(0f, 0f, 0f, 0f);
                glClear(GL_COLOR_BUFFER_BIT);
                glBindVertexArray(vertexArray);
                bind(0, depth, nearest);
                bind(1, maskDepth, nearest);
                prepProgram.bind();
                prepProgram.setFloat("uWalls", 0f);
                glUniformMatrix4fv(prepProgram.uniform("uInvProj"), false, INV_PROJ.get(MATRIX));
                boolean prepHit = RECT.apply(lw, lh, 4);
                if (prepHit) {
                    glDrawArrays(GL_TRIANGLES, 0, 3);
                }
                glDisable(GL_SCISSOR_TEST);
                if (prepHit) {
                    blur.render(PREP.texture(), lw, lh, 4, 1f, RECT, pad);
                    glowTex = blur.resultTexture();
                }
            }

            glBindFramebuffer(GL_FRAMEBUFFER, framebuffer);
            glFramebufferTexture2D(GL_FRAMEBUFFER, GL_COLOR_ATTACHMENT0, GL_TEXTURE_2D, colour, 0);
            glViewport(0, 0, width, height);
            // premultiplied: covered pixels replace the frame, the glow adds light
            glEnable(GL_BLEND);
            glBlendFuncSeparate(GL_ONE, GL_ONE_MINUS_SRC_ALPHA, GL_ZERO, GL_ONE);
            glBindVertexArray(vertexArray);
            bind(0, depth, nearest);
            bind(1, maskColour, nearest);
            bind(2, maskDepth, nearest);
            bind(3, glowTex, linear);
            composite = hologram ? hologramProgram() : burnProgram();
            composite.bind();
            composite.setInt("uDepth", 0);
            composite.setInt("uMask", 1);
            composite.setInt("uMaskDepth", 2);
            composite.setInt("uGlow", 3);
            composite.setInt("uHasGlow", glowTex != 0 ? 1 : 0);
            composite.setInt("uMode", hologram ? 1 : 0);
            composite.setFloat("uProgress", hologram ? body.wipe : body.dissolve);
            composite.setFloat("uAlpha", hologram ? body.holoAlpha : 1f);
            composite.setFloat("uTime", (System.nanoTime() / 1_000_000L % 3_600_000L) / 1000f);
            composite.setFloat("uHeight", Math.max(0.5f, body.height));
            composite.setVec2("uTexel", 1f / width, 1f / height);
            KillEffect fx = KillEffect.instance();
            int c0 = hologram ? (fx != null ? fx.gradient(0f) : 0xFF5EEAD4) : 0xFFFF5A1F;
            int c1 = hologram ? (fx != null ? fx.gradient(1f) : 0xFF60A5FA) : 0xFFFFD58A;
            composite.setVec3("uColor", ((c0 >> 16) & 0xFF) / 255f, ((c0 >> 8) & 0xFF) / 255f, (c0 & 0xFF) / 255f);
            composite.setVec3("uColor2", ((c1 >> 16) & 0xFF) / 255f, ((c1 >> 8) & 0xFF) / 255f, (c1 & 0xFF) / 255f);
            // the body's feet (hologram: risen) relative to the camera, for the burn and the scan lines
            composite.setVec3("uBase", (float) (body.x - camera.x), (float) (baseY - camera.y),
                    (float) (body.z - camera.z));
            composite.setVec2("uForward", -(float) Math.sin(body.yaw), (float) Math.cos(body.yaw));
            glUniformMatrix4fv(composite.uniform("uInvProj"), false, INV_PROJ.get(MATRIX));
            INV_VIEW.set(WorldProjection.viewInverse());
            glUniformMatrix4fv(composite.uniform("uInvView"), false, INV_VIEW.get(MATRIX));
            if (RECT.apply(width, height, glowTex != 0 ? pad : 10)) {
                glDrawArrays(GL_TRIANGLES, 0, 3);
            }
            glDisable(GL_SCISSOR_TEST);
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

    private static double bodyLift(KillPoses.Body body) {
        return body.lift();
    }


    private static void bind(int unit, int texture, int sampler) {
        glActiveTexture(GL_TEXTURE0 + unit);
        glBindTexture(GL_TEXTURE_2D, texture);
        glBindSampler(unit, sampler);
    }

    private static void init() {
        if (composite != null) {
            return;
        }
        String vsh = "assets/zombie/fx/fullscreen.vsh";
        composite = burnProgram();
        prepProgram = ShaderProgram.fromResources("zombie:posed_body_prep", vsh,
                "assets/zombie/fx/player_chams_prep.fsh");
        prepProgram.bind();
        prepProgram.setInt("uDepth", 0);
        prepProgram.setInt("uMaskDepth", 1);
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
        LOGGER.error("Posed kill effects failed (attempt {})", failures, t);
    }
}
