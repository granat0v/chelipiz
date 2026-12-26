package zombie.client.module.impl.combat;

import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.block.Blocks;
import net.minecraft.block.RespawnAnchorBlock;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import zombie.client.module.Category;
import zombie.client.module.Module;
import zombie.client.module.impl.combat.fake.DamageMath;
import zombie.client.module.setting.BoolSetting;
import zombie.client.module.setting.NumberSetting;
import zombie.client.util.CombatAssist;
import zombie.client.util.CombatRay;
import zombie.client.util.Rotations;

/** Places, charges and breaks respawn anchors near the target (Crystal PvP style). */
public final class AutoAnchor extends Module {
    private final NumberSetting range = add(new NumberSetting("Range", 4.5, 2.0, 6.0, 0.1, " bl"));
    private final NumberSetting minDamage = add(new NumberSetting("Min damage", 5.0, 1.0, 20.0, 0.5));
    private final NumberSetting maxSelf = add(new NumberSetting("Max self", 8.0, 1.0, 20.0, 0.5));
    private final NumberSetting placeDelay = add(new NumberSetting("Place delay", 110, 20, 600, 10, " ms"));
    private final NumberSetting breakDelay = add(new NumberSetting("Break delay", 80, 20, 600, 10, " ms"));
    private final BoolSetting rotate = add(new BoolSetting("Rotate", true));
    private final zombie.client.module.setting.ModeSetting bypass = add(
            new zombie.client.module.setting.ModeSetting("Обход", "Грим", "Выкл", "Грим", "Полар", "Шард", "Вулкан", "Матрикс"));

    private BlockPos placedPos;
    private long nextActionAt;

    public AutoAnchor() {
        super("AutoAnchor", "Places, charges and breaks respawn anchors near the target", Category.COMBAT);
    }

    @Override
    protected void onDisable() {
        placedPos = null;
    }

