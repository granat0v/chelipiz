package zombie.client.module.impl.combat;

import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ThreadLocalRandom;

import net.minecraft.block.Blocks;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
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
import zombie.client.combat.BypassProfile;
import zombie.client.combat.CrystalDamage;
import zombie.client.module.Category;
import zombie.client.module.Module;
import zombie.client.module.impl.AntiBot;
import zombie.client.module.impl.Friends;
import zombie.client.module.setting.BoolSetting;
import zombie.client.module.setting.ModeSetting;
import zombie.client.module.setting.NumberSetting;
import zombie.client.util.Rotations;

/**
 * Crystal aura on the new combat stack (silent rotations in {@link Rotations}, timings and look
 * limits from {@link BypassProfile}, damage from {@link CrystalDamage}).
 *
 * <p>Everything happens in {@link #onTickStart()} — the head of the client tick, the same place
 * vanilla processes clicks — so a placement or an attack always leaves before the movement packet
 * that carries its look, which is the order Grim validates. The look is never sent as its own
 * packet: the silent rotation rides this tick's movement packet, and every action is gated on the
 * ray that packet will actually carry (a look that does not pass through the crystal box, or does
 * not land on the clicked face, cancels the action instead of sending an impossible one).
 *
 * <p>Ranking is by real damage: {@link CrystalDamage} applies vanilla's explosion formula,
 * exposure, armour, protection points, Resistance and absorption, so a base is chosen by what it
 * takes off the target's health, never by distance. Self damage is scored the same way and is
 * hard-capped by <em>Max self damage</em>.
 *
 * <p>The hotbar is treated as the player's property: crystals are taken once for the fight
 * (a real {@code UpdateSelectedSlotC2SPacket}, never inventory clicks), held while it lasts, and
 * handed straight back the moment the player switches slots or starts placing blocks themselves.
 */
public final class AutoCrystal extends Module {

    private final ModeSetting bypass = add(new ModeSetting("Bypass", "Grim", "None", "Grim")
            .describe("Timings and look limits: Grim = one profile tuned to the strictest generation, "
                    + "None = instant, for singleplayer and servers without checks"));
    private final NumberSetting range = add(new NumberSetting("Range", 4.5, 2.0, 6.0, 0.1)
            .suffix(" bl")
            .describe("Placement radius around the target"));
    private final NumberSetting minDamage = add(new NumberSetting("Min damage", 6.0, 1.0, 20.0, 0.5)
            .describe("Do not place a crystal that takes less health than this from the target"));
    private final NumberSetting maxSelf = add(new NumberSetting("Max self damage", 8.0, 0.0, 20.0, 0.5)
            .describe("Never explode or place closer to yourself than this allows"));
    private final NumberSetting predict = add(new NumberSetting("Predict", 1, 0, 4, 1)
            .suffix(" t")
            .describe("Ticks of target movement used when scoring a base, so the blast lands where "
                    + "the target will be, not where he was"));
    private final NumberSetting placeDelay = add(new NumberSetting("Place delay", 40, 0, 500, 5)
            .suffix(" ms")
            .describe("Spacing between two placements; 0 = the next tick after a boom"));
    private final NumberSetting breakDelay = add(new NumberSetting("Break delay", 30, 0, 500, 5)
            .suffix(" ms")
            .describe("Spacing between two breaks"));
    private final BoolSetting rotate = add(new BoolSetting("Rotate", true)
            .describe("Silently flick the packet look onto the crystal or the base before acting"));
    private final BoolSetting holdCrystals = add(new BoolSetting("Hold crystals", true)
            .describe("Keep the crystals in hand for the whole fight instead of swapping back and "
                    + "forth on every boom"));
    private final BoolSetting fastBlockSwap = add(new BoolSetting("Fast block swap", true)
            .describe("You start placing blocks yourself: the slot is handed back the same tick"));
    private final NumberSetting combatWindow = add(new NumberSetting("Combat window", 5, 1, 15, 1)
            .suffix(" s")
            .describe("How long after the last boom the crystals stay in hand"));

    private long nextPlaceAt;
    private long nextBreakAt;

