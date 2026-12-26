package zombie.client.render.chams;

import zombie.client.module.impl.render.Chams;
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
import net.minecraft.client.texture.GlTexture;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.command.OrderedRenderCommandQueueImpl;
import net.minecraft.client.render.command.RenderDispatcher;
import net.minecraft.client.render.entity.EntityRenderManager;
import net.minecraft.client.render.entity.state.EntityRenderState;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.client.render.entity.state.EndCrystalEntityRenderState;
import net.minecraft.client.render.state.WorldRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.text.Text;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static org.lwjgl.opengl.GL33C.*;

/**
 * Player chams. Right after the world's entities are drawn (before translucent blocks), the players are drawn a
 * second time into a framebuffer of our own — skin colour and their own depth, with nothing in front of them. That
 * mask, compared with the world's depth, tells which pixels of a player are visible and which are behind a wall;
 * the {@code player_chams} shader then redraws those pixels over the frame.
 */
public final class PlayerChamsRenderer {
    private static final Logger LOGGER = LoggerFactory.getLogger("Zombie/Chams");
    private static final GlStateBackup STATE = new GlStateBackup();

    private static boolean broken;
    private static long retryAt;
    private static int failures;
    private static boolean rendering;
    private static SimpleFramebuffer mask;
    private static ShaderProgram composite;
    /** The composite compiled once per mode (lazily), see {@link ShaderProgram#inject}. */
    private static final ShaderProgram[] COMPOSITES = new ShaderProgram[8];

    private static ShaderProgram compositeFor(int mode) {
        int i = Math.max(0, Math.min(COMPOSITES.length - 1, mode));
        if (COMPOSITES[i] == null) {
            COMPOSITES[i] = ShaderProgram.fromResources("zombie:player_chams_" + i,
                    "assets/zombie/fx/fullscreen.vsh", "assets/zombie/fx/player_chams.fsh",
                    "#define MODE " + i);
        }
        return COMPOSITES[i];
    }
    private static ShaderProgram prepProgram;
    private static ShaderProgram backProgram;
    private static boolean haveBefore;
    private static KawaseBlur maskBlur;
    private static KawaseBlur sceneBlur;
    private static int vertexArray;
    private static int linear;
    private static int nearest;
    private static int framebuffer;
    private static final RenderTarget SCENE = new RenderTarget();
    private static final RenderTarget BEFORE = new RenderTarget();
    private static final RenderTarget BACK = new RenderTarget();
    private static final RenderTarget PREP = new RenderTarget(false, false, GL_RGBA16F);
    private static final float[] PARAMS = new float[8];
    private static final float[] MATRIX = new float[16];
    private static final Matrix4f INV_PROJ = new Matrix4f();
    private static final Matrix4f INV_VIEW = new Matrix4f();
    private static final List<EntityRenderState> PLAYERS = new ArrayList<>();
    private static final List<EntityRenderState> FRIENDS = new ArrayList<>();
    private static long lastNanos;
    private static float time;

    /** Only glass (0), crystals (2) and chrome (4) sample the frame behind the player (uBack / uBlur). */
    private static boolean needsBack(int mode) {
        return mode == 0 || mode == 2 || mode == 4;
    }

    private PlayerChamsRenderer() {
    }

    /** Whether the chams pass is drawing players into the mask right now. */
    public static boolean isRendering() {
        return rendering;
    }

