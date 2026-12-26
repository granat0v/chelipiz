package zombie.client.module.impl.combat;

import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import zombie.client.module.Category;
import zombie.client.module.Module;
import zombie.client.module.setting.BoolSetting;
import zombie.client.module.setting.NumberSetting;
import zombie.client.util.Clicks;
import zombie.client.util.CombatAssist;
import zombie.client.util.CombatRay;
import zombie.client.util.Rotations;

/** Places obsidian around your feet with legitimate placement rotations. */
public final class Surround extends Module {
    private final NumberSetting delay = add(new NumberSetting("Delay", 60, 15, 400, 5, " ms"));
    private final BoolSetting rotate = add(new BoolSetting("Rotate", true));
    private final BoolSetting corners = add(new BoolSetting("Corners", false));
    private final zombie.client.module.setting.ModeSetting bypass = add(
            new zombie.client.module.setting.ModeSetting("Обход", "Грим", "Выкл", "Грим", "Полар", "Шард", "Вулкан", "Матрикс"));

    private long nextPlaceAt;

    public Surround() {
        super("Surround", "Places obsidian around your feet with legitimate placement rotations", Category.COMBAT);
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
        if (now < nextPlaceAt) {
            return;
        }
        int obsidianSlot = findHotbar(player, Items.OBSIDIAN);
        if (obsidianSlot < 0) {
            return;
        }
        BlockPos feet = player.getBlockPos();
        BlockPos[] ring = corners.enabled()
                ? new BlockPos[]{feet.north(), feet.south(), feet.east(), feet.west(),
                        feet.north().east(), feet.north().west(), feet.south().east(), feet.south().west()}
                : new BlockPos[]{feet.north(), feet.south(), feet.east(), feet.west()};
        for (BlockPos pos : ring) {
            if (!client.world.getBlockState(pos).isReplaceable()
                    || !client.world.getBlockState(pos.down()).isSolidBlock(client.world, pos.down())) {
                continue;
            }
            Vec3d clickPoint = new Vec3d(pos.down().getX() + 0.5, pos.down().getY() + 1.0, pos.down().getZ() + 0.5);
            if (rotate.enabled()) {
                // Aim at the top face of the support block — the look rides THIS tick's
                // movement packet (head-of-tick order), so the placement ray that Grim traces
                // hits the clicked face, vanilla order, no extra packet
                float[] ang = Rotations.anglesTo(clickPoint.x, clickPoint.y, clickPoint.z);
                Rotations.setFlickLook(ang[0], ang[1], CombatAssist.flickCapDeg(bypass.get()));
                // LineOfSightPlace: the ray the packet carries must actually hit the clicked
                // face — a click whose ray misses is an impossible placement under Grim
                if (!CombatRay.placementRayHits(client, player, pos.down(), clickPoint, Direction.UP)) {
                    continue;
                }
            }
            zombie.client.util.ItemSwap.selectSlot(player, obsidianSlot); // real slot packet: silent client-only switches desync the used item
            BlockHitResult hit = new BlockHitResult(clickPoint, Direction.UP, pos.down(), false);
            client.interactionManager.interactBlock(player, Hand.MAIN_HAND, hit);
            player.swingHand(Hand.MAIN_HAND);
            nextPlaceAt = now + (long) (delay.getInt() * (0.8 + Clicks.intervalMs(16, 22, 1.0) * 0.002));
            return;
        }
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
