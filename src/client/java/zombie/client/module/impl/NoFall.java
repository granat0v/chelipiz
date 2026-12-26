package zombie.client.module.impl;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import zombie.client.module.Category;
import zombie.client.module.Module;
import zombie.client.module.setting.BoolSetting;
import zombie.client.module.setting.NumberSetting;
import zombie.client.util.ItemSwap;
import zombie.client.util.Rotations;

/**
 * Fall safety the honest way: an MLG water placement, not a ground-spoof packet.
 *
 * <p>The old version sent an extra {@code OnGroundOnly(true)} movement packet every tick while
 * falling. That is two movement packets in one tick (a Timer/Post violation by itself on any
 * simulation anticheat) claiming ground contact the server's own physics — fed by the player's
 * inputs — knows never happened; Grim-class checks flag it immediately and the fall damage
 * comes back with a setback on top. There is no packet version of NoFall that survives a
 * simulation check, because the server simulates the fall itself.
 *
 * <p>What does work is the mechanic players actually use: put water under yourself. When the
 * predicted fall damage would kill (or, with the toggle off, hurt at all), and the ground is
 * within reach, this swaps to a water bucket (real slot packet), places it under the feet with
 * the look riding this tick's movement packet, and hands the slot back a beat later. One action
 * per placement, no extra packets beyond the honest slot/use packets a hand produces. Padding
 * blocks (hay, slime) and boats are deliberately not covered — water is the universal MLG.
 */
public final class NoFall extends Module {
    private final BoolSetting lethalOnly = add(new BoolSetting("Только смертельное падение", true)
            .describe("Срабатывать, только когда урон падения убьёт (иначе — при любом уроне)"));
    private final NumberSetting triggerBlocks = add(new NumberSetting("Дистанция реакции", 4.0, 2.0, 8.0, 0.5, " бл.")
            .describe("На какой высоте до земли ставить воду"));

    private int restoreToSlot = -1;
    private long restoreAt;
    private long nextUseAt;

    public NoFall() {
        super("NoFall", "MLG-спасение от падения: вода под ноги настоящим броском, без пакетного спуфа земли", Category.PLAYER);
    }

    @Override
    protected void onDisable() {
        restoreToSlot = -1;
    }

    @Override
    public void onTickStart() {
        MinecraftClient client = MinecraftClient.getInstance();
        ClientPlayerEntity player = client.player;
        if (player == null || client.world == null || client.interactionManager == null
                || player.isCreative() || player.isSpectator() || player.getAbilities().flying
                || player.isGliding() || player.isTouchingWater() || player.isInLava()
                || player.isDead()) {
            return;
        }
        long now = System.currentTimeMillis();
        if (restoreToSlot >= 0 && now >= restoreAt) {
            ItemSwap.selectSlot(player, restoreToSlot);
            restoreToSlot = -1;
        }
        if (now < nextUseAt || player.getVelocity().y >= 0.0 || player.fallDistance <= 0.5) {
            return;
        }

        // ground straight below (fluids count as landing-safe via the ray hitting them)
        Vec3d from = player.getEntityPos();
        Vec3d to = from.add(0.0, -32.0, 0.0);
        var hit = client.world.raycast(new RaycastContext(from, to, RaycastContext.ShapeType.COLLIDER,
                RaycastContext.FluidHandling.ANY, player));
        if (hit.getType() == HitResult.Type.MISS) {
            return;
        }
        double below = from.y - hit.getPos().y;
        if (below > triggerBlocks.get()) {
            return; // still high — the moment comes on a later tick
        }
        if (hit.getType() == HitResult.Type.BLOCK) {
            var fluid = client.world.getFluidState(hit.getBlockPos());
            if (!fluid.isEmpty()) {
                return; // landing in a fluid column — safe already
            }
        }
        double damage = Math.max(0.0, player.fallDistance + below - 3.0);
        double threshold = lethalOnly.enabled()
                ? player.getHealth() + player.getAbsorptionAmount() - 1.0
                : 0.5;
        if (damage < threshold) {
            return;
        }

        int bucketSlot = ItemSwap.findHotbar(player, Items.WATER_BUCKET);
        if (bucketSlot < 0) {
            return;
        }
        int prevSlot = player.getInventory().getSelectedSlot();
        ItemSwap.selectSlot(player, bucketSlot);

        var blockPos = hit.getBlockPos();
        Vec3d click = new Vec3d(blockPos.getX() + 0.5, blockPos.getY() + 1.0, blockPos.getZ() + 0.5);
        float[] ang = Rotations.anglesTo(click.x, Math.min(click.y, player.getEyePos().y), click.z);
        Rotations.setFlickLook(ang[0], 89f, 180f);
        float[] look = Rotations.lookThisTick();
        Rotations.interactItemWithLook(client, player, Hand.MAIN_HAND, look[0], look[1]);
        // interactItemWithLook used THE ITEM (place water); if the target block face was not the
        // one under us the bucket simply stays in hand — restore the slot either way shortly.
        if (bucketSlot != prevSlot) {
            restoreToSlot = prevSlot;
            restoreAt = now + 250L;
        }
        nextUseAt = now + 400L;
    }
}
