package zombie.client.module.impl.combat;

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
import net.minecraft.block.Blocks;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.UpdateSelectedSlotC2SPacket;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;

import java.util.ArrayList;
import java.util.List;

/**
 * AutoCrystal on the silent-rotation stack: every action runs in {@link #onTickStart()} —
 * the head of the client tick, before this tick's movement packet — so a place or a break is
 * judged by the server against exactly the look that packet carries (see {@link Rotations}).
 * Before each action the packet look is flicked onto the exact point it must validate, then
 * re-checked with the precise ray that will be sent: the top face of the base block for a
 * placement, the crystal's bounding box for a break. No action leaves on a hoped-for angle.
 *
 * <p>Damage comes from {@link CrystalDamage} (vanilla exposure, armour, Blast Protection,
 * Resistance, absorption), so bases and existing crystals are ranked by the HP they would
 * really take, with the shooter's own damage hard-capped by "Max self damage" (Face place
 * lifts that cap only for a confirmed kill, and never past lethal for the shooter).
 *
 * <p>Hotbar is honest: crystals are taken from the hotbar with one slot packet, held for the
 * fight, and returned when the fight ends — if the player switches slot themselves the module
 * lets go instead of fighting their hand. Timing and rotation limits come from the
 * {@link BypassProfile}; under Grim, placements clamp to the vanilla 4.5 block reach and
 * breaks to the 3.0 entity reach, and one shared action window per tick is honoured with
 * AttackAura ({@link Rotations#markAction()}).
 */
public final class AutoCrystal extends Module {

    private final ModeSetting bypass = add(new ModeSetting("Bypass", "Grim", "None", "Grim")
            .describe("One Grim profile (new/v2/v3) tuned to the strictest generation; "
                    + "rotation steps, flicks and crystal delays all read their timings from it"));
    private final NumberSetting range = add(new NumberSetting("Range", 4.5, 2.0, 6.0, 0.1)
            .suffix(" bl")
            .describe("Placement reach from your eyes; under Grim it clamps to 4.5 and crystal breaks to the vanilla 3.0"));
    private final NumberSetting minDamage = add(new NumberSetting("Min damage", 6.0, 0.0, 24.0, 0.5)
            .suffix(" HP")
            .describe("Only place or break when the explosion would take at least this much of the target's health"));
    private final NumberSetting maxSelfDamage = add(new NumberSetting("Max self damage", 8.0, 0.0, 20.0, 0.5)
            .suffix(" HP")
            .describe("Never accept a crystal that would hurt you more than this"));
    private final BoolSetting facePlace = add(new BoolSetting("Face place", true)
            .describe("Ignore the self-damage limit when the crystal would kill the target outright "
                    + "(still never when it would kill you)"));
    private final NumberSetting predict = add(new NumberSetting("Target prediction", 1.0, 0.0, 3.0, 1.0)
            .suffix(" ticks")
            .describe("Ticks of target motion added to the aim point and the damage estimate"));
    private final BoolSetting placeEnabled = add(new BoolSetting("Place crystals", true)
            .describe("Place crystals on obsidian or bedrock near the target"));
    private final BoolSetting breakEnabled = add(new BoolSetting("Break crystals", true)
            .describe("Break existing crystals (yours or anyone's) when the damage is good enough"));

    private LivingEntity target;
    private int idleTicks;
    private boolean aimed;
    private long nextPlaceAtMs;
    private long nextBreakAtMs;

    // held-crystal-slot state machine (one honest hotbar switch per fight)
    private boolean slotLocked;
    private int heldCrystalSlot = -1;
    private int savedSlot = -1;

    private record BreakHit(EndCrystalEntity crystal, float targetDamage, float selfDamage) {
    }

    private record BaseCandidate(BlockPos base, Vec3d source, double targetDist) {
    }

    private record PlaceHit(BlockPos base, Vec3d source, float targetDamage, float selfDamage) {
    }

