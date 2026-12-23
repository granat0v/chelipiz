package zombie.client.module.impl.combat;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import zombie.client.module.Category;
import zombie.client.module.Module;
import zombie.client.module.impl.AntiBot;
import zombie.client.module.impl.Friends;
import zombie.client.util.Anticheat;
import zombie.client.module.setting.BoolSetting;
import zombie.client.module.setting.NumberSetting;

/** Smoothly turns the crosshair toward the target, staying inside human turn speeds. */
public final class AimAssist extends Module {
    private final NumberSetting range = add(new NumberSetting("Range", 3.6, 2.5, 6.0, 0.1, " bl"));
    private final NumberSetting fov = add(new NumberSetting("FOV", 60, 10, 180, 5, "°"));
    private final NumberSetting speed = add(new NumberSetting("Speed", 0.55, 0.05, 1.0, 0.05, "x"));
    private final BoolSetting vertical = add(new BoolSetting("Vertical", true));
    private final BoolSetting clickingOnly = add(new BoolSetting("Clicking only", false));
    private final zombie.client.module.setting.ModeSetting rotation =
            add(new zombie.client.module.setting.ModeSetting("Rotation", "Пакетные", "Пакетные", "Выкл"));
    private final zombie.client.module.setting.ModeSetting bypass =
            add(new zombie.client.module.setting.ModeSetting("Обход", "Грим", "Выкл", "Грим", "Полар"));

    public AimAssist() {
        super("AimAssist", "Smoothly turns the crosshair toward the target within a limited turn speed", Category.COMBAT);
    }

    @Override
    public void onTick() {
        MinecraftClient client = MinecraftClient.getInstance();
        ClientPlayerEntity player = client.player;
        if (player == null || client.world == null || player.isSpectator() || !player.isAlive()
                || client.currentScreen != null && !(client.currentScreen instanceof zombie.client.ui.clickgui.ClickGuiScreen)) {
            return;
        }
        if (clickingOnly.enabled() && !client.options.attackKey.isPressed()) {
            return;
        }
        float cap = Anticheat.turnPerTick(bypass.get()) * speed.getFloat();
        double reach = range.get();
        double halfFov = fov.get() / 2.0;
        Vec3d eyes = player.getEyePos();
        float bestScore = Float.MAX_VALUE;
        float bestYaw = 0f;
        float bestPitch = 0f;
        double bestX = 0;
        double bestY = 0;
        double bestZ = 0;
        for (Entity entity : client.world.getEntities()) {
            if (!(entity instanceof PlayerEntity target) || target == player || !target.isAlive()
                    || target.isSpectator() || Friends.protects(target) || AntiBot.isBot(target)) {
                continue;
            }
            if (target.getBoundingBox().squaredMagnitude(eyes) > reach * reach) {
                continue;
            }
            float[] r = rotations(player, target);
            float yawDiff = MathHelper.wrapDegrees(r[0] - player.getYaw());
            float pitchDiff = r[1] - player.getPitch();
            if (Math.abs(yawDiff) > halfFov || Math.abs(pitchDiff) > halfFov) {
                continue;
            }
            float score = Math.abs(yawDiff) + Math.abs(pitchDiff);
            if (score < bestScore) {
                bestScore = score;
                bestYaw = yawDiff;
                bestPitch = pitchDiff;
                var center = target.getBoundingBox().getCenter();
                bestX = center.x;
                bestY = center.y;
                bestZ = center.z;
            }
        }
        if (bestScore == Float.MAX_VALUE) {
            return;
        }
        if (rotation.is("Выкл")) {
            return;
        }
        // packet rotations only: the camera never moves, the server sees a human turn instead
        double aimY = vertical.enabled() ? bestY : player.getEyePos().y;
        zombie.client.util.Rotations.aimAt(bestX, aimY, bestZ,
                Anticheat.turnPerTick(bypass.get()) * speed.getFloat(),
                Anticheat.gcdRotations(bypass.get()), Anticheat.moveFixConeDeg(bypass.get()));
    }

    private static float[] rotations(ClientPlayerEntity player, Entity target) {
        Vec3d eyes = player.getEyePos();
        Vec3d aim = target.getBoundingBox().getCenter();
        double dx = aim.x - eyes.x;
        double dy = aim.y - eyes.y;
        double dz = aim.z - eyes.z;
        double flat = Math.sqrt(dx * dx + dz * dz);
        float yaw = (float) Math.toDegrees(Math.atan2(dz, dx)) - 90f;
        float pitch = (float) -Math.toDegrees(Math.atan2(dy, flat));
        return new float[]{yaw, MathHelper.clamp(pitch, -90f, 90f)};
    }
}
