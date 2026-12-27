package zombie.client.replay;

import com.mojang.authlib.GameProfile;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.OtherClientPlayerEntity;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.command.OrderedRenderCommandQueueImpl;
import net.minecraft.client.render.command.RenderDispatcher;
import net.minecraft.client.render.entity.EntityRenderManager;
import net.minecraft.client.render.entity.state.EntityRenderState;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.client.render.state.WorldRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.projectile.ProjectileEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/**
 * Draws the recorded entities of the open replay instead of the real ones: positions and pose angles are
 * interpolated between frames so playback is smooth at any speed and sample rate (10 Hz or 20 Hz).
 * For saved {@code .zrep} clips loaded from disk, lightweight local entity proxies are rebuilt on demand.
 */
public final class ReplayRenderer {
    private static final Logger LOG = LoggerFactory.getLogger("zombie/replay");
    private static final EquipmentSlot[] GEAR_SLOTS = {
            EquipmentSlot.MAINHAND, EquipmentSlot.OFFHAND,
            EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET
    };
    private static boolean broken;
    private static boolean cachedActive;
    private static net.minecraft.client.render.item.HeldItemRenderer heldItemRenderer;
    private static ReplayClip cachedClip;
    private static final Map<Integer, Entity> REBUILT = new HashMap<>();
    private static final Map<String, ItemStack> STACK_CACHE = new HashMap<>();

    private ReplayRenderer() {
    }

    public static void captureHeldItemRenderer(net.minecraft.client.render.item.HeldItemRenderer renderer) {
        if (renderer != null) {
            heldItemRenderer = renderer;
        }
    }

    /** True while a replay is open in first-person POV mode (replaces vanilla hand with recorded items/swings). */
    public static boolean povHandActive() {
        ReplayScreen s = ReplayScreen.current();
        return s != null && s.cameraMode == 2;
    }

    private static ItemStack cachedStack(String id) {
        if (id == null || id.isEmpty()) {
            return ItemStack.EMPTY;
        }
        return STACK_CACHE.computeIfAbsent(id, k -> {
            Identifier parsed = Identifier.tryParse(k);
            if (parsed != null && Registries.ITEM.containsId(parsed)) {
                return new ItemStack(Registries.ITEM.get(parsed));
            }
            return ItemStack.EMPTY;
        });
    }

