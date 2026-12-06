package aquamarine.aquamarine2.client.module.impl;

import aquamarine.aquamarine2.client.module.Category;
import aquamarine.aquamarine2.client.module.Module;
import aquamarine.aquamarine2.client.module.setting.BoolSetting;
import aquamarine.aquamarine2.client.module.setting.ModeSetting;
import aquamarine.aquamarine2.client.module.setting.NumberSetting;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.util.math.Vec2f;
import net.minecraft.util.math.Vec3d;

/**
 * Faster movement. Strafe hops and keeps full speed in the air toward the pressed direction;
 * Ground only speeds up walking on the ground.
 */
public final class Speed extends Module {
    /** Horizontal speed of vanilla sprinting on flat ground, blocks per tick. */
    private static final double SPRINT_SPEED = 0.2873;

    private final ModeSetting mode = add(new ModeSetting("Режим", "Strafe", "Strafe", "Ground"));
    private final NumberSetting multiplier = add(new NumberSetting("Скорость", 1.25, 1.0, 3.0, 0.05, "x"));
    private final BoolSetting autoJump = add(new BoolSetting("Прыгать на ходу", true).visibleWhen(() -> mode.is("Strafe")));

    public Speed() {
        super("Speed", "Быстрее бег по земле и в прыжке", Category.MOVEMENT);
    }

    @Override
    public String suffix() {
        return mode.get();
    }

    @Override
    public void onTick() {
        ClientPlayerEntity player = MinecraftClient.getInstance().player;
        if (player == null || player.isSneaking() || player.isTouchingWater() || player.isInLava() || player.hasVehicle()
                || player.getAbilities().flying || player.isGliding() || player.isClimbing()) {
            return;
        }
        Vec2f input = player.input.getMovementInput();
        if (input.lengthSquared() < 1.0e-4f) {
            return;
        }
        double speed = SPRINT_SPEED * multiplier.get();
        if (mode.is("Ground")) {
            if (player.isOnGround()) {
                apply(player, input, speed);
            }
            return;
        }
        if (player.isOnGround() && autoJump.enabled()) {
            player.jump();
        }
        // in the air keep the current horizontal speed, but point it where the keys say
        Vec3d v = player.getVelocity();
        double current = Math.sqrt(v.x * v.x + v.z * v.z);
        apply(player, input, player.isOnGround() ? speed : Math.max(current, speed * 0.92));
    }

    private static void apply(ClientPlayerEntity player, Vec2f input, double speed) {
        double forward = input.y;
        double strafe = input.x;
        double length = Math.sqrt(forward * forward + strafe * strafe);
        forward /= length;
        strafe /= length;
        double yaw = Math.toRadians(player.getYaw());
        double sin = Math.sin(yaw);
        double cos = Math.cos(yaw);
        double x = strafe * cos - forward * sin;
        double z = forward * cos + strafe * sin;
        Vec3d v = player.getVelocity();
        player.setVelocity(x * speed, v.y, z * speed);
    }
}
