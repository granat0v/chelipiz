package zombie.client.module.impl.combat;

import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import zombie.client.module.Category;
import zombie.client.module.Module;
import zombie.client.module.impl.Friends;
import zombie.client.module.impl.ServerProfile;
import zombie.client.module.impl.combat.fake.DamageMath;
import zombie.client.module.setting.BoolSetting;
import zombie.client.module.setting.NumberSetting;
import zombie.client.util.Clicks;
import zombie.client.util.Rotations;

/** Places and breaks end crystals near the target with human-like timing. */
public final class AutoCrystal extends Module {
    private final NumberSetting range = add(new NumberSetting("Range", 5.0, 3.0, 6.0, 0.1, " bl"));
    private final NumberSetting minDamage = add(new NumberSetting("Min damage", 6.0, 1.0, 20.0, 0.5));
    private final NumberSetting maxSelf = add(new NumberSetting("Max self", 8.0, 1.0, 20.0, 0.5));
    private final NumberSetting placeDelay = add(new NumberSetting("Place delay", 90, 20, 500, 10, " ms"));
    private final NumberSetting breakDelay = add(new NumberSetting("Break delay", 60, 20, 500, 10, " ms"));
    private final BoolSetting rotate = add(new BoolSetting("Rotate", true));

    private long nextPlaceAt;
    private long nextBreakAt;

    public AutoCrystal() {
        super("AutoCrystal", "Places and breaks end crystals near the target with human-like timing", Category.COMBAT);
    }

    @Override
    public void onTick() {
        MinecraftClient client = MinecraftClient.getInstance();
        ClientPlayerEntity player = client.player;
        if (player == null || client.world == null || client.interactionManager == null || !player.isAlive()
                || client.currentScreen != null && !(client.currentScreen instanceof zombie.client.ui.clickgui.ClickGuiScreen)) {
            return;
        }
        long now = System.currentTimeMillis();
        PlayerEntity target = nearestTarget(client, player);
        double reach = range.get();

        // Break: the best crystal already placed near the target.
        if (now >= nextBreakAt) {
            EndCrystalEntity best = null;
            double bestDamage = minDamage.get();
            for (var entity : client.world.getEntities()) {
                if (!(entity instanceof EndCrystalEntity crystal)) {
                    continue;
                }
                if (!crystal.isAlive() || target == null
                        || crystal.squaredDistanceTo(player) > reach * reach) {
                    continue;
                }
                double toTarget = DamageMath.explosion(
                        new Vec3d(crystal.getX(), crystal.getY(), crystal.getZ())
                                .distanceTo(target.getBoundingBox().getCenter()), 6.0f, 1.0f);
                double self = DamageMath.explosion(
                        new Vec3d(crystal.getX(), crystal.getY(), crystal.getZ())
                                .distanceTo(player.getEyePos()), 6.0f, 1.0f);
                if (toTarget >= bestDamage && self <= maxSelf.get()) {
                    bestDamage = toTarget;
                    best = crystal;
                }
            }
            if (best != null) {
                if (rotate.enabled()) {
                    Rotations.aimAt(best.getX(), best.getY() + 0.25, best.getZ());
                    if (!Rotations.isSettled(25f)) {
                        return; // the look the server has is not on the crystal yet
                    }
                }
                client.interactionManager.attackEntity(player, best);
                player.swingHand(Hand.MAIN_HAND);
                nextBreakAt = now + delay(breakDelay.getInt());
            }
        }

        // Place: best base block near the target.
        if (target == null || now < nextPlaceAt) {
            return;
        }
        int crystalSlot = findHotbar(player, Items.END_CRYSTAL);
        if (crystalSlot < 0) {
            return;
        }
        BlockPos targetBase = target.getBlockPos();
        BlockPos bestBase = null;
        double bestDamage = minDamage.get();
        double limit = reach * reach;
        for (int dx = -2; dx <= 2; dx++) {
            for (int dy = -1; dy <= 1; dy++) {
                for (int dz = -2; dz <= 2; dz++) {
                    BlockPos base = targetBase.add(dx, dy, dz);
                    if (player.squaredDistanceTo(base.getX() + 0.5, base.getY() + 0.5, base.getZ() + 0.5) > limit) {
                        continue;
                    }
                    var block = client.world.getBlockState(base).getBlock();
                    if ((block != Blocks.OBSIDIAN && block != Blocks.BEDROCK)
                            || !client.world.getBlockState(base.up()).isAir()
                            || !client.world.getBlockState(base.up(2)).isAir()) {
                        continue;
                    }
                    Vec3d crystalPos = new Vec3d(base.getX() + 0.5, base.getY() + 1.0, base.getZ() + 0.5);
                    double toTarget = DamageMath.explosion(
                            crystalPos.distanceTo(target.getBoundingBox().getCenter()), 6.0f, 1.0f);
                    double self = DamageMath.explosion(crystalPos.distanceTo(player.getEyePos()), 6.0f, 1.0f);
                    if (toTarget >= bestDamage && self <= maxSelf.get()) {
                        bestDamage = toTarget;
                        bestBase = base;
                    }
                }
            }
        }
        if (bestBase == null) {
            return;
        }
        Vec3d crystalPos = new Vec3d(bestBase.getX() + 0.5, bestBase.getY() + 1.0, bestBase.getZ() + 0.5);
        if (rotate.enabled()) {
            Rotations.aimAt(crystalPos.x, crystalPos.y, crystalPos.z);
            if (!Rotations.isSettled(12f)) {
                return;
            }
        }
        player.getInventory().setSelectedSlot(crystalSlot);
        BlockHitResult hit = new BlockHitResult(
                new Vec3d(bestBase.getX() + 0.5, bestBase.getY() + 1.0, bestBase.getZ() + 0.5),
                Direction.UP, bestBase, false);
        client.interactionManager.interactBlock(player, Hand.MAIN_HAND, hit);
        player.swingHand(Hand.MAIN_HAND);
        nextPlaceAt = now + delay(placeDelay.getInt());
    }

    static PlayerEntity nearestTarget(MinecraftClient client, ClientPlayerEntity player) {
        PlayerEntity best = null;
        double bestScore = Double.MAX_VALUE;
        for (var entity : client.world.getEntities()) {
            if (!(entity instanceof PlayerEntity other) || other == player || !other.isAlive()
                    || other.isSpectator() || Friends.protects(other)) {
                continue;
            }
            double score = other.squaredDistanceTo(player);
            if (score < bestScore) {
                bestScore = score;
                best = other;
            }
        }
        return best;
    }

    private static long delay(int baseMs) {
        return (long) (baseMs * (0.75 + ThreadLocalRandom.current().nextDouble() * 0.5)
                + Clicks.intervalMs(14, 18, 1.0) * 0.15);
    }

    private static int findHotbar(ClientPlayerEntity player, net.minecraft.item.Item item) {
        for (int slot = 0; slot < 9; slot++) {
            if (player.getInventory().getStack(slot).isOf(item)) {
                return slot;
            }
        }
        return -1;
    }
}
