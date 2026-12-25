package zombie.client.render.chams;

import zombie.client.module.impl.visual.Esp;
import zombie.client.render.gl.GlStateBackup;
import zombie.client.render.gl.KawaseBlur;
import zombie.client.render.gl.RenderTarget;
import zombie.client.render.gl.ShaderProgram;
import zombie.client.render.world.WorldProjection;
import com.mojang.blaze3d.systems.RenderSystem;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.SimpleFramebuffer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.command.OrderedRenderCommandQueueImpl;
import net.minecraft.client.render.command.RenderDispatcher;
import net.minecraft.client.render.entity.EntityRenderManager;
import net.minecraft.client.render.entity.state.BipedEntityRenderState;
import net.minecraft.client.render.entity.state.EntityRenderState;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.client.render.state.WorldRenderState;
import net.minecraft.client.texture.GlTexture;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static org.lwjgl.opengl.GL33C.*;

/**
 * ESP "Model": the chosen entities are drawn a second time into a mask of our own (colour + their own depth). Where
 * the mask lies behind the world's depth the {@code esp_model} shader shows the model through the blocks, lightly
 * tinted, with an outline and a bloom halo blurred from the hidden coverage (one blur for everything — no seams).
 */
public final class EspModelRenderer {
    private static final Logger LOGGER = LoggerFactory.getLogger("Zombie/EspModel");
    private static final GlStateBackup STATE = new GlStateBackup();
    private static final RenderTarget SCENE = new RenderTarget();
    private static final RenderTarget PREP = new RenderTarget(false, false, GL_RGBA16F);
    private static final float[] MATRIX = new float[16];
    private static final Matrix4f INV_PROJ = new Matrix4f();

    private static boolean broken;
    private static long retryAt;
    private static int failures;
    private static SimpleFramebuffer mask;
    private static ShaderProgram composite;
    /** Pixels the composite can change (see {@link zombie.client.render.gl.ScreenRect}). */
    private static final zombie.client.render.gl.ScreenRect RECT =
            new zombie.client.render.gl.ScreenRect();
    private static ShaderProgram prepProgram;
    private static KawaseBlur blur;
    private static int vertexArray;
    private static int linear;
    private static int nearest;
    private static int framebuffer;

    private EspModelRenderer() {
    }

    /** How a group of entities is drawn: the ESP look, or a ghost (Breadcrumbs). */
    public interface Look {
        boolean armour();

        float opacity();

        float tint();

        float glow();

        float outline();

        int colour();

        /** 0: only the parts hidden behind blocks (ESP); 1: only the visible parts, as a hologram (ghosts). */
        default int mode() {
            return 0;
        }
    }

    private static Look espLook(Esp module) {
        return new Look() {
            public boolean armour() {
                return module.modelArmour();
            }

            public float opacity() {
                return module.modelOpacity();
            }

            public float tint() {
                return module.modelTint();
            }

            public float glow() {
                return module.modelGlow();
            }

            public float outline() {
                return module.modelOutline();
            }

            public int colour() {
                return module.modelColour();
            }
        };
    }

