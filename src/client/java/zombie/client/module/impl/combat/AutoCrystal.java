package zombie.client.module.impl.combat;

import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.UpdateSelectedSlotC2SPacket;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import zombie.client.module.Category;
import zombie.client.module.Module;
import zombie.client.module.impl.AntiBot;
import zombie.client.module.impl.Friends;
import zombie.client.module.setting.BoolSetting;
import zombie.client.module.setting.ModeSetting;
import zombie.client.module.setting.NumberSetting;
import zombie.client.util.CombatAssist;
import zombie.client.util.CombatRay;
import zombie.client.util.Rotations;

/**
 * Crystal aura rebuilt from scratch, the way real crystal clients (ThunderHack-style) do it:
 * instant place and break in the same tick, the look packet sent right before every action, and —
 * the part that was broken — honest hotbar management. The slot is switched with a real
 * UpdateSelectedSlotC2SPacket (the server actually sees it), crystals are TAKEN once for the
 * whole fight and held while things explode, not re-swapped every boom; and the moment the player
 * places a block themselves, the slot is handed back instantly. Bypass profiles: GrimNew (the
 * strict server-order behaviour Grim validates) and DonutSMP (the same core, faster timing).
 */
public final class AutoCrystal extends Module {
    private final ModeSetting bypass = add(new ModeSetting("Обход", "GrimNew", "GrimNew", "DonutSMP", "PolarAC", "ShardAC", "Vulcan")
            .describe("Профиль обхода: GrimNew — строгий порядок пакетов, DonutSMP — то же ядро, быстрее тайминг; Polar/Shard/Vulcan — шире джиттер таймингов"));
    private final NumberSetting range = add(new NumberSetting("Радиус", 4.5, 2.5, 6.0, 0.1, " бл."));
    private final NumberSetting minDamage = add(new NumberSetting("Мин. урон", 6.0, 1.0, 20.0, 0.5));
    private final NumberSetting maxSelf = add(new NumberSetting("Макс. по себе", 8.0, 0.0, 20.0, 0.5));
    private final NumberSetting placeDelay = add(new NumberSetting("Задержка установки", 40, 0, 500, 5, " мс")
            .describe("0 — моментальная установка"));
    private final NumberSetting breakDelay = add(new NumberSetting("Задержка подрыва", 30, 0, 500, 5, " мс")
            .describe("0 — моментальное ломание"));
    private final BoolSetting rotate = add(new BoolSetting("Поворачивать", true)
            .describe("Пакет поворота взгляда перед каждой установкой и ломанием (порядок ванили)"));
    private final BoolSetting holdCrystals = add(new BoolSetting("Держать кристаллы", true)
            .describe("Пока идёт бой — кристаллы остаются в руке, без свапов на каждый взрыв"));
    private final BoolSetting quickBlockSwap = add(new BoolSetting("Быстрый свап на блок", true)
            .describe("Игрок ставит блок сам — слот возвращается ему моментально"));
    private final NumberSetting combatWindow = add(new NumberSetting("Окно боя", 5, 1, 15, 1, " с.")
            .describe("Сколько после боя кристаллы остаются в руке"));

    private long nextPlaceAt;
    private long nextBreakAt;

    // hotbar ownership: taken once for the fight, returned once after it
    private int originalSlot = -1;
    private int lastSetSlot = -1;
    private long combatUntil;
    private long yieldUntil;
    private boolean instantPlace;

    // boom detection: a tracked crystal vanishing = an explosion happened right now
    private Set<Integer> knownCrystals = new HashSet<>();

    public AutoCrystal() {
        super("AutoCrystal", "Мгновенные ставка и ломание кристаллов, честные свапы, обход GrimNew/DonutSMP", Category.COMBAT);
    }

    @Override
    public String suffix() {
        return bypass.get();
    }

