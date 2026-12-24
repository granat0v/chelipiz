package zombie.client.module.impl.combat;

import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.Hand;
import net.minecraft.util.math.MathHelper;
import zombie.client.module.Category;
import zombie.client.module.Module;
import zombie.client.util.Anticheat;
import zombie.client.module.setting.BoolSetting;
import zombie.client.module.setting.NumberSetting;

/**
 * Attacks slightly beyond vanilla reach, probabilistically and only near the
 * crosshair. The effective range is capped by the server profile (Grim: 3.0).
 */
public final class Reach extends Module {
    private final NumberSetting range = add(new NumberSetting("Range", 3.15, 3.0, 3.5, 0.05, " bl"));
    private final NumberSetting angle = add(new NumberSetting("Angle", 3.5, 1.0, 15.0, 0.5, "°"));
    private final NumberSetting chance = add(new NumberSetting("Chance", 35, 5, 100, 5, "%"));
    private final BoolSetting onlyMoving = add(new BoolSetting("Only moving", true));
    private final zombie.client.module.setting.ModeSetting bypass =
            add(new zombie.client.module.setting.ModeSetting("Обход", "Грим", "Выкл", "Грим", "Полар"));

    private long nextAt;

    public Reach() {
        super("Reach", "Attacks slightly beyond vanilla reach, probabilistically", Category.COMBAT);
    }

    @Override
    public void onTickStart() {
        MinecraftClient client = MinecraftClient.getInstance();
        ClientPlayerEntity player = client.player;
        if (player == null || client.world == null || client.interactionManager == null || !player.isAlive()
                || !client.options.attackKey.isPressed()
                || client.currentScreen != null && !(client.currentScreen instanceof zombie.client.ui.clickgui.ClickGuiScreen)) {
            return;
        }
        long now = System.currentTimeMillis();
        if (now < nextAt) {
            return;
        }
        double cap = Math.min(range.get(), Anticheat.reachCap(bypass.get()));
        double halfAngle = angle.get() / 2.0;
        PlayerEntity best = null;
        double bestScore = Double.MAX_VALUE;
        for (var entity : client.world.getEntities()) {
            if (!(entity instanceof PlayerEntity target) || target == player || !target.isAlive()
                    || target.isSpectator()) {
                continue;
            }
            double distance = target.getBoundingBox().getCenter().distanceTo(player.getEyePos());
            if (distance <= 3.0 || distance > cap) {
                continue; // vanilla reach already covers the short zone
            }
            double yawTo = Math.toDegrees(Math.atan2(
                    target.getZ() - player.getZ(), target.getX() - player.getX())) - 90.0;
            double yawDiff = Math.abs(MathHelper.wrapDegrees((float) (yawTo - player.getYaw())));
            if (yawDiff > halfAngle) {
                continue;
            }
            if (distance < bestScore) {
                bestScore = distance;
                best = target;
            }
        }
        if (best == null) {
            return;
        }
        if (onlyMoving.enabled() && player.getVelocity().horizontalLengthSquared() < 1.0e-3) {
            return;
        }
        if (ThreadLocalRandom.current().nextDouble() * 100.0 > chance.get()) {
            nextAt = now + 120L;
            return;
        }
        // no extra look packet — and the hit is gated on the ray this tick's movement packet
        // will actually carry: the server judges the attack against exactly that packet
        float[] packetLook = zombie.client.util.Rotations.lookThisTick();
        if (!zombie.client.util.CombatRay.hitsBox(player.getEyePos(), packetLook[0], packetLook[1],
                best.getBoundingBox(), 0.1)) {
            return;
        }
        client.interactionManager.attackEntity(player, best);
        player.swingHand(Hand.MAIN_HAND);
        nextAt = now + 350L;
    }
}