    /**
     * Draws standalone render states (snapshots that are not in the world's list: ghosts, replays) with a look.
     * Called from the same place as {@link #afterEntities}.
     */
    public static void renderStates(WorldRenderState state, EntityRenderManager manager,
                                    OrderedRenderCommandQueueImpl queue, RenderDispatcher dispatcher,
                                    VertexConsumerProvider.Immediate immediate, List<EntityRenderState> list,
                                    Look look) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (broken && failures < 6 && System.nanoTime() > retryAt) {
            broken = false;
        }
        if (broken || list.isEmpty() || mc.world == null || !WorldProjection.isReady()) {
            return;
        }
        colourOverride = 0;
        pass(state, new ArrayList<>(list), manager, queue, dispatcher, immediate, look, mc);
    }

    public static void afterEntities(WorldRenderState state, EntityRenderManager manager,
                                     OrderedRenderCommandQueueImpl queue, RenderDispatcher dispatcher,
                                     VertexConsumerProvider.Immediate immediate) {
        Esp module = Esp.models();
        MinecraftClient mc = MinecraftClient.getInstance();
        if (broken && failures < 6 && System.nanoTime() > retryAt) {
            broken = false;
        }
        if (broken || module == null || mc.world == null || !WorldProjection.isReady()) {
            return;
        }
        List<EntityRenderState> list = new ArrayList<>();
        for (EntityRenderState s : state.entityRenderStates) {
            if (module.wantsModel(s)) {
                list.add(s);
            }
        }
        if (list.isEmpty()) {
            return;
        }
        // friends get their own pass in the friend colour (only when one is on screen)
        List<EntityRenderState> friends = null;
        for (int i = list.size() - 1; i >= 0; i--) {
            if (list.get(i) instanceof PlayerEntityRenderState ps
                    && zombie.client.module.impl.Friends.colours(ps.id, "ESP")) {
                if (friends == null) {
                    friends = new ArrayList<>();
                }
                friends.add(list.remove(i));
            }
        }
        if (!list.isEmpty()) {
            colourOverride = 0;
            pass(state, list, manager, queue, dispatcher, immediate, espLook(module), mc);
        }
        if (friends != null && !broken) {
            colourOverride = zombie.client.module.impl.Friends.colour();
            try {
                pass(state, friends, manager, queue, dispatcher, immediate, espLook(module), mc);
            } finally {
                colourOverride = 0;
            }
        }
    }

    private static int colourOverride;

    private static void pass(WorldRenderState state, List<EntityRenderState> list, EntityRenderManager manager,
                             OrderedRenderCommandQueueImpl queue, RenderDispatcher dispatcher,
                             VertexConsumerProvider.Immediate immediate, Look module, MinecraftClient mc) {
        Framebuffer main = mc.getFramebuffer();
        int width = main.textureWidth;
        int height = main.textureHeight;
        if (width <= 0 || height <= 0) {
            return;
        }
        try {
            immediate.draw(net.minecraft.client.render.RenderLayers.waterMask());
            immediate.draw();
            if (mask == null) {
                mask = new SimpleFramebuffer("Zombie ESP models", width, height, true);
            } else if (mask.textureWidth != width || mask.textureHeight != height) {
                mask.resize(width, height);
            }
            RenderSystem.getDevice().createCommandEncoder().clearColorAndDepthTextures(mask.getColorAttachment(), 0,
                    mask.getDepthAttachment(), 1.0);
            drawMask(state, list, manager, queue, dispatcher, immediate, module.armour());
        } catch (Throwable t) {
            fail(t);
            return;
        }
        if (mask.getColorAttachment() instanceof GlTexture maskColour
                && mask.getDepthAttachment() instanceof GlTexture maskDepth
                && main.getColorAttachment() instanceof GlTexture colour
                && main.getDepthAttachment() instanceof GlTexture depth) {
            RECT.reset();
            for (EntityRenderState p : list) {
                double hw = p.width * 0.5 + 0.6;
                RECT.add(p.x - hw, p.y - 0.4, p.z - hw, p.x + hw, p.y + p.height + 0.6, p.z + hw);
            }
            composite(module, width, height, colour.getGlId(), depth.getGlId(), maskColour.getGlId(),
                    maskDepth.getGlId());
        }
    }

    private static void drawMask(WorldRenderState state, List<EntityRenderState> list, EntityRenderManager manager,
                                 OrderedRenderCommandQueueImpl queue, RenderDispatcher dispatcher,
                                 VertexConsumerProvider.Immediate immediate, boolean armour) {
        Vec3d camera = state.cameraRenderState.pos;
        int n = list.size();
        Text[] names = new Text[n];
        Text[] displayNames = new Text[n];
        boolean[] fire = new boolean[n];
        int[] outline = new int[n];
        ItemStack[][] gear = new ItemStack[n][];
        List<List<EntityRenderState.ShadowPiece>> shadows = new ArrayList<>(n);
        List<List<EntityRenderState.LeashData>> leashes = new ArrayList<>(n);
        RenderSystem.outputColorTextureOverride = mask.getColorAttachmentView();
        RenderSystem.outputDepthTextureOverride = mask.getDepthAttachmentView();
        try {
            MatrixStack matrices = new MatrixStack();
            for (int i = 0; i < n; i++) {
                EntityRenderState p = list.get(i);
                if (p instanceof PlayerEntityRenderState player) {
                    names[i] = player.playerName;
                    player.playerName = null;
                }
                if (!armour && p instanceof BipedEntityRenderState biped) {
                    gear[i] = new ItemStack[]{biped.equippedHeadStack, biped.equippedChestStack,
                            biped.equippedLegsStack, biped.equippedFeetStack};
                    biped.equippedHeadStack = ItemStack.EMPTY;
                    biped.equippedChestStack = ItemStack.EMPTY;
                    biped.equippedLegsStack = ItemStack.EMPTY;
                    biped.equippedFeetStack = ItemStack.EMPTY;
                }
                displayNames[i] = p.displayName;
                fire[i] = p.onFire;
                outline[i] = p.outlineColor;
                shadows.add(new ArrayList<>(p.shadowPieces));
                leashes.add(p.leashDatas);
                p.displayName = null;
                p.onFire = false;
                p.outlineColor = 0;
                p.shadowPieces.clear();
                p.leashDatas = null;
                manager.render(p, state.cameraRenderState, p.x - camera.x, p.y - camera.y, p.z - camera.z, matrices,
                        queue);
            }
            dispatcher.render();
            immediate.draw();
        } finally {
            RenderSystem.outputColorTextureOverride = null;
            RenderSystem.outputDepthTextureOverride = null;
            for (int i = 0; i < n; i++) {
                EntityRenderState p = list.get(i);
                if (p instanceof PlayerEntityRenderState player) {
                    player.playerName = names[i];
                }
                if (gear[i] != null && p instanceof BipedEntityRenderState biped) {
                    biped.equippedHeadStack = gear[i][0];
                    biped.equippedChestStack = gear[i][1];
                    biped.equippedLegsStack = gear[i][2];
                    biped.equippedFeetStack = gear[i][3];
                }
                p.displayName = displayNames[i];
                p.onFire = fire[i];
                p.outlineColor = outline[i];
                p.shadowPieces.addAll(shadows.get(i));
                p.leashDatas = leashes.get(i);
            }
        }
    }

    private static void composite(Look module, int width, int height, int colour, int depth, int maskColour,
                                  int maskDepth) {
        float glow = module.glow();
        int pad = (int) Math.ceil(module.outline() * Math.max(1f, height / 1080f)) + 8
                + (glow > 0.001f ? KawaseBlur.reach(5) * 2 : 0);
        if (!RECT.visible(width, height, pad)) {
            return;
        }
        STATE.save(5, GlStateBackup.FLAG_BLEND | GlStateBackup.FLAG_CLEAR_COLOR);
        try {
            GlStateBackup.neutral(false);
            init();
            glDisable(GL_BLEND);
            glDepthMask(false);
            // only the region around the entities needs to be copied aside
            SCENE.ensureSize(width, height);
            glBindFramebuffer(GL_READ_FRAMEBUFFER, framebuffer);
            glFramebufferTexture2D(GL_READ_FRAMEBUFFER, GL_COLOR_ATTACHMENT0, GL_TEXTURE_2D, colour, 0);
            SCENE.bindAsOutput();
            glBindFramebuffer(GL_READ_FRAMEBUFFER, framebuffer);
            RECT.blit(width, height, pad);

            INV_PROJ.set(WorldProjection.projectionInverse());
            // coverage at half resolution (r all, g visible) — the hidden part is blurred into the halo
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
            prepProgram.setFloat("uWalls", 1f);
            glUniformMatrix4fv(prepProgram.uniform("uInvProj"), false, INV_PROJ.get(MATRIX));
            boolean prepHit = RECT.apply(lw, lh, 4);
            if (prepHit) {
                glDrawArrays(GL_TRIANGLES, 0, 3);
            }
            glDisable(GL_SCISSOR_TEST);
            int glowTex = 0;
            if (prepHit && glow > 0.001f) {
                blur.render(PREP.texture(), lw, lh, 5, 1f, RECT, pad);
                glowTex = blur.resultTexture();
            }

            glBindFramebuffer(GL_FRAMEBUFFER, framebuffer);
            glFramebufferTexture2D(GL_FRAMEBUFFER, GL_COLOR_ATTACHMENT0, GL_TEXTURE_2D, colour, 0);
            if (glCheckFramebufferStatus(GL_FRAMEBUFFER) != GL_FRAMEBUFFER_COMPLETE) {
                return;
            }
            glViewport(0, 0, width, height);
            glBindVertexArray(vertexArray);
            bind(0, SCENE.texture(), linear);
            bind(1, depth, nearest);
            bind(2, maskColour, nearest);
            bind(3, maskDepth, nearest);
            bind(4, glowTex, linear);
            glActiveTexture(GL_TEXTURE0);
            composite.bind();
            composite.setInt("uHasGlow", glowTex != 0 ? 1 : 0);
            composite.setVec2("uTexel", 1f / width, 1f / height);
            composite.setFloat("uOpacity", module.opacity());
            composite.setFloat("uTint", module.tint());
            composite.setInt("uMode", module.mode());
            composite.setFloat("uGlowAmount", glow);
            composite.setFloat("uOutline", module.outline() * Math.max(1f, height / 1080f));
            composite.setFloat("uTime", (System.nanoTime() / 1_000_000L % 3_600_000L) / 1000f);
            int c = colourOverride != 0 ? colourOverride : module.colour();
            composite.setVec3("uColor", ((c >> 16) & 0xFF) / 255f, ((c >> 8) & 0xFF) / 255f, (c & 0xFF) / 255f);
            glUniformMatrix4fv(composite.uniform("uInvProj"), false, INV_PROJ.get(MATRIX));
            // only around the entities: outline, rim and halo never reach further
            if (RECT.apply(width, height, pad)) {
                glDrawArrays(GL_TRIANGLES, 0, 3);
            }
            glDisable(GL_SCISSOR_TEST);
            for (int unit = 4; unit >= 0; unit--) {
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
        composite = ShaderProgram.fromResources("zombie:esp_model", vsh, "assets/zombie/fx/esp_model.fsh");
        composite.bind();
        composite.setInt("uScene", 0);
        composite.setInt("uDepth", 1);
        composite.setInt("uMask", 2);
        composite.setInt("uMaskDepth", 3);
        composite.setInt("uGlow", 4);
        prepProgram = ShaderProgram.fromResources("zombie:esp_model_prep", vsh,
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
        LOGGER.error("ESP models failed (attempt {})", failures, t);
    }
}