    @Override
    protected void onDisable() {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player != null) {
            restoreSlot(client.player);
        }
        knownCrystals.clear();
        instantPlace = false;
    }

    @Override
    public void onTickStart() {
        MinecraftClient client = MinecraftClient.getInstance();
        ClientPlayerEntity player = client.player;
        if (player == null || client.world == null || client.interactionManager == null || player.isSpectator()
                || !player.isAlive() || client.currentScreen != null && !(client.currentScreen instanceof zombie.client.ui.clickgui.ClickGuiScreen)) {
            return;
        }
        long now = System.currentTimeMillis();

        PlayerEntity target = nearestTarget(client, player);

        // Boom detection: every crystal near us is tracked; when one vanishes something exploded —
        // the fight is on, the crystals stay in hand, and the next place is instant.
        boolean boom = trackCrystals(client, player);
        if (boom) {
            combatUntil = now + combatWindow.getInt() * 1000L;
            instantPlace = true;
        }
        if (target != null && target.hurtTime > 0
                && target.squaredDistanceTo(player) <= (range.get() + 2.0) * (range.get() + 2.0)) {
            combatUntil = now + combatWindow.getInt() * 1000L;
        }

        // The player switched the hotbar slot themselves — they need their hand right now. Back
        // off instantly and let their choice stand; no "restore" is pending anymore.
        int currentSlot = player.getInventory().getSelectedSlot();
        if (lastSetSlot >= 0 && currentSlot != lastSetSlot) {
            yieldUntil = now + 900L;
            originalSlot = -1;
            lastSetSlot = -1;
        }

        // The player wants to place a block themselves — hand the slot back THIS very tick and do
        // not fight them for it. Breaking still works: attacking needs no slot.
        boolean playerPlacingBlock = quickBlockSwap.enabled() && client.options.useKey.isPressed()
                && player.getMainHandStack().getItem() instanceof BlockItem;
        if (playerPlacingBlock) {
            yieldUntil = now + 600L;
            restoreSlot(player);
        }

        boolean inFight = target != null
                && target.squaredDistanceTo(player) <= (range.get() + 1.5) * (range.get() + 1.5);
        int crystalSlot = findHotbar(player, Items.END_CRYSTAL);
        if ((inFight || now < combatUntil) && holdCrystals.enabled() && crystalSlot >= 0 && now >= yieldUntil) {
            takeCrystals(player, crystalSlot);
        } else if (!inFight && now >= combatUntil) {
            restoreSlot(player);
        }

        if (target == null) {
            return;
        }

        // BREAK — instant: every crystal whose explosion hurts the target and spares us dies now.
        // Attacking needs no slot, so this works even while the player is placing blocks.
        EndCrystalEntity crystal = findCrystalToBreak(client, player, target);
        if (crystal != null && now >= nextBreakAt) {
            if (rotate.enabled()) {
                float[] ang = Rotations.anglesTo(crystal.getX(), crystal.getY(), crystal.getZ());
                // the look rides THIS tick's movement packet (head-of-tick order — the vanilla
                // one Grim validates against), as a GCD-quantized human flick, never an extra
                // packet; and the attack only fires when the ray that packet carries actually
                // passes through the crystal's box — the server's own test, run by us first
                Rotations.setFlickLook(ang[0], ang[1], CombatAssist.flickCapDeg(bypass.get()));
                float[] look = Rotations.lookThisTick();
                if (!CombatRay.hitsBox(player.getEyePos(), look[0], look[1], crystal.getBoundingBox(), 0.1)) {
                    return;
                }
            }
            client.interactionManager.attackEntity(player, crystal);
            player.swingHand(Hand.MAIN_HAND);
            combatUntil = now + combatWindow.getInt() * 1000L;
            nextBreakAt = now + delay(breakDelay.getInt());
            // ONE action per tick: the break is judged against this tick's movement packet.
            // Placing in the same tick would flick the look again and the packet would carry
            // the PLACE look — the crystal ray was validated against the break look and could
            // miss under the sent one. The place waits for the next tick.
            return;
        }

        // PLACE — instant: the best obsidian/bedrock base around the target. Skipped only while
        // the player is building themselves (the yield window), and right after a boom the delay
        // is ignored entirely — the next crystal exists the same tick the last one exploded.
        if (now < yieldUntil || playerPlacingBlock) {
            return;
        }
        if (now < nextPlaceAt && !instantPlace) {
            return;
        }
        int slot = findHotbar(player, Items.END_CRYSTAL);
        if (slot < 0) {
            return;
        }
        BlockPos base = findPlaceBase(client, player, target);
        if (base == null) {
            return;
        }
        Vec3d placePos = new Vec3d(base.getX() + 0.5, base.getY() + 1.0, base.getZ() + 0.5);
        Vec3d clickPoint = new Vec3d(base.getX() + 0.5, base.getY() + 0.5, base.getZ() + 0.5);
        selectSlot(player, slot);
        if (rotate.enabled()) {
            float[] ang = Rotations.anglesTo(placePos.x, placePos.y, placePos.z);
            Rotations.setFlickLook(ang[0], ang[1], CombatAssist.flickCapDeg(bypass.get()));
            float[] look = Rotations.lookThisTick();
            // LineOfSightPlace: the ray from the eye along the look THIS tick's packet carries
            // must actually hit the clicked block's top face — Grim raytraces every placement
            // from the position of the following movement packet, and the eye must be on the
            // outer side of that face's plane (we only ever place on faces below eye level)
            Vec3d eye = player.getEyePos();
            if (eye.y <= base.getY() + 1.0 + 1.0e-3) {
                return;
            }
            Vec3d lookPoint = eye.add(CombatRay.lookDir(look[0], look[1]).multiply(eye.distanceTo(clickPoint) + 0.5));
            var rayHit = client.world.raycast(new RaycastContext(eye, lookPoint,
                    RaycastContext.ShapeType.COLLIDER, RaycastContext.FluidHandling.ANY, player));
            if (rayHit.getType() != HitResult.Type.BLOCK || !rayHit.getBlockPos().equals(base)
                    || rayHit.getSide() != Direction.UP) {
                return;
            }
        }
        BlockHitResult hit = new BlockHitResult(clickPoint, Direction.UP, base, false);
        client.interactionManager.interactBlock(player, Hand.MAIN_HAND, hit);
        player.swingHand(Hand.MAIN_HAND);
        combatUntil = now + combatWindow.getInt() * 1000L;
        instantPlace = false;
        nextPlaceAt = now + delay(placeDelay.getInt());
    }

    // ---------------------------------------------------------------- hotbar ownership

    /** Take the crystals for the fight: remember the player's slot once, hold the crystal slot. */
    private void takeCrystals(ClientPlayerEntity player, int crystalSlot) {
        if (originalSlot < 0) {
            originalSlot = player.getInventory().getSelectedSlot();
        }
        selectSlot(player, crystalSlot);
    }

    /** Give the slot back — instantly, and tell the server about it. */
    private void restoreSlot(ClientPlayerEntity player) {
        if (originalSlot >= 0) {
            selectSlot(player, originalSlot);
            originalSlot = -1;
        }
    }

    /**
     * The swap itself. The client-side slot change is invisible to the server unless the packet is
     * sent — every swap this module makes goes out as a real UpdateSelectedSlotC2SPacket, exactly
     * like a real hotbar keypress. No inventory clicks, ever.
     */
    private void selectSlot(ClientPlayerEntity player, int slot) {
        if (player.getInventory().getSelectedSlot() != slot) {
            player.getInventory().setSelectedSlot(slot);
            player.networkHandler.sendPacket(new UpdateSelectedSlotC2SPacket(slot));
        }
        lastSetSlot = slot;
    }

    // ---------------------------------------------------------------- boom detection

    /** Tracks crystals around the player; true when one vanished since the last tick (a boom). */
    private boolean trackCrystals(MinecraftClient client, ClientPlayerEntity player) {
        Set<Integer> current = new HashSet<>();
        for (var entity : client.world.getEntities()) {
            if (entity instanceof EndCrystalEntity && entity.squaredDistanceTo(player) <= 100.0) {
                current.add(entity.getId());
            }
        }
        boolean boom = false;
        for (Integer id : knownCrystals) {
            if (!current.contains(id)) {
                boom = true;
                break;
            }
        }
        knownCrystals = current;
        return boom;
    }

    // ---------------------------------------------------------------- targeting & damage

    private EndCrystalEntity findCrystalToBreak(MinecraftClient client, ClientPlayerEntity player, PlayerEntity target) {
        EndCrystalEntity best = null;
        double bestDamage = 0.0;
        // breaking a crystal is an entity attack — under Grim that is hard-capped at 3.0
        double reach = Math.min(range.get() + 1.0,
                CombatAssist.entityReach(bypass.get(), !player.isOnGround()) + 0.5);
        for (var entity : client.world.getEntities()) {
            if (!(entity instanceof EndCrystalEntity crystal) || !crystal.isAlive()) {
                continue;
            }
            if (crystal.squaredDistanceTo(player) > reach * reach) {
                continue;
            }
            // occlusion: a crystal behind a wall is an impossible attack — the server raytraces
            // every hit, and a wall-hitting attack is flagged instantly
            if (!visible(client, player, new Vec3d(crystal.getX(), crystal.getY(), crystal.getZ()))) {
                continue;
            }
            double toTarget = damageAt(target, crystal.getX(), crystal.getY(), crystal.getZ());
            double toSelf = damageAt(player, crystal.getX(), crystal.getY(), crystal.getZ());
            if (toTarget >= Math.max(1.0, minDamage.get() * 0.5) && toSelf <= maxSelf.get() && toTarget > bestDamage) {
                bestDamage = toTarget;
                best = crystal;
            }
        }
        return best;
    }

    /** The best obsidian/bedrock base around the target: max damage to them, min to us, visible. */
    private BlockPos findPlaceBase(MinecraftClient client, ClientPlayerEntity player, PlayerEntity target) {
        BlockPos center = target.getBlockPos();
        BlockPos best = null;
        double bestDamage = 0.0;
        int r = 2;
        for (int dx = -r; dx <= r; dx++) {
            for (int dy = -1; dy <= 1; dy++) {
                for (int dz = -r; dz <= r; dz++) {
                    BlockPos base = center.add(dx, dy, dz);
                    var state = client.world.getBlockState(base);
                    if (!state.isOf(Blocks.OBSIDIAN) && !state.isOf(Blocks.BEDROCK)) {
                        continue;
                    }
                    if (!client.world.getBlockState(base.up()).isAir()) {
                        continue;
                    }
                    // PositionPlace: the eye must be on the outer side of the top face's plane
                    if (player.getEyePos().y <= base.getY() + 1.0 + 1.0e-3) {
                        continue;
                    }
                    // vanilla never places a crystal into an entity — and neither may we: an
                    // entity in the spawn box is an impossible placement the server flags
                    Box spawnBox = new Box(base.getX(), base.getY() + 1.0, base.getZ(),
                            base.getX() + 1.0, base.getY() + 2.0, base.getZ() + 1.0);
                    if (!client.world.getOtherEntities(null, spawnBox).isEmpty()) {
                        continue;
                    }
                    Vec3d crystalPos = new Vec3d(base.getX() + 0.5, base.getY() + 1.0, base.getZ() + 0.5);
                    double placeReach = Math.min(range.get(), CombatAssist.blockReach(bypass.get()));
                    if (player.squaredDistanceTo(crystalPos.x, crystalPos.y, crystalPos.z) > placeReach * placeReach) {
                        continue;
                    }
                    if (!visible(client, player, crystalPos)) {
                        continue;
                    }
                    double toTarget = damageAt(target, crystalPos.x, crystalPos.y, crystalPos.z);
                    double toSelf = damageAt(player, crystalPos.x, crystalPos.y, crystalPos.z);
                    if (toTarget >= minDamage.get() && toSelf <= maxSelf.get() && toTarget > bestDamage) {
                        bestDamage = toTarget;
                        best = base;
                    }
                }
            }
        }
        return best;
    }

    /** A crystal explosion at the given point (power 6) against someone at their position. */
    private static double damageAt(PlayerEntity victim, double x, double y, double z) {
        double dist = Math.sqrt(victim.squaredDistanceTo(x, y, z));
        if (dist > 12.0) {
            return 0.0;
        }
        return zombie.client.module.impl.combat.fake.DamageMath.explosion(dist, 6.0f, 1.0f);
    }

    /** True when no block stands between the eyes and the crystal point. */
    private static boolean visible(MinecraftClient client, ClientPlayerEntity player, Vec3d point) {
        Vec3d eyes = player.getEyePos();
        var hit = client.world.raycast(new RaycastContext(eyes, point, RaycastContext.ShapeType.COLLIDER,
                RaycastContext.FluidHandling.ANY, player));
        return hit.getType() == HitResult.Type.MISS || hit.getPos().squaredDistanceTo(point) < 0.64;
    }

    static PlayerEntity nearestTarget(MinecraftClient client, ClientPlayerEntity player) {
        PlayerEntity best = null;
        double bestScore = Double.MAX_VALUE;
        for (var entity : client.world.getEntities()) {
            if (!(entity instanceof PlayerEntity other) || other == player || !other.isAlive()
                    || other.isSpectator() || Friends.protects(other) || AntiBot.isBot(other)) {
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

    private long delay(int baseMs) {
        if (baseMs <= 0) {
            return 0L;
        }
        if (bypass.is("DonutSMP")) {
            return baseMs; // DonutSMP: exact, fast — their Grim config tolerates it
        }
        String profile = CombatAssist.normalizeBypass(bypass.get());
        if ("ShardAC".equals(profile) || "Vulcan".equals(profile)) {
            // window models read inter-action intervals directly: no metronome, ever
            return (long) (baseMs * (0.55 + ThreadLocalRandom.current().nextDouble() * 1.15));
        }
        if ("PolarAC".equals(profile)) {
            return (long) (baseMs * (0.65 + ThreadLocalRandom.current().nextDouble() * 0.8));
        }
        // GrimNew: a touch of human jitter, Grim does not love metronomes
        return (long) (baseMs * (0.8 + ThreadLocalRandom.current().nextDouble() * 0.45));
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
