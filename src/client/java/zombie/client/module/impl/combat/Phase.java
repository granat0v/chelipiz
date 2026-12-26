package zombie.client.module.impl.combat;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import org.lwjgl.glfw.GLFW;
import zombie.client.module.Category;
import zombie.client.module.Module;
import zombie.client.module.setting.BindSetting;
import zombie.client.module.setting.BoolSetting;
import zombie.client.module.setting.ModeSetting;
import zombie.client.module.setting.NumberSetting;
import zombie.client.util.CombatAssist;
import zombie.client.util.ItemSwap;
import zombie.client.util.Rotations;

/**
 * Pearl phase built for GrimNew. On the bind it reads the nearest block and its nearest corner,
 * aims exactly into that corner (with a tiny inset so the pearl clips the seam) and throws the
 * pearl — you pass into the block.
 *
 * <p>The whole action is Grim-shaped: the look packet goes out right before the throw (the
 * vanilla order Grim validates, and the server needs that exact look to fly the pearl at all);
 * the pearl comes from the offhand, the hotbar (a real keypress swap) or the inventory — the
 * inventory path is a single Swap click made only while nearly still, so Grim's InventoryMove
 * check never fires; the slot is restored a beat later, and there is a human pause between
 * phases so nothing ever looks like a machine gun.
 */
public final class Phase extends Module {
    private final BindSetting throwKey = add(new BindSetting("Бинд", GLFW.GLFW_KEY_V)
            .describe("Нажми — жемчуг улетит в угол ближайшего блока"));
    private final ModeSetting bypass = add(new ModeSetting("Обход", "GrimNew", "Выкл", "GrimNew", "PolarAC", "ShardAC", "Vulcan", "Matrix")
            .describe("GrimNew: пакет поворота перед броском, клики инвентаря только стоя"));
    private final ModeSetting swap = add(new ModeSetting("Свап", "Умный", "Умный", "Хотбар", "Инвентарь")
            .describe("Умный: хотбар, а если жемчуг в инвентаре — свап оттуда"));
    private final NumberSetting searchRadius = add(new NumberSetting("Поиск блока", 4.5, 2.0, 6.0, 0.5, " бл.")
            .describe("В каком радиусе искать ближайший блок"));
    private final NumberSetting inset = add(new NumberSetting("Отступ в блок", 0.08, 0.0, 0.3, 0.01, " бл.")
            .describe("Насколько глубоко в угол блока целится жемчуг"));
    private final NumberSetting delay = add(new NumberSetting("Задержка", 800, 200, 2000, 50, " мс")
            .describe("Пауза между бросками — против киков"));
    private final BoolSetting restoreSlot = add(new BoolSetting("Возвращать слот", true));

    private boolean queued;
    private long queuedAt;
    private long nextUseAt;
    private int restoreToSlot = -1;
    private long restoreAt;
    private int pendingInvMove = -1;
    private long pendingSince;

    public Phase() {
        super("Phase", "Жемчуг в угол ближайшего блока — проход внутрь, свап через инвентарь под GrimNew", Category.PLAYER);
        enabledByDefault();
        setDrawn(false);
    }

    @Override
    public boolean listedInKeyBinds() {
        return false;
    }

    @Override
    protected void onEnable() {
        queued = false;
        pendingInvMove = -1;
        restoreToSlot = -1;
    }

    @Override
    public void onKeyPressed(int key) {
        if (!throwKey.isBound() || key != throwKey.getKey()) {
            return;
        }
        queued = true;
        queuedAt = System.currentTimeMillis();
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

        // restore the player's own slot a beat after the throw
        if (restoreToSlot >= 0 && now >= restoreAt) {
            ItemSwap.selectSlot(player, restoreToSlot);
            restoreToSlot = -1;
        }

        // GrimNew: an inventory swap that had to wait for a still moment goes out the tick it is safe
        if (pendingInvMove >= 0) {
            if (now - pendingSince > 1200L) {
                pendingInvMove = -1; // never stall forever
            } else if (ItemSwap.canClickNow(player, bypass.get())) {
                pendingInvMove = -1;
                queued = true;
                queuedAt = now;
            } else {
                return;
            }
        }

        if (!queued) {
            return;
        }
        queued = false;
        if (now - queuedAt > 400L || now < nextUseAt) {
            return;
        }
        execute(client, player, now);
    }