    /**
     * Renders the recorded first-person items (sword, totem, shield, food, bow...) locked to the camera
     * orientation with swing, hurt-tilt, walk-bob, item-use and spinning totem-pop animations.
     */
    private static void renderReplayHands(ReplayScreen screen, MinecraftClient mc, WorldRenderState state,
                                          OrderedRenderCommandQueueImpl queue, RenderDispatcher dispatcher,
                                          VertexConsumerProvider.Immediate immediate) {
        if (screen.cameraMode != 2 || mc.player == null || mc.world == null || heldItemRenderer == null) {
            return;
        }
        float f = screen.frame();
        int i = (int) Math.floor(f);
        float a = f - i;
        ReplayClip.Frame A = screen.clip.frame(i);
        ReplayClip.Frame B = screen.clip.frame(i + 1);
        ReplayClip.HandState h0 = A.hand() != null ? A.hand() : ReplayClip.HandState.EMPTY;
        ReplayClip.HandState h1 = B.hand() != null ? B.hand() : h0;

        ItemStack mainStack = cachedStack(h0.mainItem());
        ItemStack offStack = cachedStack(h0.offItem());
        float swing = h1.swing() < h0.swing() ? MathHelper.lerp(a, h0.swing(), 1f) : MathHelper.lerp(a, h0.swing(), h1.swing());
        if (swing >= 0.999f) {
            swing = 0f;
        }
        float useTicks = MathHelper.lerp(a, h0.useTicks(), h1.useTicks());
        float hurt = Math.max(0f, h0.hurt()) / 10f;
        float totem = MathHelper.lerp(a, h0.totemProgress(), h1.totemProgress());
        if (mainStack.isEmpty() && offStack.isEmpty() && totem <= 0.01f) {
            return;
        }

        try {
            // Lock hand space directly to the camera rotation from WorldProjection (100% verified 1.21.11 API)
            if (!zombie.client.render.world.WorldProjection.isReady()) {
                return;
            }
            org.joml.Matrix4f invView = new org.joml.Matrix4f(zombie.client.render.world.WorldProjection.view()).invert();
            org.joml.Quaternionf camRot = invView.getUnnormalizedRotation(new org.joml.Quaternionf());
            int light = 0x00D000D0; // Crisp readable first-person light independent of sky occlusion

            MatrixStack matrices = new MatrixStack();
            matrices.push();
            matrices.multiply(camRot);

            double dx = B.selfX() - A.selfX();
            double dz = B.selfZ() - A.selfZ();
            float moveAmp = Math.min(1f, (float) Math.sqrt(dx * dx + dz * dz) * 3.8f);
            float walkT = (screen.frame() * screen.clip.ticksPerFrame()) * 0.42f;
            float bobX = (float) Math.cos(walkT) * 0.022f * moveAmp;
            float bobY = (float) Math.abs(Math.sin(walkT)) * -0.018f * moveAmp;
            float hurtRoll = hurt > 0f ? (float) Math.sin(hurt * Math.PI) * 0.14f : 0f;

            // Right (main) hand
            if (!mainStack.isEmpty()) {
                matrices.push();
                float sMain = !h0.swingOff() ? swing : 0f;
                float sqrtS = (float) Math.sqrt(sMain);
                float sx = -0.36f * (float) Math.sin(sqrtS * Math.PI);
                float sy = 0.18f * (float) Math.sin(sqrtS * Math.PI * 2.0);
                float sz = -0.18f * (float) Math.sin(sMain * Math.PI);
                matrices.translate(0.50f + bobX + sx, -0.44f + bobY + sy, -0.68f + sz);
                if (h0.using() && !h0.useOff()) {
                    float eat = (float) Math.sin(useTicks * 1.4f) * 0.035f;
                    matrices.translate(-0.08f, 0.07f + eat, 0.06f);
                    matrices.multiply(net.minecraft.util.math.RotationAxis.POSITIVE_Y.rotationDegrees(42f));
                }
                matrices.multiply(net.minecraft.util.math.RotationAxis.POSITIVE_Y.rotationDegrees(
                        45f - 45f * (float) Math.sin(sMain * sMain * Math.PI)));
                matrices.multiply(net.minecraft.util.math.RotationAxis.POSITIVE_Z.rotationDegrees(
                        -20f * (float) Math.sin(sqrtS * Math.PI) + hurtRoll * 28f));
                matrices.multiply(net.minecraft.util.math.RotationAxis.POSITIVE_X.rotationDegrees(
                        -78f * (float) Math.sin(sqrtS * Math.PI)));
                matrices.multiply(net.minecraft.util.math.RotationAxis.POSITIVE_Y.rotationDegrees(-45f));
                matrices.scale(0.85f, 0.85f, 0.85f);
                heldItemRenderer.renderItem(mc.player, mainStack,
                        net.minecraft.item.ItemDisplayContext.FIRST_PERSON_RIGHT_HAND,
                        matrices, queue, light);
                matrices.pop();
            }

            // Left (off) hand — totem, shield, golden apple
            if (!offStack.isEmpty()) {
                matrices.push();
                float sOff = h0.swingOff() ? swing : 0f;
                float sqrtS = (float) Math.sqrt(sOff);
                float sx = 0.36f * (float) Math.sin(sqrtS * Math.PI);
                float sy = 0.18f * (float) Math.sin(sqrtS * Math.PI * 2.0);
                float sz = -0.18f * (float) Math.sin(sOff * Math.PI);
                matrices.translate(-0.50f - bobX + sx, -0.44f + bobY + sy, -0.68f + sz);
                if (h0.using() && h0.useOff()) {
                    float eat = (float) Math.sin(useTicks * 1.4f) * 0.035f;
                    matrices.translate(0.11f, 0.07f + eat, 0.06f);
                    matrices.multiply(net.minecraft.util.math.RotationAxis.POSITIVE_Y.rotationDegrees(-42f));
                }
                matrices.multiply(net.minecraft.util.math.RotationAxis.POSITIVE_Y.rotationDegrees(
                        -45f + 45f * (float) Math.sin(sOff * sOff * Math.PI)));
                matrices.multiply(net.minecraft.util.math.RotationAxis.POSITIVE_Z.rotationDegrees(
                        20f * (float) Math.sin(sqrtS * Math.PI) - hurtRoll * 28f));
                matrices.multiply(net.minecraft.util.math.RotationAxis.POSITIVE_X.rotationDegrees(
                        -78f * (float) Math.sin(sqrtS * Math.PI)));
                matrices.multiply(net.minecraft.util.math.RotationAxis.POSITIVE_Y.rotationDegrees(45f));
                matrices.scale(0.85f, 0.85f, 0.85f);
                heldItemRenderer.renderItem(mc.player, offStack,
                        net.minecraft.item.ItemDisplayContext.FIRST_PERSON_LEFT_HAND,
                        matrices, queue, light);
                matrices.pop();
            }

            // Spinning 3D totem of undying pop animation in front of POV camera
            if (totem > 0.01f) {
                float p = 1f - totem;
                float popScale = 0.10f + 0.56f * (float) Math.sin(Math.min(1f, p * 1.15f) * Math.PI);
                matrices.push();
                matrices.translate(0f, -0.04f + 0.06f * (float) Math.sin(p * Math.PI), -0.92f);
                matrices.multiply(net.minecraft.util.math.RotationAxis.POSITIVE_Y.rotationDegrees(p * 360f * 2.2f));
                matrices.multiply(net.minecraft.util.math.RotationAxis.POSITIVE_Z.rotationDegrees((float) Math.sin(p * Math.PI * 3.0) * 14f));
                matrices.scale(popScale, popScale, popScale);
                heldItemRenderer.renderItem(mc.player, cachedStack("minecraft:totem_of_undying"),
                        net.minecraft.item.ItemDisplayContext.FIXED,
                        matrices, queue, 0x00F000F0);
                matrices.pop();
            }
            matrices.pop();
            dispatcher.render();
            immediate.draw();
        } catch (Throwable t) {
            if (!cachedActive) {
                cachedActive = true;
                LOG.warn("Replay POV hand render failed once", t);
            }
        }
    }

