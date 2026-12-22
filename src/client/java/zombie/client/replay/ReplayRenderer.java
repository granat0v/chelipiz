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
    private static ReplayClip cachedClip;
    private static final Map<Integer, Entity> REBUILT = new HashMap<>();

    private ReplayRenderer() {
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
