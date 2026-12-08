package aquamarine.aquamarine2.client.replay;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.command.OrderedRenderCommandQueueImpl;
import net.minecraft.client.render.command.RenderDispatcher;
import net.minecraft.client.render.entity.EntityRenderManager;
import net.minecraft.client.render.entity.state.EntityRenderState;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.client.render.state.WorldRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.projectile.ProjectileEntity;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.HashMap;
import java.util.Map;

/**
 * Draws the recorded entities of the open replay instead of the real ones: positions and the main pose angles are
 * interpolated between the two ticks around the shown time, so playback is smooth at any speed.
 */
public final class ReplayRenderer {
    private static final Logger LOG = LoggerFactory.getLogger("aquamarine2/replay");
    private static boolean broken;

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

    public static void afterEntities(WorldRenderState state, EntityRenderManager manager,
                                     OrderedRenderCommandQueueImpl queue, RenderDispatcher dispatcher,
                                     VertexConsumerProvider.Immediate immediate) {
        ReplayScreen screen = ReplayScreen.current();
        if (screen == null || broken || MinecraftClient.getInstance().world == null) {
            return;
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
                EntityRenderState s = actor.state();
                double x = MathHelper.lerp(a, actor.x(), to.x());
                double y = MathHelper.lerp(a, actor.y(), to.y());
                double z = MathHelper.lerp(a, actor.z(), to.z());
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
                    // the red hit flash: on for the hurt ticks, exactly like in the game
                    l.hurt = p0.hurtTime() > 0;
                    if (l instanceof net.minecraft.client.render.entity.state.ArmedEntityRenderState arm) {
                        float s0 = p0.swing();
                        float s1 = p1.swing() < s0 ? 1f : p1.swing(); // the swing ended between the two ticks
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
}