    private static float swingOf(LivingEntityRenderState l) {
        return l instanceof net.minecraft.client.render.entity.state.ArmedEntityRenderState arm
                ? arm.handSwingProgress : 0f;
    }

    public static boolean active() {
        return ReplayScreen.current() != null;
    }

    /** Real entities that the replay replaces are not drawn while it is open. */
    public static boolean hides(Entity entity) {
        return active() && (entity instanceof LivingEntity || entity instanceof ProjectileEntity);
    }

    public static void clearCache() {
        cachedClip = null;
        REBUILT.clear();
    }

    public static void afterEntities(WorldRenderState state, EntityRenderManager manager,
                                     OrderedRenderCommandQueueImpl queue, RenderDispatcher dispatcher,
                                     VertexConsumerProvider.Immediate immediate) {
        ReplayScreen screen = ReplayScreen.current();
        MinecraftClient mc = MinecraftClient.getInstance();
        if (screen == null || broken || mc.world == null) {
            return;
        }
        if (cachedClip != screen.clip) {
            cachedClip = screen.clip;
            REBUILT.clear();
        }
        float f = screen.frame();
        int i = (int) Math.floor(f);
        float a = f - i;
        ReplayClip.Frame A = screen.clip.frame(i);
        ReplayClip.Frame B = screen.clip.frame(i + 1);
        Map<Integer, ReplayClip.Actor> next = new HashMap<>();
        for (ReplayClip.Actor actor : B.actors()) {
            next.put(actor.id(), actor);
        }
        Vec3d camera = state.cameraRenderState.pos;
        MatrixStack matrices = new MatrixStack();
        java.util.List<LivingEntityRenderState> touched = new java.util.ArrayList<>();
        java.util.List<float[]> saved = new java.util.ArrayList<>();
        try {
            for (ReplayClip.Actor actor : A.actors()) {
                if (actor.self() && screen.cameraMode == 2) {
                    continue;
                }
                ReplayClip.Actor to = next.getOrDefault(actor.id(), actor);
                double x = MathHelper.lerp(a, actor.x(), to.x());
                double y = MathHelper.lerp(a, actor.y(), to.y());
                double z = MathHelper.lerp(a, actor.z(), to.z());

                EntityRenderState s = actor.state();
                if (s == null) {
                    s = rebuildState(mc, manager, actor, x, y, z);
                    if (s == null) {
                        continue;
                    }
                }
                s.x = x;
                s.y = y;
                s.z = z;
                s.outlineColor = 0;
                s.shadowPieces.clear();
                if (s instanceof LivingEntityRenderState l && actor.pose() != null) {
                    ReplayClip.Pose p0 = actor.pose();
                    ReplayClip.Pose p1 = to.pose() != null ? to.pose() : p0;
                    saved.add(new float[]{l.bodyYaw, l.relativeHeadYaw, l.pitch, l.limbSwingAnimationProgress,
                            l.limbSwingAmplitude, l.age, l.hurt ? 1f : 0f, swingOf(l)});
                    touched.add(l);
                    float body = p0.bodyYaw() + MathHelper.wrapDegrees(p1.bodyYaw() - p0.bodyYaw()) * a;
                    float head = p0.headYaw() + MathHelper.wrapDegrees(p1.headYaw() - p0.headYaw()) * a;
                    l.bodyYaw = body;
                    l.relativeHeadYaw = MathHelper.wrapDegrees(head - body);
                    l.pitch = MathHelper.lerp(a, p0.pitch(), p1.pitch());
                    if (l.flipUpsideDown) {
                        l.pitch = -l.pitch;
                        l.relativeHeadYaw = -l.relativeHeadYaw;
                    }
                    l.limbSwingAnimationProgress = MathHelper.lerp(a, p0.limb(), p1.limb());
                    l.limbSwingAmplitude = MathHelper.lerp(a, p0.limbAmp(), p1.limbAmp());
                    if (to.state() instanceof LivingEntityRenderState m && m != l) {
                        l.age = MathHelper.lerp(a, l.age, m.age);
                    }
                    l.hurt = p0.hurtTime() > 0;
                    if (l instanceof net.minecraft.client.render.entity.state.ArmedEntityRenderState arm) {
                        float s0 = p0.swing();
                        float s1 = p1.swing() < s0 ? 1f : p1.swing();
                        arm.handSwingProgress = Math.min(1f, MathHelper.lerp(a, s0, s1)) >= 1f && p1.swing() < s0
                                ? 0f : MathHelper.lerp(a, s0, s1);
                    }
                }
                manager.render(s, state.cameraRenderState, x - camera.x, y - camera.y, z - camera.z, matrices, queue);
            }
            renderReplayHands(screen, mc, state, queue, dispatcher, immediate);
            dispatcher.render();
            immediate.draw();
        } catch (Throwable t) {
            broken = true;
            LOG.error("Replay rendering failed, disabled until restart", t);
        } finally {
            for (int k = 0; k < touched.size(); k++) {
                LivingEntityRenderState l = touched.get(k);
                float[] v = saved.get(k);
                l.bodyYaw = v[0];
                l.relativeHeadYaw = v[1];
                l.pitch = v[2];
                l.limbSwingAnimationProgress = v[3];
                l.limbSwingAmplitude = v[4];
                l.age = v[5];
                l.hurt = v[6] > 0.5f;
                if (l instanceof net.minecraft.client.render.entity.state.ArmedEntityRenderState arm) {
                    arm.handSwingProgress = v[7];
                }
            }
        }
    }