    public AutoCrystal() {
        super("AutoCrystal", "Places and breaks end crystals on the target with vanilla damage math and Grim-safe timing",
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
        slotLocked = false;
        if (aimed) {
            Rotations.dropAim();
            aimed = false;
        }
        target = null;
    }

    @Override
    public void onTickStart() {
        ClientPlayerEntity player = mc.player;
        if (player == null || mc.world == null || mc.interactionManager == null) {
            target = null;
            slotLocked = false;
            if (aimed) {
                Rotations.dropAim();
                aimed = false;
            }
            return;
        }
        BypassProfile profile = BypassProfile.of(bypass.get());
        target = acquireTarget(player);
        if (target == null) {
            idleTicks++;
            serviceSlot(player);
            if (aimed) {
                Rotations.dropAim();
                aimed = false;
            }
            return;
        }
        idleTicks = 0;
        serviceSlot(player);
        if (mc.currentScreen != null || player.isUsingItem()) {
            return;
        }

        Vec3d offset = target.getVelocity().multiply(predict.getInt());
        // Pre-aim at the predicted target; skipped when AttackAura already acted this tick.
        if (!Rotations.actedThisTick()) {
            Vec3d center = target.getBoundingBox().getCenter().add(offset);
            Rotations.aimAt(center.x, center.y, center.z, profile.rotMaxStepDeg, profile.gcdSnap,
                    profile.sprintGuardDeg, profile.momentum, profile.aimJitterDeg);
            aimed = true;
        }

        long now = System.currentTimeMillis();
        if (breakEnabled.enabled() && now >= nextBreakAtMs) {
            BreakHit hit = bestCrystal(player, target, offset, profile);
            if (hit != null) {
                if (tryBreak(player, profile, hit)) {
                    nextBreakAtMs = now + profile.randCrystalBreakDelayMs();
                }
                return; // breaking owns this tick even while the look is still settling
            }
        }
        if (placeEnabled.enabled() && now >= nextPlaceAtMs) {
            PlaceHit hit = bestBase(player, target, offset, profile);
            if (hit != null && tryPlace(player, profile, hit)) {
                nextPlaceAtMs = now + profile.randCrystalPlaceDelayMs();
            }
        }
    }

    // ------------------------------------------------------------------ targeting

    private LivingEntity acquireTarget(ClientPlayerEntity player) {
        // When AttackAura is fighting someone, crystal works the same target instead of splitting the look.
        LivingEntity auraTarget = AttackAura.currentTarget();
        if (auraTarget instanceof PlayerEntity auraPlayer && validTarget(player, auraPlayer)) {
            return auraPlayer;
        }
        double reach = range.getFloat() + 2.0;
        PlayerEntity best = null;
        double bestDist = Double.MAX_VALUE;
        for (PlayerEntity candidate : mc.world.getPlayers()) {
            if (!validTarget(player, candidate)) {
                continue;
            }
            double dist = closestDistance(player, candidate);
            if (dist <= reach && dist < bestDist) {
                bestDist = dist;
                best = candidate;
            }
        }
        return best;
    }

    private static boolean validTarget(ClientPlayerEntity player, PlayerEntity candidate) {
        return candidate != player
                && candidate.isAlive()
                && candidate.getHealth() > 0f
                && !candidate.isSpectator()
                && !candidate.isCreative()
                && !Friends.protects(candidate)
                && !AntiBot.isBot(candidate)
                && !FakePlayer.isDummy(candidate);
    }

    /** Effective placement reach: Grim never lets a place leave past the vanilla 4.5. */
    private double effPlaceRange(BypassProfile profile) {
        return profile == BypassProfile.GRIM ? Math.min(4.5, range.getFloat()) : range.getFloat();
    }

    /** Effective break reach: Grim never lets a strike leave past the vanilla 3.0 entity reach. */
    private double effBreakRange(BypassProfile profile) {
        return profile == BypassProfile.GRIM ? Math.min(3.0, range.getFloat()) : range.getFloat();
    }

    // ------------------------------------------------------------------ damage gates

    private boolean selfOk(ClientPlayerEntity player, LivingEntity victim, float targetDamage, float selfDamage) {
        if (selfDamage >= CrystalDamage.totalHealth(player)) {
            return false; // hard anti-suicide cap, Face place included
        }
        if (selfDamage <= maxSelfDamage.getFloat()) {
            return true;
        }
        return facePlace.enabled() && targetDamage >= CrystalDamage.totalHealth(victim);
    }

    private static double score(float targetDamage, float selfDamage) {
        return targetDamage - selfDamage * 0.5;
    }

    // ------------------------------------------------------------------ breaking

    private BreakHit bestCrystal(ClientPlayerEntity player, LivingEntity victim, Vec3d offset, BypassProfile profile) {
        double breakRange = effBreakRange(profile);
        BreakHit best = null;
        double bestScore = Double.NEGATIVE_INFINITY;
        for (Entity entity : mc.world.getEntities()) {
            if (!(entity instanceof EndCrystalEntity crystal)) {
                continue;
            }
            if (closestDistance(player, crystal) > breakRange) {
                continue;
            }
            Vec3d source = new Vec3d(crystal.getX(), crystal.getY(), crystal.getZ());
            float targetDamage = CrystalDamage.damage(victim, source, offset);
            if (targetDamage < minDamage.getFloat()) {
                continue;
            }
            float selfDamage = CrystalDamage.damage(player, source);
            if (!selfOk(player, victim, targetDamage, selfDamage)) {
                continue;
            }
            double sc = score(targetDamage, selfDamage);
            if (sc > bestScore) {
                bestScore = sc;
                best = new BreakHit(crystal, targetDamage, selfDamage);
            }
        }
        return best;
    }

    private boolean tryBreak(ClientPlayerEntity player, BypassProfile profile, BreakHit hit) {
        if (!Rotations.markAction()) {
            return false; // AttackAura already used this tick's action window
        }
        EndCrystalEntity crystal = hit.crystal();
        Vec3d center = crystal.getBoundingBox().getCenter();
        float[] ang = Rotations.anglesTo(center.x, center.y, center.z);
        Rotations.setFlickLook(ang[0], ang[1], profile.flickCapDeg, profile.gcdSnap);
        if (closestDistance(player, crystal) > effBreakRange(profile)) {
            return false;
        }
        float[] look = Rotations.lookThisTick();
        double err = Math.max(
                Math.abs(MathHelper.wrapDegrees(ang[0] - look[0])),
                Math.abs(ang[1] - look[1]));
        if (err > profile.hitToleranceDeg) {
            return false; // still turning — retries next tick
        }
        if (!hasLineOfSight(player, crystal)) {
            return false;
        }
        mc.interactionManager.attackEntity(player, crystal);
        player.swingHand(Hand.MAIN_HAND);
        return true;
    }

    // ------------------------------------------------------------------ placing

    private PlaceHit bestBase(ClientPlayerEntity player, LivingEntity victim, Vec3d offset, BypassProfile profile) {
        double placeRange = effPlaceRange(profile);
        Vec3d predictedFeet = new Vec3d(victim.getX(), victim.getY(), victim.getZ()).add(offset);
        Vec3d eye = player.getEyePos();
        BlockPos around = BlockPos.ofFloored(predictedFeet);

        // Live crystal positions, so a base with a crystal already on it is never doubled.
        List<Vec3d> liveCrystals = new ArrayList<>();
        for (Entity entity : mc.world.getEntities()) {
            if (entity instanceof EndCrystalEntity crystal
                    && entity.squaredDistanceTo(player) < 256.0) {
                liveCrystals.add(new Vec3d(crystal.getX(), crystal.getY(), crystal.getZ()));
            }
        }

        List<BaseCandidate> candidates = new ArrayList<>();
        for (int dx = -3; dx <= 3; dx++) {
            for (int dy = -2; dy <= 2; dy++) {
                for (int dz = -3; dz <= 3; dz++) {
                    BlockPos base = around.add(dx, dy, dz);
                    var block = mc.world.getBlockState(base).getBlock();
                    if (block != Blocks.OBSIDIAN && block != Blocks.BEDROCK) {
                        continue;
                    }
                    if (!mc.world.getBlockState(base.up()).isAir()) {
                        continue;
                    }
                    Vec3d source = new Vec3d(base.getX() + 0.5, base.getY() + 1.0, base.getZ() + 0.5);
                    if (eye.distanceTo(source) > placeRange) {
                        continue;
                    }
                    boolean occupied = false;
                    for (Vec3d live : liveCrystals) {
                        if (live.distanceTo(source) < 1.5) {
                            occupied = true;
                            break;
                        }
                    }
                    if (occupied) {
                        continue;
                    }
                    double targetDist = Math.sqrt(predictedFeet.squaredDistanceTo(source));
                    if (targetDist <= CrystalDamage.CRYSTAL_POWER * 2.0) {
                        candidates.add(new BaseCandidate(base, source, targetDist));
                    }
                }
            }
        }
        if (candidates.isEmpty()) {
            return null;
        }
        // Damage grows as the base nears the predicted target: exact math only for the closest few.
        candidates.sort((a, b) -> Double.compare(a.targetDist(), b.targetDist()));
        PlaceHit best = null;
        double bestScore = Double.NEGATIVE_INFINITY;
        int checked = 0;
        for (BaseCandidate candidate : candidates) {
            if (++checked > 6) {
                break;
            }
            float targetDamage = CrystalDamage.damage(victim, candidate.source(), offset);
            if (targetDamage < minDamage.getFloat()) {
                continue;
            }
            float selfDamage = CrystalDamage.damage(player, candidate.source());
            if (!selfOk(player, victim, targetDamage, selfDamage)) {
                continue;
            }
            double sc = score(targetDamage, selfDamage);
            if (sc > bestScore) {
                bestScore = sc;
                best = new PlaceHit(candidate.base(), candidate.source(), targetDamage, selfDamage);
            }
        }
        return best;
    }

    private boolean tryPlace(ClientPlayerEntity player, BypassProfile profile, PlaceHit hit) {
        if (!player.getMainHandStack().isOf(Items.END_CRYSTAL)) {
            int slot = findCrystalSlot(player);
            if (slot < 0) {
                return false;
            }
            if (!slotLocked) {
                savedSlot = player.getInventory().getSelectedSlot();
                slotLocked = true;
            }
            heldCrystalSlot = slot;
            selectSlot(player, slot);
            return true; // slot packet this tick, placement next tick — clean order, no fight with the hand
        }
        if (!Rotations.markAction()) {
            return false; // AttackAura already used this tick's action window
        }
        Vec3d face = hit.source();
        float[] ang = Rotations.anglesTo(face.x, face.y, face.z);
        Rotations.setFlickLook(ang[0], ang[1], profile.flickCapDeg, profile.gcdSnap);
        // Validate the exact ray the movement packet will carry: it must strike this base's top face.
        float[] look = Rotations.lookThisTick();
        Vec3d dir = Vec3d.fromPolar(look[1], look[0]);
        Vec3d eye = player.getEyePos();
        BlockHitResult ray = mc.world.raycast(new RaycastContext(eye,
                eye.add(dir.multiply(effPlaceRange(profile) + 1.0)),
                RaycastContext.ShapeType.COLLIDER, RaycastContext.FluidHandling.NONE, player));
        if (ray.getType() != HitResult.Type.BLOCK
                || !ray.getBlockPos().equals(hit.base())
                || ray.getSide() != Direction.UP) {
            return false;
        }
        mc.interactionManager.interactBlock(player, Hand.MAIN_HAND,
                new BlockHitResult(face, Direction.UP, hit.base(), false));
        return true;
    }

    // ------------------------------------------------------------------ hotbar slot holding

    private void serviceSlot(ClientPlayerEntity player) {
        if (!slotLocked) {
            return;
        }
        if (player.getInventory().getSelectedSlot() != heldCrystalSlot) {
            // The player (or AttackAura's mace swap) took the hand back: let go, never fight it.
            slotLocked = false;
            savedSlot = -1;
            heldCrystalSlot = -1;
            return;
        }
        if (idleTicks > 20) {
            restoreSlot(player);
        }
    }

    private void restoreSlot(ClientPlayerEntity player) {
        if (!slotLocked || player == null) {
            slotLocked = false;
            return;
        }
        if (savedSlot >= 0 && player.getInventory().getSelectedSlot() == heldCrystalSlot) {
            selectSlot(player, savedSlot);
        }
        slotLocked = false;
        savedSlot = -1;
        heldCrystalSlot = -1;
    }

    private static int findCrystalSlot(ClientPlayerEntity player) {
        for (int slot = 0; slot < 9; slot++) {
            if (player.getInventory().getStack(slot).isOf(Items.END_CRYSTAL)) {
                return slot;
            }
        }
        return -1;
    }

    /** Hotbar select the way a real keypress does it: client slot + the slot packet. */
    private static void selectSlot(ClientPlayerEntity player, int slot) {
        if (player.getInventory().getSelectedSlot() != slot) {
            player.getInventory().setSelectedSlot(slot);
            if (player.networkHandler != null) {
                player.networkHandler.sendPacket(new UpdateSelectedSlotC2SPacket(slot));
            }
        }
    }

    // ------------------------------------------------------------------ small helpers

    /** Eye-to-bounding-box distance: what the server's reach check actually measures. */
    private static double closestDistance(ClientPlayerEntity player, Entity entity) {
        Box box = entity.getBoundingBox();
        Vec3d eye = player.getEyePos();
        Vec3d clamped = new Vec3d(
                clamp(eye.x, box.minX, box.maxX),
                clamp(eye.y, box.minY, box.maxY),
                clamp(eye.z, box.minZ, box.maxZ));
        return eye.distanceTo(clamped);
    }

    private boolean hasLineOfSight(ClientPlayerEntity player, Entity entity) {
        Box box = entity.getBoundingBox();
        Vec3d eye = player.getEyePos();
        Vec3d clamped = new Vec3d(
                clamp(eye.x, box.minX, box.maxX),
                clamp(eye.y, box.minY, box.maxY),
                clamp(eye.z, box.minZ, box.maxZ));
        double dist = eye.distanceTo(clamped);
        if (dist < 1.0e-4) {
            return true;
        }
        BlockHitResult hit = mc.world.raycast(new RaycastContext(eye, clamped,
                RaycastContext.ShapeType.COLLIDER, RaycastContext.FluidHandling.NONE, player));
        return hit.getType() == HitResult.Type.MISS || eye.distanceTo(hit.getPos()) >= dist - 0.05;
    }

    private static double clamp(double value, double min, double max) {
        return Math.max(min, Math.min(max, value));
    }
}