    /**
     * Called inside the world's main pass right before the entities are submitted: keeps a copy of the frame (sky
     * and terrain) — what glass and crystals show behind a visible player.
     */
    public static void beforeEntities(WorldRenderState state) {
        haveBefore = false;
        Chams module = Chams.active();
        MinecraftClient mc = MinecraftClient.getInstance();
        if (broken && failures < 6 && System.nanoTime() > retryAt) {
            broken = false;
        }
        if (broken || module == null || rendering || mc.world == null || !needsBack(module.mode())
                || !hasPlayers(state, module)) {
            return;
        }
        Framebuffer main = mc.getFramebuffer();
        if (!(main.getColorAttachment() instanceof GlTexture colour)
                || main.textureWidth <= 0 || main.textureHeight <= 0) {
            return;
        }
        STATE.save(1, 0);
        try {
            GlStateBackup.neutral(false);
            init();
            copy(colour.getGlId(), BEFORE, main.textureWidth, main.textureHeight);
            haveBefore = true;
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

    private static boolean hasPlayers(WorldRenderState state, Chams module) {
        for (EntityRenderState s : state.entityRenderStates) {
            if (wanted(s, module)) {
                return true;
            }
        }
        return false;
    }

    /** Players (by the module's own rules) and, when asked for, end crystals. */
    private static boolean wanted(EntityRenderState s, Chams module) {
        if (s.invisible) {
            return false;
        }
        if (s instanceof PlayerEntityRenderState p) {
            return module.applies(p.id);
        }
        return s instanceof EndCrystalEntityRenderState && module.endCrystals();
    }

    /**
     * Called inside the world's main pass, after the entities were drawn and before the block-breaking overlay and
     * translucent terrain.
     */
    public static void afterEntities(WorldRenderState state, EntityRenderManager manager,
                                     OrderedRenderCommandQueueImpl queue, RenderDispatcher dispatcher,
                                     VertexConsumerProvider.Immediate immediate) {
        Chams module = Chams.active();
        MinecraftClient mc = MinecraftClient.getInstance();
        if (broken && failures < 6 && System.nanoTime() > retryAt) {
            broken = false;
        }
        if (broken || module == null || rendering || mc.world == null || !WorldProjection.isReady()) {
            return;
        }
        if (!hasPlayers(state, module)) {
            haveBefore = false;
            return;
        }
        PLAYERS.clear();
        FRIENDS.clear();
        for (EntityRenderState s : state.entityRenderStates) {
            if (wanted(s, module)) {
                PLAYERS.add(s);
            }
        }
        if (PLAYERS.isEmpty()) {
            haveBefore = false;
            return;
        }
        // friends: a second pass in the friend colour, only when one is on screen
        for (int i = PLAYERS.size() - 1; i >= 0; i--) {
            if (PLAYERS.get(i) instanceof PlayerEntityRenderState ps
                    && zombie.client.module.impl.Friends.colours(ps.id, "Chams")) {
                FRIENDS.add(PLAYERS.remove(i));
            }
        }
        try {
            if (!PLAYERS.isEmpty()) {
                friendColour = 0;
                pass(state, PLAYERS, manager, queue, dispatcher, immediate, module, mc);
            }
            if (!FRIENDS.isEmpty() && !broken) {
                friendColour = zombie.client.module.impl.Friends.colour();
                try {
                    pass(state, FRIENDS, manager, queue, dispatcher, immediate, module, mc);
                } finally {
                    friendColour = 0;
                }
            }
        } finally {
            // clear only after both enemies and friends passes finish so friends still refract BEFORE
            haveBefore = false;
        }
    }

    private static int friendColour;

    private static void pass(WorldRenderState state, List<EntityRenderState> players, EntityRenderManager manager,
                             OrderedRenderCommandQueueImpl queue, RenderDispatcher dispatcher,
                             VertexConsumerProvider.Immediate immediate, Chams module, MinecraftClient mc) {
        Framebuffer main = mc.getFramebuffer();
        int width = main.textureWidth;
        int height = main.textureHeight;
        if (width <= 0 || height <= 0) {
            return;
        }
        try {
            // whatever vanilla still has buffered goes to the screen now, not into our mask
            immediate.draw(net.minecraft.client.render.RenderLayers.waterMask());
            immediate.draw();
            if (mask == null) {
                mask = new SimpleFramebuffer("Zombie chams", width, height, true);
            } else if (mask.textureWidth != width || mask.textureHeight != height) {
                mask.resize(width, height);
            }
            RenderSystem.getDevice().createCommandEncoder().clearColorAndDepthTextures(mask.getColorAttachment(), 0,
                    mask.getDepthAttachment(), 1.0);
            zombie.client.dev.FxProfiler.lapStart();
            drawMask(state, players, manager, queue, dispatcher, immediate);
            zombie.client.dev.FxProfiler.lap("c.mask");
        } catch (Throwable t) {
            fail(t);
            return;
        }
        if (mask.getColorAttachment() instanceof GlTexture maskColour
                && mask.getDepthAttachment() instanceof GlTexture maskDepth
                && main.getColorAttachment() instanceof GlTexture colour
                && main.getDepthAttachment() instanceof GlTexture depth) {
            RECT.reset();
            for (EntityRenderState p : players) {
                // generous: swinging limbs, armour, capes and elytra reach outside the hitbox
                double hw = p.width * 0.5 + 0.6;
                RECT.add(p.x - hw, p.y - 0.4, p.z - hw, p.x + hw, p.y + p.height + 0.6, p.z + hw);
            }
            composite(module, width, height, colour.getGlId(), depth.getGlId(), maskColour.getGlId(),
                    maskDepth.getGlId());
        }
    }

    private static void drawMask(WorldRenderState state, List<EntityRenderState> players,
                                 EntityRenderManager manager, OrderedRenderCommandQueueImpl queue,
                                 RenderDispatcher dispatcher, VertexConsumerProvider.Immediate immediate) {
        Vec3d camera = state.cameraRenderState.pos;
        int n = players.size();
        Text[] names = new Text[n];
        Text[] displayNames = new Text[n];
        boolean[] fire = new boolean[n];
        net.minecraft.util.math.Vec3d[] beams = new net.minecraft.util.math.Vec3d[n];
        int[] outline = new int[n];
        List<List<EntityRenderState.ShadowPiece>> shadows = new ArrayList<>(n);
        List<List<EntityRenderState.LeashData>> leashes = new ArrayList<>(n);
        rendering = true;
        RenderSystem.outputColorTextureOverride = mask.getColorAttachmentView();
        RenderSystem.outputDepthTextureOverride = mask.getDepthAttachmentView();
        try {
            MatrixStack matrices = new MatrixStack();
            for (int i = 0; i < n; i++) {
                EntityRenderState p = players.get(i);
                // only the body: no name, fire, shadow, leash, crystal beam or vanilla glow outline in the mask
                if (p instanceof PlayerEntityRenderState player) {
                    names[i] = player.playerName;
                    player.playerName = null;
                }
                if (p instanceof EndCrystalEntityRenderState crystal) {
                    beams[i] = crystal.beamOffset;
                    crystal.beamOffset = null;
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
            rendering = false;
            for (int i = 0; i < n; i++) {
                EntityRenderState p = players.get(i);
                if (p instanceof PlayerEntityRenderState player) {
                    player.playerName = names[i];
                }
                if (p instanceof EndCrystalEntityRenderState crystal) {
                    crystal.beamOffset = beams[i];
                }
                p.displayName = displayNames[i];
                p.onFire = fire[i];
                p.outlineColor = outline[i];
                p.shadowPieces.addAll(shadows.get(i));
                p.leashDatas = leashes.get(i);
            }
        }
    }

    /** Pixels the composite can change: the players, their outline and their halo. */
    private static final zombie.client.render.gl.ScreenRect RECT =
            new zombie.client.render.gl.ScreenRect();

    /** How far (full-resolution pixels) the halo of the mode reaches outside the silhouette. */
    private static int padding(Chams module, int height) {
        int pad = (int) Math.ceil(module.outlinePx() * Math.max(1f, height / 1080f)) + 8;
        int mode = module.mode();
        if (mode == 1 || mode == 3 || mode == 5) {
            pad += KawaseBlur.reach(module.maskBlur()) * 2;
        }
        return pad;
    }

    private static void composite(Chams module, int width, int height, int colour, int depth, int maskColour,
                                  int maskDepth) {
        long now = System.nanoTime();
        float dt = lastNanos == 0L ? 1f / 60f : Math.min(0.1f, Math.max(0f, (now - lastNanos) / 1.0e9f));
        lastNanos = now;
        time = (time + dt * module.speed()) % 3600f;

        int pad = padding(module, height);
        if (!RECT.visible(width, height, pad)) {
            return;
        }
        int mode = module.mode();
        boolean useBack = needsBack(mode);
        int sceneStrength = useBack ? module.sceneBlur() : 0;
        int sceneCopyPad = pad + (sceneStrength > 0 ? KawaseBlur.reach(sceneStrength) * 2 + 16 : 16);

        STATE.save(7, GlStateBackup.FLAG_BLEND | GlStateBackup.FLAG_CLEAR_COLOR);
        try {
            GlStateBackup.neutral(false);
            init();
            glDisable(GL_BLEND);
            glDepthMask(false);
            zombie.client.dev.FxProfiler.lapStart();
            copyRegion(colour, SCENE, width, height, sceneCopyPad);
            zombie.client.dev.FxProfiler.lap("c.copy");

            // coverage at half resolution: r everything, g only the visible part — blurred into the glow
            int lw = Math.max(1, width / 2);
            int lh = Math.max(1, height / 2);
            PREP.ensureSize(lw, lh);
            PREP.bindAsOutput();
            glBindVertexArray(vertexArray);
            bind(0, depth, nearest);
            bind(1, maskDepth, nearest);
            prepProgram.bind();
            prepProgram.setFloat("uWalls", module.throughWalls() ? 1f : 0f);
            INV_PROJ.set(WorldProjection.projectionInverse());
            glUniformMatrix4fv(prepProgram.uniform("uInvProj"), false, INV_PROJ.get(MATRIX));
            // only around the players: the rest is plain "no coverage"
            glClearColor(0f, 0f, 0f, 1f);
            glClear(GL_COLOR_BUFFER_BIT);
            if (RECT.apply(lw, lh, 4)) {
                glDrawArrays(GL_TRIANGLES, 0, 3);
            }
            glDisable(GL_SCISSOR_TEST);
            // the frame without the visible players (only glass, crystals and chrome read uBack / uBlur)
            int backTexture = SCENE.texture();
            if (useBack && haveBefore && BEFORE.width() == width && BEFORE.height() == height) {
                // outside the players it is just the frame: a sub-rect blit, and the shader only where they are
                copyRegion(SCENE.texture(), BACK, width, height, sceneCopyPad);
                BACK.bindAsOutput();
                bind(0, SCENE.texture(), linear);
                bind(1, BEFORE.texture(), linear);
                bind(2, PREP.texture(), linear);
                backProgram.bind();
                if (RECT.apply(width, height, 8)) {
                    glDrawArrays(GL_TRIANGLES, 0, 3);
                }
                glDisable(GL_SCISSOR_TEST);
                backTexture = BACK.texture();
            }
            zombie.client.dev.FxProfiler.lap("c.prepBack");
            maskBlur.render(PREP.texture(), lw, lh, module.maskBlur(), 1f, RECT, pad);
            int glow = maskBlur.resultTexture();
            int blurred = backTexture;
            if (sceneStrength > 0) {
                sceneBlur.render(backTexture, width, height, sceneStrength, 1f, RECT, pad);
                blurred = sceneBlur.resultTexture();
            }

            zombie.client.dev.FxProfiler.lap("c.blur");
            glBindFramebuffer(GL_FRAMEBUFFER, framebuffer);
            glFramebufferTexture2D(GL_FRAMEBUFFER, GL_COLOR_ATTACHMENT0, GL_TEXTURE_2D, colour, 0);
            glViewport(0, 0, width, height);
            glBindVertexArray(vertexArray);
            bind(0, SCENE.texture(), linear);
            bind(1, blurred, linear);
            bind(2, depth, nearest);
            bind(3, maskColour, nearest);
            bind(4, maskDepth, nearest);
            bind(5, glow, linear);
            bind(6, backTexture, linear);
            glActiveTexture(GL_TEXTURE0);

            composite = compositeFor(module.mode());
            composite.bind();
            composite.setInt("uScene", 0);
            composite.setInt("uBlur", 1);
            composite.setInt("uDepth", 2);
            composite.setInt("uMask", 3);
            composite.setInt("uMaskDepth", 4);
            composite.setInt("uGlow", 5);
            composite.setInt("uBack", 6);
            composite.setVec2("uTexel", 1f / width, 1f / height);
            boolean onScreen = RECT.apply(width, height, padding(module, height));
            composite.setFloat("uScale", height / 1080f);
            float outlinePx = module.outlinePx() * Math.max(1f, height / 1080f);
            composite.setFloat("uGate", KawaseBlur.reach(module.maskBlur()) * 2 >= outlinePx * 2 + 4 ? 1f : 0f);
            composite.setFloat("uTime", time);
            composite.setInt("uMode", module.mode());
            composite.setFloat("uOpacity", module.opacity());
            composite.setFloat("uWalls", module.wallsOpacity());
            composite.setFloat("uSkin", module.skin());
            composite.setFloat("uOutline", module.outlinePx() * Math.max(1f, height / 1080f));
            int a = friendColour != 0 ? friendColour : module.colourA();
            int b = friendColour != 0 ? zombie.client.fxutil.ColorUtil.lerp(friendColour, 0xFFFFFFFF, 0.35f)
                    : module.colourB();
            composite.setVec3("uColA", ((a >> 16) & 0xFF) / 255f, ((a >> 8) & 0xFF) / 255f, (a & 0xFF) / 255f);
            composite.setVec3("uColB", ((b >> 16) & 0xFF) / 255f, ((b >> 8) & 0xFF) / 255f, (b & 0xFF) / 255f);
            glUniformMatrix4fv(composite.uniform("uInvProj"), false, INV_PROJ.get(MATRIX));
            INV_VIEW.set(WorldProjection.viewInverse());
            glUniformMatrix4fv(composite.uniform("uInvView"), false, INV_VIEW.get(MATRIX));
            composite.setVec3("uCamera", (float) (WorldProjection.cameraX() % 512.0),
                    (float) (WorldProjection.cameraY() % 512.0), (float) (WorldProjection.cameraZ() % 512.0));
            module.params(PARAMS);
            glUniform1fv(composite.uniform("uP"), PARAMS);
            if (onScreen) {
                glDrawArrays(GL_TRIANGLES, 0, 3);
            }
            glDisable(GL_SCISSOR_TEST);
            zombie.client.dev.FxProfiler.lap("c.comp");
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

    // ================================================================== helpers

    private static void bind(int unit, int texture, int sampler) {
        glActiveTexture(GL_TEXTURE0 + unit);
        glBindTexture(GL_TEXTURE_2D, texture);
        glBindSampler(unit, sampler);
    }

    private static void copy(int sourceTexture, RenderTarget target, int width, int height) {
        target.ensureSize(width, height);
        glBindFramebuffer(GL_READ_FRAMEBUFFER, framebuffer);
        glFramebufferTexture2D(GL_READ_FRAMEBUFFER, GL_COLOR_ATTACHMENT0, GL_TEXTURE_2D, sourceTexture, 0);
        target.bindAsOutput();
        glBindFramebuffer(GL_READ_FRAMEBUFFER, framebuffer);
        if (glCheckFramebufferStatus(GL_READ_FRAMEBUFFER) == GL_FRAMEBUFFER_COMPLETE
                && glCheckFramebufferStatus(GL_DRAW_FRAMEBUFFER) == GL_FRAMEBUFFER_COMPLETE) {
            glBlitFramebuffer(0, 0, width, height, 0, 0, width, height, GL_COLOR_BUFFER_BIT, GL_NEAREST);
        }
    }

    private static void copyRegion(int sourceTexture, RenderTarget target, int width, int height, int padPx) {
        target.ensureSize(width, height);
        glBindFramebuffer(GL_READ_FRAMEBUFFER, framebuffer);
        glFramebufferTexture2D(GL_READ_FRAMEBUFFER, GL_COLOR_ATTACHMENT0, GL_TEXTURE_2D, sourceTexture, 0);
        target.bindAsOutput();
        glBindFramebuffer(GL_READ_FRAMEBUFFER, framebuffer);
        RECT.blit(width, height, padPx);
    }

    private static void init() {
        if (prepProgram != null) {
            return;
        }
        String vsh = "assets/zombie/fx/fullscreen.vsh";
        prepProgram = ShaderProgram.fromResources("zombie:player_chams_prep", vsh,
                "assets/zombie/fx/player_chams_prep.fsh");
        prepProgram.bind();
        prepProgram.setInt("uDepth", 0);
        prepProgram.setInt("uMaskDepth", 1);
        backProgram = ShaderProgram.fromResources("zombie:player_chams_back", vsh,
                "assets/zombie/fx/player_chams_back.fsh");
        backProgram.bind();
        backProgram.setInt("uScene", 0);
        backProgram.setInt("uBefore", 1);
        backProgram.setInt("uPrep", 2);
        maskBlur = new KawaseBlur();
        sceneBlur = new KawaseBlur();
        vertexArray = glGenVertexArrays();
        linear = sampler(GL_LINEAR, GL_LINEAR);
        nearest = sampler(GL_NEAREST, GL_NEAREST);
        framebuffer = glGenFramebuffers();
    }

    private static int sampler(int min, int mag) {
        int s = glGenSamplers();
        glSamplerParameteri(s, GL_TEXTURE_MIN_FILTER, min);
        glSamplerParameteri(s, GL_TEXTURE_MAG_FILTER, mag);
        glSamplerParameteri(s, GL_TEXTURE_WRAP_S, GL_CLAMP_TO_EDGE);
        glSamplerParameteri(s, GL_TEXTURE_WRAP_T, GL_CLAMP_TO_EDGE);
        glSamplerParameteri(s, GL_TEXTURE_COMPARE_MODE, GL_NONE);
        return s;
    }

    private static void fail(Throwable t) {
        broken = true;
        failures++;
        retryAt = System.nanoTime() + 3_000_000_000L * failures;
        rendering = false;
        haveBefore = false;
        if (mask != null) {
            try {
                mask.delete();
            } catch (Throwable ignored) {
            }
            mask = null;
        }
        RenderSystem.outputColorTextureOverride = null;
        RenderSystem.outputDepthTextureOverride = null;
        LOGGER.error("Chams failed (attempt {})", failures, t);
    }
}