    private static EntityRenderState rebuildState(MinecraftClient mc, EntityRenderManager manager,
                                                  ReplayClip.Actor actor, double x, double y, double z) {
        ReplayClip.ActorMeta meta = actor.meta();
        if (meta == null || mc.world == null) {
            return null;
        }
        Entity entity = REBUILT.get(actor.id());
        if (entity == null) {
            try {
                if ("minecraft:player".equals(meta.typeId())) {
                    UUID uuid;
                    try {
                        uuid = meta.uuid() != null && !meta.uuid().isEmpty() ? UUID.fromString(meta.uuid()) : UUID.randomUUID();
                    } catch (IllegalArgumentException e) {
                        uuid = UUID.randomUUID();
                    }
                    String name = meta.name() == null || meta.name().isEmpty() ? "Player" : meta.name();
                    entity = new OtherClientPlayerEntity(mc.world, new GameProfile(uuid, name));
                } else {
                    Identifier id = Identifier.tryParse(meta.typeId());
                    if (id != null && Registries.ENTITY_TYPE.containsId(id)) {
                        EntityType<?> type = Registries.ENTITY_TYPE.get(id);
                        entity = type.create(mc.world, SpawnReason.LOAD);
                    }
                }
            } catch (Throwable ignored) {
                return null;
            }
            if (entity == null) {
                return null;
            }
            REBUILT.put(actor.id(), entity);
        }
        entity.setPosition(x, y, z);
        if (entity instanceof LivingEntity living && meta.gear() != null) {
            String[] gear = meta.gear();
            for (int i = 0; i < Math.min(GEAR_SLOTS.length, gear.length); i++) {
                String g = gear[i];
                if (g == null || g.isEmpty()) {
                    living.equipStack(GEAR_SLOTS[i], ItemStack.EMPTY);
                } else {
                    Identifier id = Identifier.tryParse(g);
                    if (id != null && Registries.ITEM.containsId(id)) {
                        living.equipStack(GEAR_SLOTS[i], new ItemStack(Registries.ITEM.get(id)));
                    }
                }
            }
        }
        EntityRenderState rs = manager.getAndUpdateRenderState(entity, 1f);
        if (actor.self()) {
            rs.displayName = null;
        }
        return rs;
    }
}