    @Override
    public void onTickStart() {
        MinecraftClient client = MinecraftClient.getInstance();
        ClientPlayerEntity player = client.player;
        if (player == null || client.world == null || client.interactionManager == null || !player.isAlive()
                || client.currentScreen != null && !(client.currentScreen instanceof zombie.client.ui.clickgui.ClickGuiScreen)) {
            return;
        }
        long now = System.currentTimeMillis();
        if (now < nextActionAt) {
            return;
        }

        // Finish the anchor already placed: charge it, then break it.
        if (placedPos != null) {
            var state = client.world.getBlockState(placedPos);
            if (state.getBlock() == Blocks.RESPAWN_ANCHOR) {
                int charges = state.get(RespawnAnchorBlock.CHARGES);
                if (charges < 4) {
                    int glowstone = findHotbar(player, Items.GLOWSTONE);
                    if (glowstone < 0) {
                        return;
                    }
                    Vec3d clickPoint = new Vec3d(placedPos.getX() + 0.5, placedPos.getY() + 1.0, placedPos.getZ() + 0.5);
                    if (rotate.enabled()) {
                        float[] ang = Rotations.anglesTo(clickPoint.x, clickPoint.y, clickPoint.z);
                        Rotations.setFlickLook(ang[0], ang[1], CombatAssist.flickCapDeg(bypass.get()));
                        if (!CombatRay.placementRayHits(client, player, placedPos, clickPoint, Direction.UP)) {
                            return; // the click's ray misses the face — an impossible placement under Grim
                        }
                    }
                    zombie.client.util.ItemSwap.selectSlot(player, glowstone); // real slot packet: the server must agree which item is used
                    client.interactionManager.interactBlock(player, Hand.MAIN_HAND, topHit(placedPos));
                    player.swingHand(Hand.MAIN_HAND);
                    nextActionAt = now + jitter(placeDelay.getInt());
                    return;
                }
                if (charges > 0) {
                    Vec3d clickPoint = new Vec3d(placedPos.getX() + 0.5, placedPos.getY() + 1.0, placedPos.getZ() + 0.5);
                    if (rotate.enabled()) {
                        float[] ang = Rotations.anglesTo(clickPoint.x, clickPoint.y, clickPoint.z);
                        Rotations.setFlickLook(ang[0], ang[1], CombatAssist.flickCapDeg(bypass.get()));
                        if (!CombatRay.placementRayHits(client, player, placedPos, clickPoint, Direction.UP)) {
                            return; // the break's ray misses the face — impossible under Grim's raytrace
                        }
                    }
                    client.interactionManager.attackBlock(placedPos, Direction.UP);
                    player.swingHand(Hand.MAIN_HAND);
                    placedPos = null;
                    nextActionAt = now + jitter(breakDelay.getInt());
                    return;
                }
            }
            placedPos = null;
        }

        // Place a new anchor near the target.
        PlayerEntity target = AutoCrystal.nearestTarget(client, player);
        if (target == null) {
            return;
        }
        int anchorSlot = findHotbar(player, Items.RESPAWN_ANCHOR);
        if (anchorSlot < 0) {
            return;
        }
        // real bypasses: block reach stays under Grim's own 4.5 limit
        double reach = Math.min(range.get(), CombatAssist.blockReach(bypass.get()));
        double limit = reach * reach;
        BlockPos targetBase = target.getBlockPos();
        BlockPos best = null;
        double bestDamage = minDamage.get();
        for (int dx = -2; dx <= 2; dx++) {
            for (int dy = -1; dy <= 1; dy++) {
                for (int dz = -2; dz <= 2; dz++) {
                    BlockPos pos = targetBase.add(dx, dy, dz);
                    if (player.squaredDistanceTo(pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5) > limit) {
                        continue;
                    }
                    if (!client.world.getBlockState(pos).isAir()
                            || !client.world.getBlockState(pos.down()).isSolidBlock(client.world, pos.down())) {
                        continue;
                    }
                    Vec3d center = new Vec3d(pos.getX() + 0.5, pos.getY() + 1.0, pos.getZ() + 0.5);
                    double toTarget = DamageMath.explosion(
                            center.distanceTo(target.getBoundingBox().getCenter()), 5.0f, 1.0f);
                    double self = DamageMath.explosion(center.distanceTo(player.getEyePos()), 5.0f, 1.0f);
                    if (toTarget >= bestDamage && self <= maxSelf.get()) {
                        bestDamage = toTarget;
                        best = pos;
                    }
                }
            }
        }
        if (best == null) {
            return;
        }
        Vec3d clickPoint = new Vec3d(best.down().getX() + 0.5, best.down().getY() + 1.0, best.down().getZ() + 0.5);
        if (rotate.enabled()) {
            float[] ang = Rotations.anglesTo(clickPoint.x, clickPoint.y, clickPoint.z);
            Rotations.setFlickLook(ang[0], ang[1], CombatAssist.flickCapDeg(bypass.get()));
            if (!CombatRay.placementRayHits(client, player, best.down(), clickPoint, Direction.UP)) {
                return; // the placement ray misses the clicked face — an impossible placement
            }
        }
        zombie.client.util.ItemSwap.selectSlot(player, anchorSlot); // real slot packet, see above
        client.interactionManager.interactBlock(player, Hand.MAIN_HAND, topHit(best.down()));
        player.swingHand(Hand.MAIN_HAND);
        placedPos = best;
        nextActionAt = now + jitter(placeDelay.getInt());
    }

    private static BlockHitResult topHit(BlockPos block) {
        return new BlockHitResult(
                new Vec3d(block.getX() + 0.5, block.getY() + 1.0, block.getZ() + 0.5),
                Direction.UP, block, false);
    }

    private static long jitter(int baseMs) {
        return (long) (baseMs * (0.78 + ThreadLocalRandom.current().nextDouble() * 0.5));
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
