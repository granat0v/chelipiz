package aquamarine.aquamarine2.client.module.impl;

import aquamarine.aquamarine2.client.module.Category;
import aquamarine.aquamarine2.client.module.Module;
import aquamarine.aquamarine2.client.module.setting.BindSetting;
import aquamarine.aquamarine2.client.module.setting.ModeSetting;
import aquamarine.aquamarine2.client.module.setting.MultiSetting;
import aquamarine.aquamarine2.client.module.setting.NumberSetting;
import aquamarine.aquamarine2.client.replay.ReplayClip;
import aquamarine.aquamarine2.client.replay.ReplayScreen;
import net.minecraft.client.render.entity.state.EntityRenderState;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.decoration.ArmorStandEntity;
import net.minecraft.entity.mob.Monster;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.ProjectileEntity;
import net.minecraft.util.math.Vec3d;
import org.lwjgl.glfw.GLFW;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;

/**
 * Replay: keeps the last seconds of the fight around you in memory (the entities as the game draws them, every
 * tick) and plays them back on a key, with another camera: orbiting, free flight or the first-person view.
 */
public final class Replay extends Module {
    private final NumberSetting length = add(new NumberSetting("Length", 10, 4, 20, 1).suffix(" s")
            .describe("How many last seconds are kept"));
    private final BindSetting saveKey = add(new BindSetting("Watch key", GLFW.GLFW_KEY_R)
            .describe("Freezes the last seconds and opens the player"));
    private final MultiSetting record = add(new MultiSetting("Record", List.of("Players", "Mobs", "Projectiles"),
            "Players", "Mobs", "Projectiles"));
    public final ModeSetting camera = add(new ModeSetting("Camera", "Orbit", "Orbit", "Free", "POV")
            .describe("Orbit: circles the action. Free: fly with WASD and the mouse. POV: your own view"));
    private final NumberSetting radius = add(new NumberSetting("Radius", 48, 16, 96, 4).suffix(" bl")
            .describe("Entities further than this are not recorded"));

    private final ArrayDeque<ReplayClip.Frame> frames = new ArrayDeque<>();
    private long tick;

    public Replay() {
        super("Replay", "The last seconds again, from another camera", Category.PLAYER);
    }

    @Override
    public String getSuffix() {
        return frames.size() / 20 + "s";
    }

    @Override
    protected void onDisable() {
        frames.clear();
    }

    @Override
    public void onTick() {
        if (mc.player == null || mc.world == null) {
            frames.clear();
            return;
        }
        if (mc.currentScreen instanceof ReplayScreen) {
            return;
        }
        tick++;
        List<ReplayClip.Actor> actors = new ArrayList<>();
        double max = radius.getFloat() * radius.getFloat();
        try {
            for (Entity e : mc.world.getEntities()) {
                if (!wanted(e) || e.squaredDistanceTo(mc.player) > max) {
                    continue;
                }
                EntityRenderState s = mc.getEntityRenderDispatcher().getAndUpdateRenderState(e, 1f);
                s.displayName = e == mc.player ? null : s.displayName;
                s.outlineColor = 0;
                s.leashDatas = null;
                ReplayClip.Pose pose = null;
                if (e instanceof net.minecraft.entity.LivingEntity l) {
                    pose = new ReplayClip.Pose(l.bodyYaw, l.headYaw, l.getPitch(), Math.max(l.hurtTime,
                            l.deathTime > 0 ? 10 : 0), l.getHandSwingProgress(1f),
                            l.limbAnimator.getAnimationProgress(1f), l.limbAnimator.getAmplitude(1f));
                }
                actors.add(new ReplayClip.Actor(e.getId(), s, e.getX(), e.getY(), e.getZ(), e == mc.player, pose));
                if (actors.size() >= 40) {
                    break;
                }
            }
        } catch (RuntimeException ignored) {
            // a renderer that fails outside of a frame: skip this tick
        }
        Vec3d eye = mc.player.getEyePos();
        frames.addLast(new ReplayClip.Frame(tick, actors, eye.x, eye.y, eye.z, mc.player.getYaw(),
                mc.player.getPitch(), mc.player.getX(), mc.player.getY(), mc.player.getZ()));
        int keep = length.getInt() * 20 + 1;
        while (frames.size() > keep) {
            frames.pollFirst();
        }
    }

    private boolean wanted(Entity e) {
        if (e instanceof PlayerEntity p) {
            return (record.has("Players") || p == mc.player) && !p.isSpectator();
        }
        if (e instanceof ProjectileEntity) {
            return record.has("Projectiles");
        }
        if (e instanceof LivingEntity && !(e instanceof ArmorStandEntity)) {
            return record.has("Mobs") && (e instanceof Monster || e.squaredDistanceTo(mc.player) < 24 * 24);
        }
        return false;
    }

    @Override
    public void onKeyPressed(int key) {
        if (key == saveKey.key() && key != BindSetting.NONE && mc.currentScreen == null && frames.size() > 10) {
            mc.setScreen(new ReplayScreen(new ReplayClip(new ArrayList<>(frames)), camera));
        }
    }

    /** Whether a recorded render state is a living one (its pose fields are interpolated on playback). */
    public static boolean living(EntityRenderState s) {
        return s instanceof LivingEntityRenderState;
    }
}