    // hotbar ownership: taken once for the fight, returned once after it
    private int originalSlot = -1;
    private int lastSetSlot = -1;
    private long combatUntil;
    private long yieldUntil;
    private boolean instantPlace;

    // boom detection: a crystal we tracked vanished = an explosion happened right now
    private Set<Integer> knownCrystals = new HashSet<>();

    public AutoCrystal() {
        super("AutoCrystal", "Places and pops end crystals on the best obsidian base, by real damage",
                Category.COMBAT);
    }

    @Override
    public String getSuffix() {
        return bypass.get();
    }

    @Override
    protected void onDisable() {
        ClientPlayerEntity player = mc.player;
        if (player != null) {
            restoreSlot(player);
        }
        knownCrystals.clear();
        instantPlace = false;
        Rotations.dropAim();
    }

    @Override
    public void onTickStart() {
        ClientPlayerEntity player = mc.player;
        if (player == null || mc.world == null || mc.interactionManager == null
                || !player.isAlive() || player.isSpectator() || !screenAllows()) {
            return;
        }
        long now = System.currentTimeMillis();
        BypassProfile profile = BypassProfile.of(bypass.get());

        LivingEntity target = nearestTarget(player);
        boolean boom = trackCrystals(player);
        if (boom) {
            combatUntil = now + combatWindow.getInt() * 1000L;
            instantPlace = true;
        }
        if (target != null) {
            double fight = (range.getFloat() + 2.0);
            if (target.squaredDistanceTo(player) <= fight * fight) {
                combatUntil = now + combatWindow.getInt() * 1000L;
            }
        }

        // The player changed the slot themselves — that is their hand now, back off completely.
        int currentSlot = player.getInventory().getSelectedSlot();
        if (lastSetSlot >= 0 && currentSlot != lastSetSlot) {
            yieldUntil = now + 900L;
            originalSlot = -1;
            lastSetSlot = -1;
        }

        boolean playerPlacing = fastBlockSwap.enabled() && mc.options.useKey.isPressed()
                && player.getMainHandStack().getItem() instanceof BlockItem;
        if (playerPlacing) {
            yieldUntil = now + 600L;
            restoreSlot(player);
        }

        if (target == null) {
            if (now >= combatUntil) {
                restoreSlot(player);
            }
            Rotations.dropAim();
            return;
        }

        boolean inFight = target.squaredDistanceTo(player) <= (range.getFloat() + 1.5) * (range.getFloat() + 1.5);
        int crystalSlot = findHotbar(player, Items.END_CRYSTAL);
        long combat = combatUntil;
        if ((inFight || now < combat) && holdCrystals.enabled() && crystalSlot >= 0 && now >= yieldUntil) {
            takeCrystals(player, crystalSlot);
        } else if (!inFight && now >= combat) {
            restoreSlot(player);
        }

        Vec3d aim = aimPoint(target);
        Vec3d where = predicted(target, predict.getInt());

        // Pre-aim: while nothing is being placed, the packet look already slides onto the target.
        // AttackAura owns the look when it is actively fighting — never fight it for the camera.
        boolean auraAiming = AttackAura.currentTarget() != null;
        if (!auraAiming && !playerPlacing) {
            Rotations.aimAt(aim.x, aim.y, aim.z, profile.rotMaxStepDeg, profile.gcdSnap,
                    profile.sprintGuardDeg, profile.momentum, profile.aimJitterDeg);
        }

        // BREAK: the crystal that hurts the target most and us least, right now. Breaking is an
        // entity attack, so it needs no slot and works even while the player is building.
        EndCrystalEntity crystal = findCrystalToBreak(player, target, profile);
        if (crystal != null && now >= nextBreakAt) {
            if (rotate.enabled()) {
                float[] ang = Rotations.anglesTo(crystal.getX(), crystal.getY() + 0.25, crystal.getZ());
                Rotations.setFlickLook(ang[0], ang[1], profile.flickCapDeg, profile.gcdSnap);
                float[] look = Rotations.lookThisTick();
                if (!rayHitsBox(player.getEyePos(), lookDir(look[0], look[1]),
                        crystal.getBoundingBox(), breakReach(player, profile))) {
                    return; // still turning: never send an attack the look does not back up
                }
            }
            mc.interactionManager.attackEntity(player, crystal);
            player.swingHand(Hand.MAIN_HAND);
            combatUntil = now + combatWindow.getInt() * 1000L;
            nextBreakAt = now + delay(breakDelay.getInt(), profile);
        }

        // PLACE: the best obsidian/bedrock base under the target's feet — skipped while the player
        // is building themselves, and never delayed right after a boom (the next crystal exists as
        // soon as the previous one is gone).
        if (now < yieldUntil || playerPlacing) {
            return;
        }
        if (now < nextPlaceAt && !instantPlace) {
            return;
        }
        int slot = findHotbar(player, Items.END_CRYSTAL);
        if (slot < 0) {
            return;
        }
        BlockPos base = findPlaceBase(player, target, where);
        if (base == null) {
            return;
        }
        Vec3d clickPoint = new Vec3d(base.getX() + 0.5, base.getY() + 0.5, base.getZ() + 0.5);
        selectSlot(player, slot);
        if (rotate.enabled()) {
            Vec3d spawn = new Vec3d(base.getX() + 0.5, base.getY() + 1.0, base.getZ() + 0.5);
            float[] ang = Rotations.anglesTo(spawn.x, spawn.y, spawn.z);
            Rotations.setFlickLook(ang[0], ang[1], profile.flickCapDeg, profile.gcdSnap);
            float[] look = Rotations.lookThisTick();
            Vec3d eye = player.getEyePos();
            // LineOfSightPlace: the eye has to be above the top face's plane, and the ray this
            // tick's movement packet carries has to land on that face — the server raytraces every
            // placement from the position of the following packet.
            if (eye.y <= base.getY() + 1.0 + 1.0e-3) {
                return;
            }
            Vec3d lookPoint = eye.add(lookDir(look[0], look[1]).multiply(eye.distanceTo(clickPoint) + 0.5));
            var rayHit = mc.world.raycast(new RaycastContext(eye, lookPoint,
                    RaycastContext.ShapeType.COLLIDER, RaycastContext.FluidHandling.ANY, player));
            if (rayHit.getType() != HitResult.Type.BLOCK || !rayHit.getBlockPos().equals(base)
                    || rayHit.getSide() != Direction.UP) {
                return;
            }
        }
        BlockHitResult hit = new BlockHitResult(clickPoint, Direction.UP, base, false);
        mc.interactionManager.interactBlock(player, Hand.MAIN_HAND, hit);
        player.swingHand(Hand.MAIN_HAND);
        combatUntil = now + combatWindow.getInt() * 1000L;
        instantPlace = false;
        nextPlaceAt = now + delay(placeDelay.getInt(), profile);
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

    /** Hotbar select the way a real keypress does it: client slot + the slot packet, no clicks. */
    private static void selectSlot(ClientPlayerEntity player, int slot) {
        if (player.getInventory().getSelectedSlot() != slot) {
            player.getInventory().setSelectedSlot(slot);
            if (player.networkHandler != null) {
                player.networkHandler.sendPacket(new UpdateSelectedSlotC2SPacket(slot));
            }
        }
        lastSetSlot = slot;
    }

    // ---------------------------------------------------------------- boom detection

    /** Tracks crystals around the player; true when one vanished since the last tick (a boom). */
    private boolean trackCrystals(ClientPlayerEntity player) {
        Set<Integer> current = new HashSet<>();
        for (var entity : mc.world.getEntities()) {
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

    private LivingEntity nearestTarget(ClientPlayerEntity player) {
        double limit = range.getFloat() + 2.0;
        LivingEntity best = null;
        double bestScore = Double.MAX_VALUE;
        for (PlayerEntity other : mc.world.getPlayers()) {
            if (!validTarget(player, other)) {
                continue;
            }
            double dist = closestDistance(player, other);
            if (dist > limit) {
                continue;
            }
            if (dist < bestScore) {
                bestScore = dist;
                best = other;
            }
        }
        return best;
    }

    private static boolean validTarget(ClientPlayerEntity player, PlayerEntity candidate) {
        return candidate != player
                && candidate.isAlive()
                && candidate.getHealth() > 0f
                && !candidate.isSpectator()
                && !Friends.protects(candidate)
                && !AntiBot.isBot(candidate)
                && !FakePlayer.isDummy(candidate);
    }

    /** The crystal around the target worth breaking: most health taken, inside the reach. */
    private EndCrystalEntity findCrystalToBreak(ClientPlayerEntity player, LivingEntity target,
                                                BypassProfile profile) {
        double reach = breakReach(player, profile);
        EndCrystalEntity best = null;
        double bestDamage = 0.0;
        for (var entity : mc.world.getEntities()) {
            if (!(entity instanceof EndCrystalEntity crystal) || !crystal.isAlive()) {
                continue;
            }
            Vec3d center = new Vec3d(crystal.getX(), crystal.getY(), crystal.getZ());
            if (player.squaredDistanceTo(center) > reach * reach) {
                continue;
            }
            if (!visible(player, center)) {
                continue;
            }
            float toTarget = CrystalDamage.to(target, center);
            float toSelf = CrystalDamage.to(player, center);
            if (toSelf > maxSelf.getFloat()) {
                continue;
            }
            if (toTarget < Math.max(1.0f, minDamage.getFloat() * 0.5f)) {
                continue;
            }
            if (toTarget > bestDamage) {
                bestDamage = toTarget;
                best = crystal;
            }
        }
        return best;
    }

    /** The obsidian/bedrock base that takes the most health from the target and little from us. */
    private BlockPos findPlaceBase(ClientPlayerEntity player, LivingEntity target, Vec3d where) {
        BlockPos center = BlockPos.ofFloored(where);
        BlockPos best = null;
        double bestDamage = 0.0;
        double bestSelf = Double.MAX_VALUE;
        double placeReach = Math.min(range.getFloat(), blockReach(player));
        int r = 2;
        for (int dx = -r; dx <= r; dx++) {
            for (int dy = -1; dy <= 1; dy++) {
                for (int dz = -r; dz <= r; dz++) {
                    BlockPos base = center.add(dx, dy, dz);
                    var state = mc.world.getBlockState(base);
                    if (state.getBlock() != Blocks.OBSIDIAN && state.getBlock() != Blocks.BEDROCK) {
                        continue;
                    }
                    if (!mc.world.getBlockState(base.up()).isAir()) {
                        continue;
                    }
                    // PositionPlace: the eye has to be on the outer side of the top face's plane
                    if (player.getEyePos().y <= base.getY() + 1.0 + 1.0e-3) {
                        continue;
                    }
                    Vec3d spawn = new Vec3d(base.getX() + 0.5, base.getY() + 1.0, base.getZ() + 0.5);
                    if (player.squaredDistanceTo(spawn) > placeReach * placeReach) {
                        continue;
                    }
                    // vanilla refuses to spawn a crystal inside an entity — so do we
                    Box spawnBox = new Box(base.getX(), base.getY() + 1.0, base.getZ(),
                            base.getX() + 1.0, base.getY() + 2.0, base.getZ() + 1.0);
                    if (!mc.world.getOtherEntities(null, spawnBox).isEmpty()) {
                        continue;
                    }
                    if (!visible(player, spawn)) {
                        continue;
                    }
                    float toTarget = CrystalDamage.to(target, spawn);
                    if (toTarget < minDamage.getFloat()) {
                        continue;
                    }
                    float toSelf = CrystalDamage.to(player, spawn);
                    if (toSelf > maxSelf.getFloat()) {
                        continue;
                    }
                    if (toTarget > bestDamage || (toTarget == bestDamage && toSelf < bestSelf)) {
                        bestDamage = toTarget;
                        bestSelf = toSelf;
                        best = base;
                    }
                }
            }
        }
        return best;
    }

    /** Where the entity will be {@code ticks} from now, both of them keeping their velocity. */
    private static Vec3d predicted(LivingEntity entity, int ticks) {
        Vec3d center = entity.getBoundingBox().getCenter();
        if (ticks <= 0) {
            return center;
        }
        return center.add(entity.getVelocity().multiply(ticks));
    }

    private static Vec3d aimPoint(LivingEntity entity) {
        return entity.getBoundingBox().getCenter();
    }

    /** Eye-to-bounding-box distance: what the server's reach check actually measures. */
    private static double closestDistance(ClientPlayerEntity player, LivingEntity entity) {
        Box box = entity.getBoundingBox();
        Vec3d eye = player.getEyePos();
        Vec3d clamped = new Vec3d(
                clamp(eye.x, box.minX, box.maxX),
                clamp(eye.y, box.minY, box.maxY),
                clamp(eye.z, box.minZ, box.maxZ));
        return eye.distanceTo(clamped);
    }

    /** Entity attack reach: Grim hard-caps attacks at 3, servers without checks allow more. */
    private static double breakReach(ClientPlayerEntity player, BypassProfile profile) {
        double base = profile == BypassProfile.GRIM ? 3.0 : 4.5;
        return base + (player.isOnGround() ? 0.0 : 0.5);
    }

    /** Block reach: vanilla's 4.5, with a nudge while airborne like the client itself allows. */
    private static double blockReach(ClientPlayerEntity player) {
        return 4.5;
    }

    /** True when no block stands between the eyes and the point. */
    private boolean visible(ClientPlayerEntity player, Vec3d point) {
        Vec3d eyes = player.getEyePos();
        var hit = mc.world.raycast(new RaycastContext(eyes, point, RaycastContext.ShapeType.COLLIDER,
                RaycastContext.FluidHandling.ANY, player));
        return hit.getType() == HitResult.Type.MISS || hit.getPos().squaredDistanceTo(point) < 0.64;
    }

    private boolean screenAllows() {
        return mc.currentScreen == null || mc.currentScreen instanceof zombie.client.ui.clickgui.ClickGuiScreen;
    }

    private static long delay(int baseMs, BypassProfile profile) {
        if (baseMs <= 0) {
            return 0L;
        }
        if (profile != BypassProfile.GRIM) {
            return baseMs;
        }
        // Grim does not love metronomes: a touch of human jitter around the chosen spacing
        return (long) (baseMs * (0.8 + ThreadLocalRandom.current().nextDouble() * 0.45));
    }

    private static int findHotbar(ClientPlayerEntity player, Item item) {
        for (int slot = 0; slot < 9; slot++) {
            if (player.getInventory().getStack(slot).isOf(item)) {
                return slot;
            }
        }
        return -1;
    }

    // ---------------------------------------------------------------- ray helpers

    /** Unit vector of a look, exactly vanilla's {@code Entity.getRotationVector}. */
    private static Vec3d lookDir(float yaw, float pitch) {
        double y = Math.toRadians(yaw);
        double p = Math.toRadians(pitch);
        return new Vec3d(-Math.sin(y) * Math.cos(p), -Math.sin(p), Math.cos(y) * Math.cos(p));
    }

    /** Slab test: does the ray start inside or enter the box within {@code length} blocks? */
    private static boolean rayHitsBox(Vec3d origin, Vec3d dir, Box box, double length) {
        double tMin = 0.0;
        double tMax = length;
        double[] o = {origin.x, origin.y, origin.z};
        double[] d = {dir.x, dir.y, dir.z};
        double[] lo = {box.minX, box.minY, box.minZ};
        double[] hi = {box.maxX, box.maxY, box.maxZ};
        for (int axis = 0; axis < 3; axis++) {
            if (Math.abs(d[axis]) < 1.0e-8) {
                if (o[axis] < lo[axis] || o[axis] > hi[axis]) {
                    return false;
                }
                continue;
            }
            double t1 = (lo[axis] - o[axis]) / d[axis];
            double t2 = (hi[axis] - o[axis]) / d[axis];
            if (t1 > t2) {
                double swap = t1;
                t1 = t2;
                t2 = swap;
            }
            tMin = Math.max(tMin, t1);
            tMax = Math.min(tMax, t2);
            if (tMin > tMax) {
                return false;
            }
        }
        return tMax >= 0.0;
    }

    private static double clamp(double value, double min, double max) {
        return Math.max(min, Math.min(max, value));
    }
}