    private void execute(MinecraftClient client, ClientPlayerEntity player, long now) {
        // 1. the corner of the nearest block — the whole point of the module
        Vec3d aim = findCornerAim(client, player);
        if (aim == null) {
            return;
        }
        float[] ang = Rotations.anglesTo(aim.x, aim.y, aim.z);
        String byp = bypass.get();

        // 2. the pearl: offhand first (no swap at all), then the hotbar, then the inventory
        Hand hand;
        int prevSlot = player.getInventory().getSelectedSlot();
        if (ItemSwap.inOffhand(player, Items.ENDER_PEARL)) {
            hand = Hand.OFF_HAND;
        } else if (player.getMainHandStack().isOf(Items.ENDER_PEARL)) {
            hand = Hand.MAIN_HAND;
        } else {
            int hotbar = ItemSwap.findHotbar(player, Items.ENDER_PEARL);
            int inv = ItemSwap.findInventory(player, Items.ENDER_PEARL);
            boolean wantInventory = swap.is("Инвентарь") || (swap.is("Умный") && hotbar < 0);
            if (!wantInventory && hotbar >= 0) {
                ItemSwap.selectSlot(player, hotbar);
                hand = Hand.MAIN_HAND;
            } else if (inv >= 0) {
                if (!ItemSwap.canClickNow(player, byp)) {
                    // GrimNew: the click waits for a still tick — a real hand stops first
                    pendingInvMove = inv;
                    pendingSince = now;
                    return;
                }
                int target = hotbar >= 0 ? hotbar : ItemSwap.targetHotbarSlot(player);
                if (!ItemSwap.moveToHotbar(client, player, inv, target)) {
                    return;
                }
                ItemSwap.selectSlot(player, target);
                hand = Hand.MAIN_HAND;
            } else {
                return; // no pearl anywhere
            }
        }

        // 3. the throw rides THIS tick's movement packet — the head-of-tick order vanilla uses,
        // the one Grim validates; the flick is GCD-quantized and capped like a human hand's.
        // And the pearl flies TRUE: vanilla puts the rotation INSIDE the use packet and the
        // server flies the pearl along exactly it — so the use packet and the following
        // movement packet carry the very same look, both into the corner
        Rotations.setFlickLook(ang[0], ang[1], CombatAssist.flickCapDeg(bypass.get()));
        float[] thrownLook = Rotations.lookThisTick();
        Rotations.interactItemWithLook(client, player, hand, thrownLook[0], thrownLook[1]);

        // 4. hand the slot back a beat later — the swap must never linger
        if (restoreSlot.enabled() && hand == Hand.MAIN_HAND) {
            restoreToSlot = prevSlot;
            restoreAt = now + ItemSwap.randomMs(180, 300);
        }
        nextUseAt = now + ItemSwap.delayMs(byp, delay.getInt());
    }

    /**
     * The aim point: the nearest corner of the nearest solid block around the player, pulled a
     * hair inside the block so the pearl clips exactly the seam the phase needs.
     */
    private Vec3d findCornerAim(MinecraftClient client, ClientPlayerEntity player) {
        Vec3d eyes = player.getEyePos();
        BlockPos base = player.getBlockPos();
        int r = (int) Math.ceil(searchRadius.get());
        double limit = searchRadius.get() * searchRadius.get();
        Vec3d bestAim = null;
        double bestDist = Double.MAX_VALUE;
        for (int dx = -r; dx <= r; dx++) {
            for (int dy = -1; dy <= 2; dy++) {
                for (int dz = -r; dz <= r; dz++) {
                    BlockPos pos = base.add(dx, dy, dz);
                    var state = client.world.getBlockState(pos);
                    if (state.isAir() || !state.isSolidBlock(client.world, pos)) {
                        continue;
                    }
                    Vec3d center = new Vec3d(pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5);
                    if (center.squaredDistanceTo(eyes) > limit) {
                        continue;
                    }
                    // never the block we are standing inside (manual AABB overlap check)
                    var pb = player.getBoundingBox();
                    if (pb.maxX > pos.getX() && pb.minX < pos.getX() + 1.0
                            && pb.maxY > pos.getY() && pb.minY < pos.getY() + 1.0
                            && pb.maxZ > pos.getZ() && pb.minZ < pos.getZ() + 1.0) {
                        continue;
                    }
                    // the corner of this block closest to our eyes
                    double cx = eyes.x < center.x ? pos.getX() : pos.getX() + 1.0;
                    double cy = eyes.y < center.y ? pos.getY() : pos.getY() + 1.0;
                    double cz = eyes.z < center.z ? pos.getZ() : pos.getZ() + 1.0;
                    Vec3d corner = new Vec3d(cx, cy, cz);
                    double dist = corner.squaredDistanceTo(eyes);
                    if (dist >= bestDist) {
                        continue;
                    }
                    bestDist = dist;
                    bestAim = corner.add(center.subtract(corner).multiply(inset.get()));
                }
            }
        }
        return bestAim;
    }
}
