package zombie.client.module.impl;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.decoration.ArmorStandEntity;
import net.minecraft.entity.mob.Monster;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import zombie.client.module.Category;
import zombie.client.module.Module;
import zombie.client.module.setting.BoolSetting;
import zombie.client.module.setting.ModeSetting;
import zombie.client.module.setting.MultiSetting;
import zombie.client.module.setting.NumberSetting;
import zombie.client.util.Clicks;
import zombie.client.util.CombatRay;
import zombie.client.util.ElytraSilentLook;
import zombie.client.util.CombatAssist;
import zombie.client.util.Rotations;
import zombie.client.util.SprintReset;

/**
 * Melee aura built from what GrimNew, PolarAC (FunTime, neural) and ShardAC (SpaceTime, Shard
 * Nano 2 — a transformer over 32-tick windows of delta yaw/pitch, attack tick, ticks since attack
 * and second differences) actually enforce — not from names.
 *
 * <p>Everything runs at the HEAD of the tick, in the vanilla order Grim validates: the click
 * first, then this tick's single movement packet carrying the look — never an extra look packet
 * (a second move packet per tick is a Timer/BadPackets violation by itself). The rotations are
 * REAL silent tick rotations: the packet look turns onto the target every tick and may point
 * ANYWHERE — 180° included, hit a target with your back to it — because a walking player's
 * movement is explainable by strafing input under any look; the sprint guard releases sprint the
 * moment the look diverges from the movement direction, which is what keeps a 180° turn legal
 * under Grim's movement simulation instead of clamped away. Every hit is gated on the attack ray:
 * the look this tick's movement packet will actually carry (predicted exactly by
 * Rotations.lookThisTick) must pass through the target's hitbox — the same test the server runs
 * — so no impossible hit is ever thrown, and no snap turn ever happens under a bypass profile (a
 * snap IS the AimModulo360 detection). In flight the strikes are silent too: the elytra course
 * flicks onto the target for the strike tick — physics and movement packets together — and back.
 * Reach is hard-capped to what the anticheat tolerates (Grim flags anything past 3.0 instantly),
 * nothing is hit through walls, the first strike waits out a human reaction delay (130–280 ms per
 * profile — an attack in the acquisition tick is the first thing rhythm checks look for), and
 * W-tap sprint resets never force sprint in states where the game itself blocks it.
 */
public final class AttackAura extends Module {
    private final ModeSetting mode = add(new ModeSetting("Режим", "Одна цель", "Одна цель", "Переключение", "Несколько"));
    private final NumberSetting range = add(new NumberSetting("Радиус", 3.4, 2.5, 6.0, 0.1, " бл."));
    private final NumberSetting wallRange = add(new NumberSetting("Сквозь стены", 0.0, 0.0, 6.0, 0.1, " бл."));
    private final NumberSetting perHit = add(new NumberSetting("Цели в очереди", 2, 2, 6, 1)
            .describe("Сколько целей держать в очереди ударов: по одному пакету удара в тик, остальные — следующими тиками")
            .visibleWhen(() -> mode.is("Несколько")));
    private final MultiSetting targets = add(new MultiSetting("Цели", List.of("Игроки", "Мобы", "Животные", "Невидимые"), "Игроки", "Мобы"));
    private final ModeSetting sort = add(new ModeSetting("Сначала", "Ближние", "Ближние", "Слабые", "По прицелу", "Броня", "Откат"));
    private final NumberSetting fov = add(new NumberSetting("Обзор", 180, 1, 180, 5, "°"));
    private final ModeSetting bypass = add(new ModeSetting("Обход", "GrimNew", "Выкл", "GrimNew", "PolarAC", "ShardAC", "Vulcan", "Matrix")
            .describe("Профиль поведения ротаций под конкретный античит: реальные тиковые сайлент-ротации и обходы под каждый"));
    private final ModeSetting rotation = add(new ModeSetting("Повороты", "Пакетные", "Пакетные", "Выкл"));
    private final NumberSetting smoothness = add(new NumberSetting("Плавность", 1.0, 0.3, 1.5, 0.05, "x")
            .describe("Множитель скорости поворота"));
    private final NumberSetting snapCap = add(new NumberSetting("Дожим при ударе", 75, 10, 180, 5, "°")
            .describe("Только для «Выкл»: максимальный флик поворота в тик удара (GCD-квантованный, в одном movement-пакете)")
            .visibleWhen(() -> bypass.is("Выкл")));
    private final NumberSetting aimNoise = add(new NumberSetting("Шум прицела", 2.5, 0.0, 6.0, 0.5, "°")
            .describe("Плавный дрейф точки прицеливания — против нейро-античитов"));
    private final BoolSetting smoothIn = add(new BoolSetting("Плавный вход", true)
            .describe("Прицел и удары плавно набирают силу вместо рывка (против snap-фактора)"));
    private final BoolSetting smoothOut = add(new BoolSetting("Плавный выход", true)
            .describe("При потере цели взгляд плавно возвращается, а не обрывается"));
    private final BoolSetting visiblePoints = add(new BoolSetting("Видимые точки", true)
            .describe("Целиться только в видимые точки хитбокса (корректно через блоки)"));
    private final ModeSetting aimPoint = add(new ModeSetting("Точка прицела", "Случайно", "Центр", "Случайно"));
    private final ModeSetting timing = add(new ModeSetting("Тайминг", "Кулдаун", "Кулдаун", "Клики"));
    private final NumberSetting cooldown = add(new NumberSetting("Готовность удара", 95, 50, 100, 1, "%")
            .visibleWhen(() -> timing.is("Кулдаун")));
    private final NumberSetting minCps = add(new NumberSetting("Мин. CPS", 7, 1, 20, 1)
            .visibleWhen(() -> timing.is("Клики")));
    private final NumberSetting maxCps = add(new NumberSetting("Макс. CPS", 11, 1, 20, 1)
            .visibleWhen(() -> timing.is("Клики")));
    private final BoolSetting smartCrit = add(new BoolSetting("Умные криты", true)
            .describe("Держать удар ради крита, бить сразу в окне крита, работает в прыжке и с лестницы"));
    private final BoolSetting autoJump = add(new BoolSetting("Прыжок для критов", false)
            .visibleWhen(smartCrit::enabled));
    private final BoolSetting onlyCrit = add(new BoolSetting("Только криты", false));
    private final BoolSetting maceSmart = add(new BoolSetting("Умная булава", true)
            .describe("Удары булавой с падения: сама выбирает лучший момент и бьёт даже при КД"));
    private final NumberSetting maceMinFall = add(new NumberSetting("Булава: мин. падение", 2.0, 0.5, 8.0, 0.5, " бл.")
            .visibleWhen(maceSmart::enabled));
    private final ModeSetting maceMoment = add(new ModeSetting("Булава: момент", "Авто", "Авто", "Быстро", "Макс. урон")
            .visibleWhen(maceSmart::enabled)
            .describe("Авто: сама понимает, быстрое падение или медленное"));
    private final BoolSetting maceIgnoreCd = add(new BoolSetting("Булава: игнор КД", true)
            .visibleWhen(maceSmart::enabled)
            .describe("Бить с падения даже если кулдаун булавы не готов"));
    private final BoolSetting shieldBreaker = add(new BoolSetting("Ломать щит", true));
    private final BoolSetting sprintReset = add(new BoolSetting("Сброс спринта", true)
            .describe("Человеческий W-tap ПОСЛЕ удара: спринт мягко отпускается и возвращается, как у живого игрока — редко и плавно"));
    private final BoolSetting lockTarget = add(new BoolSetting("Держать цель", true));
    private final BoolSetting pauseUsing = add(new BoolSetting("Пауза в еде", false));

    private LivingEntity locked;
    private Vec3d aimAt;
    /** Where inside the victim's hitbox the aim point sits (0..1 per axis) — it rides the box. */
    private Vec3d aimOffset;
    private Vec3d prevAimPoint;
    private long nextAttackAt;
    private long nextMaceAt;
    private int switchIndex;

    // smooth in/out state
    private long acquireAt;
    private long rampInMs = 300;
    private long attackReadyAt;
    private long releaseAt;
    private Vec3d releaseAim;
    private double noiseSeed = ThreadLocalRandom.current().nextDouble() * 100.0;
    private long lastHitAt;
    private double shakeSeed = ThreadLocalRandom.current().nextDouble() * 100.0;

    private static LivingEntity lastTarget;
    private static long lastTargetAt;

    /** The entity attacked last within the past 5 s, or null. */
    public static LivingEntity currentTarget() {
        return System.currentTimeMillis() - lastTargetAt < 5000L ? lastTarget : null;
    }

    public AttackAura() {
        super("AttackAura", "Бьёт цели: реальные тиковые сайлент-ротации — хоть в спину, камера свободна, умная булава, обходы GrimNew/PolarAC/ShardAC", Category.COMBAT);
    }

    @Override
    public String suffix() {
        return mode.get() + " · " + bypass.get();
    }

    @Override
    protected void onDisable() {
        locked = null;
        aimAt = null;
        aimOffset = null;
        prevAimPoint = null;
        releaseAt = 0;
        SprintReset.cancel();
        SprintReset.restore(MinecraftClient.getInstance());
        Rotations.dropAim(); // the packet look eases back to the camera — nothing stale lingers
    }

    @Override
    public void onTickStart() {
        MinecraftClient client = MinecraftClient.getInstance();
        ClientPlayerEntity player = client.player;
        if (player == null || client.world == null || client.interactionManager == null || player.isSpectator()
                || !player.isAlive() || client.currentScreen != null && !(client.currentScreen instanceof zombie.client.ui.clickgui.ClickGuiScreen)) {
            return;
        }
        if (pauseUsing.enabled() && player.isUsingItem()) {
            return;
        }
        long now = System.currentTimeMillis();
        SprintReset.tick(client); // a pending human W-tap presses "W" back in, in its own time

        List<LivingEntity> found = collect(client, player);
        LivingEntity target = pick(player, found);
        if (target == null) {
            releaseAim(player, now);
            locked = null;
            aimAt = null;
            return;
        }
        releaseAt = 0;

        // Choose the victims FIRST so the rotation always points at the entity that gets hit.
        List<LivingEntity> hit = new ArrayList<>();
        if (mode.is("Несколько")) {
            hit.addAll(found.subList(0, Math.min(found.size(), perHit.getInt())));
        } else if (mode.is("Переключение")) {
            switchIndex = (switchIndex + 1) % found.size();
            hit.add(found.get(switchIndex));
        } else {
            hit.add(target);
        }
        // A NEW victim: the human reaction delay starts now (the first strike never lands in the
        // very tick the target was acquired).
        if (hit.get(0) != locked) {
            locked = hit.get(0);
            aimOffset = null; // a new body: pick a fresh point on it
            acquireAt = now;
            rampInMs = ThreadLocalRandom.current().nextLong(90, 200);
            attackReadyAt = now + (smoothIn.enabled() ? CombatAssist.reactionDelayMs(bypass.get()) : 0L);
        }
        // The aim point TRACKS the victim EVERY tick. A silent rotation aimed at where the target
        // STOOD is not a rotation at all — it never follows a moving player, so the aura just
        // stares at an empty spot and the ray gate refuses every hit. The point keeps a stable
        // offset inside the hitbox and rides it as the victim moves, which makes the turn a
        // smooth human follow — no jitter, no snap.
        aimAt = trackAimPoint(client, player, locked);

        // Shield breaker: an axe against a raised shield. Never while the mace is in hand — a swap
        // mid-fall would throw the whole smash away.
        if (shieldBreaker.enabled() && !holdingMace(player) && isBlocking(locked)) {
            swapToAxe(player);
        }

        // Rotation phase: packet rotations only, working in every state — on the ground, in a jump,
        // climbing a ladder, falling. The gradual layer turns the sent look toward the aim point
        // with momentum and GCD quantization; how the attack tick itself looks depends on the
        // bypass profile (see executeAttack).
        boolean settled = true;
        Vec3d noisy = withNoise(aimAt, player);
        float strength = aimStrength(now);
        boolean silentFlight = player.isGliding() && ElytraSilentLook.active();
        boolean flightLook = player.isGliding() && zombie.client.module.impl.combat.ElytraTarget.steering();
        if (silentFlight) {
            // Silent flight strike: the course itself flicks onto the target for the strike tick
            // — physics and movement packets together, so the flight never lies to Grim's elytra
            // simulation — and the hit is gated on the ray that flick carries. The flight flies
            // its own path the rest of the time; the camera is never involved at all.
            settled = true; // the flick happens at strike time, below
        } else if (flightLook) {
            // Camera-steered flight: the hit goes along the flight look, only when the ray that
            // look carries passes through the target box.
            settled = attackRayHits(player, locked, true);
        } else if (rotation.is("Пакетные")) {
            // Real silent tick rotations: the packet look turns onto the target every tick and
            // may point ANYWHERE — 180° included, hit a target with your back to it — because a
            // walking player's movement is explainable by strafing under any look; the sprint
            // guard (not a clamp) is what keeps it legal under Grim's movement simulation.
            float maxStep = profileTurnCap() * smoothness.getFloat() * Math.max(0.35f, strength);
            float[] goalAng = Rotations.anglesTo(noisy.x, noisy.y, noisy.z);
            float[] shaped = profileShapeAngles(player, goalAng[0], goalAng[1], now);
            Rotations.aimAtAngles(shaped[0], shaped[1], maxStep, true, profileSprintGuard());
            settled = attackRayHits(player, locked, false);
        } else {
            // «Выкл» — the movement packet carries the camera look; the same ray decides.
            settled = attackRayHits(player, locked, true);
        }

        // The mace owns its own attacks while falling: it understands the moment and ignores the
        // cooldown. Everything below only runs when the mace did not take over this tick.
        if (tryMaceStrike(client, player, hit, noisy, now)) {
            return;
        }

        // Crit logic — works in a jump and off a ladder: in the crit window (falling) the strike
        // fires immediately, no random extra delay; on the ground a smart crit holds a beat when
        // a jump is coming, and "only crits" holds until the window opens.
        if (!flightLook && smartCrit.enabled() && autoJump.enabled() && player.isOnGround()) {
            CombatAssist.critAutoJump(player);
        }
        boolean critWindow = !flightLook && CombatAssist.canCrit(player);
        if (!flightLook && onlyCrit.enabled() && !critWindow) {
            return;
        }

        // Timing gate (cooldown pacing or humanized CPS model). The crit window skips the extras
        // but still keeps a real gap between hits.
        if (now < nextAttackAt && !(critWindow && now - lastHitAt >= 90L)) {
            return;
        }
        if (now < attackReadyAt && !critWindow) {
            return;
        }
        if (smartCrit.enabled() && !critWindow
                && CombatAssist.holdForCrit(player, true, onlyCrit.enabled())) {
            return;
        }
        if (timing.is("Кулдаун") && player.getAttackCooldownProgress(0.5f) < cooldown.get() / 100.0 && !critWindow) {
            return;
        }
        // Shard Nano 2 reads the rotation window around every attack (delta + acceleration);
        // Vulcan's Aim heuristics read the same features coarser. Under those profiles the turn
        // must be FINISHED before the attack tick: settled on the target AND no acceleration
        // spike in this tick's predicted packet step vs last tick's sent step. Judged on the
        // PACKET look (Rotations), never the camera — a silent turn is invisible on camera and
        // very visible to the server. A smooth constant follow (small step, small accel) still
        // fires — hands tracking a moving opponent do exactly that.
        if (!silentFlight && rotation.is("Пакетные")
                && (bypass.is("ShardAC") || bypass.is("Vulcan"))) {
            if (!Rotations.isSettled(1.5f) || rotationAccelSpike(1.6f)) {
                return;
            }
        }
        if (!settled) {
            return; // finish the turn first — the hit would fail or flag otherwise
        }

        // Silent flight strike: the course flicks onto the target RIGHT NOW — physics and the
        // movement packet together, one tick — the ray gate proves the flick's look passes
        // through the target box, and the strike lands. The course returns to the flight path on
        // the next ticks; to the server it is a pilot glancing at the target and back.
        if (silentFlight) {
            Vec3d c = hit.get(0).getBoundingBox().getCenter();
            float[] ang = Rotations.anglesTo(c.x, c.y, c.z);
            ElytraSilentLook.setCourseLook(ang[0], ang[1]);
            Rotations.setSilentLook(ang[0], ang[1]);
            if (!attackRayHits(player, hit.get(0), false)) {
                return; // the flick missed the box — no impossible strike, wait for the next tick
            }
        }

        // Crit intent: a sprinting hit is a sprint-knockback hit, never a crit — release sprint
        // (one STOP, before the attack packet) so a falling charged strike actually crits.
        if ((smartCrit.enabled() || onlyCrit.enabled()) && CombatAssist.critReleaseReady(player)) {
            CombatAssist.releaseSprintForCrit(player);
        }
        // The hit itself. After it comes the human part: a real W-tap, rare and gentle, which
        // restores sprint for the NEXT hit's bonus without any twitching.
        LivingEntity struck = executeAttack(client, player, hit, noisy, flightLook);
        if (struck == null) {
            return; // no victim's ray passed this tick — no swing, no cadence consumed
        }
        if (sprintReset.enabled()) {
            SprintReset.afterHit(player);
        }

        lastTarget = struck;
        lastTargetAt = now;
        lastHitAt = now;
        scheduleNext(now, critWindow);
    }

    /** The look packet on the attack tick — this is where the bypass profiles really differ.
     *  Returns the victim actually struck this tick, or null when no ray gate passed. */
    private LivingEntity executeAttack(MinecraftClient client, ClientPlayerEntity player, List<LivingEntity> hit, Vec3d noisy, boolean flightLook) {
        if (rotation.is("Пакетные") && !flightLook && bypass.is("Выкл")) {
            // «Выкл» may snap — but as a GCD-quantized human flick riding this tick's own
            // movement packet, never as an extra packet (a second move packet per tick is a
            // Timer/BadPackets violation in itself). Under GrimNew/PolarAC/ShardAC NO look
            // packet is sent at the attack tick at all: the ray gate already proved that the
            // look this tick's movement packet carries passes through the target — the attack
            // and that packet go out in exactly the vanilla order.
            float[] ang = Rotations.anglesTo(noisy.x, noisy.y, noisy.z);
            Rotations.setFlickLook(ang[0], ang[1], CombatAssist.flickCapDeg(bypass.get()));
        }
        // Every victim passes its OWN ray gate under the look this tick's packet carries, and
        // at most ONE attack packet leaves per tick: a human clicks once, and several interact
        // packets in one tick against different boxes (most of whose rays miss) is exactly the
        // impossible-hit pattern combat checks flag. Queued victims are picked up next ticks.
        for (LivingEntity victim : hit) {
            if (!attackRayHits(player, victim, flightLook)) {
                continue;
            }
            client.interactionManager.attackEntity(player, victim);
            player.swingHand(Hand.MAIN_HAND);
            lastTarget = victim;
            return victim;
        }
        return null;
    }

    /** This tick's predicted packet-step acceleration vs last tick's sent step, per axis. */
    private boolean rotationAccelSpike(float thresholdDeg) {
        if (!Rotations.hasSent()) {
            return false;
        }
        float[] predicted = Rotations.lookThisTick();
        float stepYaw = MathHelper.wrapDegrees(predicted[0] - Rotations.sentYaw());
        float stepPitch = predicted[1] - Rotations.sentPitch();
        float accelYaw = Math.abs(Math.abs(stepYaw) - Math.abs(Rotations.lastStepYaw()));
        float accelPitch = Math.abs(Math.abs(stepPitch) - Math.abs(Rotations.lastStepPitch()));
        return accelYaw > thresholdDeg || accelPitch > thresholdDeg;
    }

    private static float clampAbs(float value, float max) {
        return MathHelper.clamp(value, -max, max);
    }

    // ---------------------------------------------------------------- mace

    private static boolean holdingMace(ClientPlayerEntity player) {
        return player.getMainHandStack().isOf(Items.MACE);
    }

    /**
     * Smart mace strikes from a fall. Returns true when the mace owns this tick (falling with the
     * mace in hand), false to let the normal flow run. It strikes even through the mace cooldown —
     * but it is not a dumb jump-hit: it understands whether the fall is fast or slow, predicts the
     * landing, and picks the best moment on its own.
     */
    private boolean tryMaceStrike(MinecraftClient client, ClientPlayerEntity player, List<LivingEntity> hit,
                                  Vec3d noisy, long now) {
        if (!maceSmart.enabled() || !holdingMace(player) || player.isOnGround()) {
            return false;
        }
        double fall = player.fallDistance;
        if (fall < maceMinFall.getFloat() && !player.isGliding()) {
            return false;
        }
        // the best victim in reach right now
        LivingEntity victim = null;
        double bestDistance = Double.MAX_VALUE;
        for (LivingEntity candidate : hit) {
            double distance = candidate.getBoundingBox().squaredMagnitude(player.getEyePos());
            if (distance <= (range.get() + 0.3) * (range.get() + 0.3) && distance < bestDistance) {
                bestDistance = distance;
                victim = candidate;
            }
        }
        if (victim == null) {
            return true; // falling with the mace, nobody in reach — keep the normal hit from wasting the fall
        }
        if (now < nextMaceAt) {
            return true;
        }

        // How fast is the fall, and how long until the ground? The strike must fit the moment:
        // a fast fall has a short window — hit as soon as reachable; a slow fall is where the big
        // damage lives — ride it down and strike right before landing; a target slipping out of
        // reach ends the waiting either way.
        double groundBelow = groundDistance(client, player);
        double fallSpeed = Math.max(0.05, -player.getVelocity().y);
        double ticksToLand = groundBelow / fallSpeed;
        double distanceToTarget = Math.sqrt(bestDistance);
        boolean targetEscaping = distanceToTarget > range.get() - 0.35;
        boolean moment;
        switch (maceMoment.get()) {
            case "Быстро" -> moment = true;
            case "Макс. урон" -> moment = ticksToLand <= 2.0 || targetEscaping || fall >= 20.0;
            default -> moment = ticksToLand <= 3.0 || fallSpeed >= 0.35 || fall >= 6.0 || targetEscaping;
        }
        if (!moment) {
            return true; // wait — the moment is coming, the damage grows
        }
        if (!maceIgnoreCd.enabled() && player.getAttackCooldownProgress(0.5f) < 0.9f) {
            return true;
        }

        boolean flightLook = player.isGliding() && zombie.client.module.impl.combat.ElytraTarget.steering()
                && !ElytraSilentLook.active();
        if (!attackRayHits(player, victim, flightLook)) {
            if (bypass.is("Выкл") && !flightLook && rotation.is("Пакетные")) {
                float[] ang = Rotations.anglesTo(victim.getBoundingBox().getCenter().x,
                        victim.getBoundingBox().getCenter().y, victim.getBoundingBox().getCenter().z);
                Rotations.setFlickLook(ang[0], ang[1], CombatAssist.flickCapDeg(bypass.get()));
            } else {
                return true; // the smash waits for the ray to line up — a hit whose ray misses is exactly what Grim flags
            }
        }
        Vec3d aim = locked != null ? withNoise(aimAt, player) : noisy;
        executeAttack(client, player, List.of(victim), aim, flightLook);
        lastTarget = victim;
        lastTargetAt = now;
        lastHitAt = now;
        nextMaceAt = now + ThreadLocalRandom.current().nextLong(220, 320);
        return true;
    }

    /** Distance from the player's feet straight down to the first solid block (capped). */
    private static double groundDistance(MinecraftClient client, ClientPlayerEntity player) {
        Vec3d from = new Vec3d(player.getX(), player.getY(), player.getZ());
        Vec3d to = from.subtract(0.0, 24.0, 0.0);
        var hit = client.world.raycast(new RaycastContext(from, to, RaycastContext.ShapeType.COLLIDER,
                RaycastContext.FluidHandling.ANY, player));
        if (hit.getType() == HitResult.Type.MISS) {
            return 24.0;
        }
        return Math.max(0.0, from.y - hit.getPos().y);
    }

    // ---------------------------------------------------------------- bypass profiles

    /**
     * Base per-tick turn cap for the silent layer, per bypass profile. These are the numbers a
     * fast human hand actually produces (FunTime's research puts a legit yaw delta at ~60° + rand
     * per tick) — fast enough to swing a target standing behind you round in three or four ticks,
     * but never a teleporting snap: a snap IS the AimModulo360/AimInvalid detection.
     */
    private float profileTurnCap() {
        // caps live in CombatAssist (single source of truth): Vulcan tightest (AimA/B snap +
        // constant-rotation heuristics), then Shard's window, Polar, Grim's GCD-only aim check.
        return CombatAssist.turnCapDeg(bypass.get()) + ThreadLocalRandom.current().nextFloat() * 6f;
    }

    /** Sprint-guard angle per profile: past this divergence between the packet look and the
     * movement direction, sprint is released so the walk stays explainable by strafing alone. */
    private float profileSprintGuard() {
        return CombatAssist.sprintGuardDeg(bypass.get());
    }

    /**
     * Shapes the aim goal per profile — this is where the "real bypasses" live, not in names:
     * correlated non-linear axis deltas (humans never move one axis in perfect isolation and never
     * at constant speed), per-profile yaw/pitch caps, and the idle behaviour after a hit.
     * Works directly on angles now (the old version rebuilt a world point at the original
     * distance, which distorted pitch whenever the point sat at an odd distance).
     */
    private float[] profileShapeAngles(ClientPlayerEntity player, float goalYaw, float goalPitch, long now) {
        String profile = CombatAssist.normalizeBypass(bypass.get());
        if ("Выкл".equals(profile) || "GrimNew".equals(profile) || "DonutSMP".equals(profile)) {
            return new float[]{goalYaw, goalPitch};
        }
        float baseYaw = Rotations.hasSent() ? Rotations.sentYaw() : player.getYaw();
        float basePitch = Rotations.hasSent() ? Rotations.sentPitch() : player.getPitch();
        float dy = MathHelper.wrapDegrees(goalYaw - baseYaw);
        float dp = goalPitch - basePitch;
        ThreadLocalRandom random = ThreadLocalRandom.current();

        // correlated deltas: if one axis barely moves while the other does, humans still drift the
        // quiet axis a little — exactly what FunTime-style neural checks demand
        if (Math.abs(dy) > 1.0f && Math.abs(dp) < 0.12f) {
            dp += (random.nextBoolean() ? 1 : -1) * (0.1f + random.nextFloat() * 0.4f);
        } else if (Math.abs(dp) > 0.6f && Math.abs(dy) < 0.12f) {
            dy += (random.nextBoolean() ? 1 : -1) * (0.1f + random.nextFloat() * 0.4f);
        }
        // per-tick speed jitter — never two identical deltas in a row (non-linear rotation);
        // Vulcan's constant-rotation heuristic is the strictest about this, jitter widest there
        float jitterSpread = "Vulcan".equals(profile) ? 0.35f : 0.25f;
        float jitter = 1.0f - jitterSpread / 2f + random.nextFloat() * jitterSpread;
        float yawCap = CombatAssist.turnCapDeg(bypass.get()) + random.nextFloat() * 8f;
        float pitchCap = CombatAssist.pitchCapDeg(bypass.get()) + random.nextFloat() * 3f;
        dy = clampAbs(dy * jitter, yawCap);
        dp = clampAbs(dp * jitter, pitchCap);

        float newYaw = baseYaw + dy;
        float newPitch = MathHelper.clamp(basePitch + dp, -89f, 90f);

        // idle behaviour after a hit: a real hand holds the aim steady for a BEAT after the
        // click (the old 535 ms Polar freeze was nearly a whole sword cooldown — the aura
        // stopped tracking for half a second after every hit), then micro-drifts. Shard/Vulcan
        // keep a permanent small drift — a frozen look reads as zero deltas in their windows.
        long sinceHit = now - lastHitAt;
        double t = (now % 100000L) / 1000.0;
        if ("PolarAC".equals(profile)) {
            if (sinceHit < 150L) {
                newYaw = baseYaw + clampAbs(dy, 0.6f);
                newPitch = basePitch + clampAbs(dp, 0.4f);
            } else {
                newYaw += (float) Math.sin(t * 2.1 + shakeSeed) * 1.2f;
                newPitch += (float) Math.sin(t * 1.7 + shakeSeed * 1.3) * 0.8f;
            }
        } else if ("ShardAC".equals(profile)) {
            newYaw += (float) Math.sin(t * 2.3 + shakeSeed) * 0.6f;
            newPitch += (float) Math.sin(t * 1.9 + shakeSeed * 0.7) * 0.4f;
        } else if ("Vulcan".equals(profile)) {
            // Vulcan punishes BOTH constant deltas and dead-still aim: an irregular low-freq drift
            newYaw += (float) (Math.sin(t * 1.7 + shakeSeed) * 0.9f + Math.sin(t * 3.9 + shakeSeed * 2.1) * 0.35f);
            newPitch += (float) (Math.sin(t * 1.3 + shakeSeed * 1.4) * 0.6f + Math.sin(t * 3.1 + shakeSeed) * 0.25f);
        } else if ("Matrix".equals(profile)) {
            newYaw += (float) Math.sin(t * 2.0 + shakeSeed) * 0.8f;
            newPitch += (float) Math.sin(t * 1.6 + shakeSeed * 1.2) * 0.5f;
        }

        return new float[]{newYaw, MathHelper.clamp(newPitch, -89f, 90f)};
    }

    private void scheduleNext(long now, boolean critWindow) {
        if (timing.is("Клики")) {
            double ramp = smoothIn.enabled() ? 0.55 + 0.45 * aimStrength(now) : 1.0;
            long interval = (long) (Clicks.intervalMs(minCps.getInt(), maxCps.getInt(), clickChaos()) / ramp);
            nextAttackAt = now + (critWindow ? Math.min(interval, 90L) : interval);
            return;
        }
        long extra = critWindow ? ThreadLocalRandom.current().nextLong(0, 12) : ThreadLocalRandom.current().nextLong(0, 30);
        double roll = ThreadLocalRandom.current().nextDouble();
        // irregular attack cadence — no periodicity in "ticks since attack" (ShardAC's window
        // feature): occasional hesitation, and the crit window never hesitates
        if (!critWindow && roll < ((bypass.is("ShardAC") || bypass.is("Vulcan")) ? 0.10 : 0.05)) {
            extra += ThreadLocalRandom.current().nextLong(120, 280);
        }
        nextAttackAt = now + extra;
    }

    private double clickChaos() {
        return switch (bypass.get()) {
            case "GrimNew" -> 0.35;
            case "PolarAC", "ShardAC", "Vulcan", "Matrix" -> 0.5;
            default -> 0.25;
        };
    }

    // ---------------------------------------------------------------- aim helpers (unchanged behaviour)

    /** 0..1 — how "into" the fight the aura is (ramp-in after acquisition). */
    private float aimStrength(long now) {
        if (!smoothIn.enabled()) {
            return 1f;
        }
        float s = (now - acquireAt) / (float) rampInMs;
        return MathHelper.clamp(s, 0f, 1f);
    }

    /** Smooth decaying aim back toward the camera when the target is gone. */
    private void releaseAim(ClientPlayerEntity player, long now) {
        if (!smoothOut.enabled() || !rotation.is("Пакетные") || aimAt == null) {
            return;
        }
        if (releaseAt == 0) {
            releaseAt = now;
            releaseAim = aimAt;
        }
        float t = (now - releaseAt) / 220f;
        if (t >= 1f) {
            releaseAt = 0;
            return;
        }
        Vec3d camera = new Vec3d(player.getX(), player.getEyePos().y, player.getZ()).add(player.getRotationVector().multiply(3.0));
        Vec3d eased = releaseAim.lerp(camera, t);
        Rotations.aimAt(eased.x, eased.y, eased.z, profileTurnCap() * smoothness.getFloat(), true, profileSprintGuard());
    }

    /** Smooth low-frequency noise on the aim point: humans drift, machines do not. */
    private Vec3d withNoise(Vec3d point, ClientPlayerEntity player) {
        double deg = aimNoise.get();
        if (deg <= 0.05) {
            return point;
        }
        double seconds = (System.currentTimeMillis() % 100000L) / 1000.0;
        double distance = point.distanceTo(player.getEyePos());
        double amplitude = Math.tan(Math.toRadians(deg)) * Math.max(1.0, distance);
        double nx = smoothNoise(seconds, noiseSeed);
        double ny = smoothNoise(seconds, noiseSeed + 31.7);
        double nz = smoothNoise(seconds, noiseSeed + 67.3);
        return point.add(nx * amplitude, ny * amplitude * 0.5, nz * amplitude);
    }

    /** Value-noise-like smooth drift in [-1, 1]. */
    private static double smoothNoise(double t, double seed) {
        return (Math.sin(t * 1.7 + seed) + Math.sin(t * 2.9 + seed * 1.7) * 0.6
                + Math.sin(t * 5.3 + seed * 2.3) * 0.3) / 1.9;
    }

    /**
     * The tracked aim point: a stable point ON the victim's body that rides the hitbox as he
     * moves. This is what makes the silent rotation FOLLOW a moving player tick by tick instead
     * of aiming at the place he used to be — the rotation is a smooth human follow, never a
     * jitter and never a snap. The point is re-picked only when the victim changes (or the
     * visible-point rule forces a new one).
     */
    private Vec3d trackAimPoint(MinecraftClient client, ClientPlayerEntity player, LivingEntity target) {
        var box = target.getBoundingBox();
        Vec3d base;
        if (aimOffset != null) {
            base = new Vec3d(
                    box.minX + aimOffset.x * (box.maxX - box.minX),
                    box.minY + aimOffset.y * (box.maxY - box.minY),
                    box.minZ + aimOffset.z * (box.maxZ - box.minZ));
        } else {
            Vec3d picked = pickAimPoint(client, player, target);
            aimOffset = new Vec3d(
                    (picked.x - box.minX) / Math.max(1.0e-4, box.maxX - box.minX),
                    (picked.y - box.minY) / Math.max(1.0e-4, box.maxY - box.minY),
                    (picked.z - box.minZ) / Math.max(1.0e-4, box.maxZ - box.minZ));
            base = picked;
        }
        return predictiveLead(player, target, base);
    }

    /**
     * Leads a moving victim: the turn takes a few ticks, and a point ridden at the victim's
     * CURRENT box position makes the rotation chase from behind (the ray gate then refuses
     * hits on a strafing target, or the aim lags visibly). The lead scales with how many ticks
     * the turn still needs (remaining angular error / per-tick cap), is damped (0.65 — a human
     * leads imperfectly), and is clamped to 0.6 blocks so the goal never leaves the body.
     */
    private Vec3d predictiveLead(ClientPlayerEntity player, LivingEntity target, Vec3d point) {
        Vec3d vel = target.getVelocity();
        if (vel.lengthSquared() < 1.0e-6) {
            return point;
        }
        double err = Rotations.angularError();
        double cap = Math.max(8.0, profileTurnCap() * smoothness.getFloat());
        double ticks = MathHelper.clamp(err / cap, 0.0, 2.5);
        if (ticks <= 0.05) {
            return point;
        }
        Vec3d lead = new Vec3d(vel.x * ticks * 0.65, vel.y * ticks * 0.3, vel.z * ticks * 0.65);
        if (lead.length() > 0.6) {
            lead = lead.multiply(0.6 / lead.length());
        }
        return point.add(lead);
    }

    /**
     * A visible point inside the hitbox. PolarAC/ShardAC add the FunTime guides' rule: the new
     * point is never right next to the previous one and both axes move together when it changes.
     */
    private Vec3d pickAimPoint(MinecraftClient client, ClientPlayerEntity player, LivingEntity target) {
        Vec3d eyes = player.getEyePos();
        if (!visiblePoints.enabled()) {
            return aimPoint(target);
        }
        boolean shaped = bypass.is("PolarAC") || bypass.is("ShardAC");
        Vec3d first = aimPoint(target);
        for (int i = 0; i < 6; i++) {
            Vec3d candidate = i == 0 ? first : aimPoint(target);
            if (!visible(client, player, eyes, candidate)) {
                continue;
            }
            if (!shaped || prevAimPoint == null || pointMoveOk(player, candidate)) {
                prevAimPoint = candidate;
                return candidate;
            }
        }
        prevAimPoint = target.getBoundingBox().getCenter();
        return prevAimPoint;
    }

    /** FunTime aim-point rule: move both axes, keep a minimum distance from the previous point. */
    private boolean pointMoveOk(ClientPlayerEntity player, Vec3d candidate) {
        if (prevAimPoint == null) {
            return true;
        }
        if (candidate.distanceTo(prevAimPoint) < 0.12) {
            return false;
        }
        float[] a = Rotations.anglesTo(prevAimPoint.x, prevAimPoint.y, prevAimPoint.z);
        float[] b = Rotations.anglesTo(candidate.x, candidate.y, candidate.z);
        return Math.abs(MathHelper.wrapDegrees(b[0] - a[0])) > 0.15f && Math.abs(b[1] - a[1]) > 0.15f;
    }

    /** True when no block stands between the eyes and the point. */
    private static boolean visible(MinecraftClient client, ClientPlayerEntity player, Vec3d eyes, Vec3d point) {
        var hit = client.world.raycast(new RaycastContext(eyes, point, RaycastContext.ShapeType.COLLIDER,
                RaycastContext.FluidHandling.ANY, player));
        return hit.getType() == HitResult.Type.MISS || hit.getPos().squaredDistanceTo(point) < 0.36;
    }

    private List<LivingEntity> collect(MinecraftClient client, ClientPlayerEntity player) {
        double reach = range.get();
        double wallReach = wallRange.get();
        String byp = bypass.get();
        if (!"Выкл".equals(byp)) {
            // real bypasses: hard reach caps (Grim flags anything past 3.0 instantly) and never
            // a hit through a wall — rewound raytraces make wall attacks impossible to hide
            reach = Math.min(reach, CombatAssist.entityReach(byp, !player.isOnGround()));
            wallReach = 0.0;
        }
        Vec3d eyes = player.getEyePos();
        List<LivingEntity> list = new ArrayList<>();
        for (Entity entity : client.world.getEntities()) {
            if (!(entity instanceof LivingEntity living) || living == player || !living.isAlive() || living.isRemoved()
                    || living instanceof ArmorStandEntity || living.getHealth() <= 0f) {
                continue;
            }
            if (AntiBot.isBot(living)) {
                continue;
            }
            if (living.isInvisible() && !targets.has("Невидимые")) {
                continue;
            }
            boolean allowed = living instanceof PlayerEntity p ? targets.has("Игроки") && !p.isSpectator()
                    : living instanceof Monster ? targets.has("Мобы") : targets.has("Животные");
            if (!allowed || Friends.protects(living)) {
                continue;
            }
            double distance = living.getBoundingBox().squaredMagnitude(eyes);
            boolean seen = player.canSee(living);
            double allowedReach = seen ? reach : wallReach;
            if (distance > allowedReach * allowedReach || (!seen && wallReach <= 0.0)) {
                continue;
            }
            if (fov.getInt() < 180 && angleTo(player, living) > fov.getInt() / 2.0) {
                continue;
            }
            list.add(living);
        }
        Comparator<LivingEntity> order = switch (sort.get()) {
            case "Слабые" -> Comparator.comparingDouble(e -> e.getHealth() + e.getAbsorptionAmount());
            case "По прицелу" -> Comparator.comparingDouble(e -> angleTo(player, e));
            case "Броня" -> Comparator.comparingInt(LivingEntity::getArmor);
            case "Откат" -> Comparator.comparingInt(e -> e.hurtTime);
            default -> Comparator.comparingDouble(e -> e.getBoundingBox().squaredMagnitude(eyes));
        };
        list.sort(order);
        return list;
    }

    private LivingEntity pick(ClientPlayerEntity player, List<LivingEntity> found) {
        if (player.isGliding()) {
            LivingEntity fly = zombie.client.module.impl.combat.ElytraTarget.flyTarget();
            if (fly != null && fly.isAlive() && found.contains(fly)) {
                return fly; // in the air the aura and ElytraTarget hunt the same player
            }
        }
        if (lockTarget.enabled() && locked != null && found.contains(locked)) {
            return locked;
        }
        return found.isEmpty() ? null : found.get(0);
    }

    /**
     * The true attack gate: the ray THIS tick's movement packet will carry (or the camera's own
     * look when nothing rotates) must pass through the target's hitbox, inflated by the 0.1
     * vanilla's own crosshair ray uses. This is exactly the test the server runs — a hit whose
     * ray misses is impossible for a vanilla client and is flagged instantly.
     */
    private boolean attackRayHits(ClientPlayerEntity player, LivingEntity target, boolean cameraLook) {
        // the movement packet this tick is what the server judges every hit against — and
        // lookThisTick() predicts it exactly, steered or not (with nothing steering it converges
        // on the camera look the packets already carry). One truth, always.
        float[] look = Rotations.lookThisTick();
        return CombatRay.hitsBox(player.getEyePos(), look[0], look[1], target.getBoundingBox(), 0.1);
    }

    /** Angular error between the CURRENT look and the target center, degrees — for flight hits. */
    private static double lookErrorTo(ClientPlayerEntity player, LivingEntity target) {
        Vec3d c = target.getBoundingBox().getCenter();
        float[] ang = Rotations.anglesTo(c.x, c.y, c.z);
        double dy = Math.abs(MathHelper.wrapDegrees(ang[0] - player.getYaw()));
        double dp = Math.abs(ang[1] - player.getPitch());
        return Math.sqrt(dy * dy + dp * dp);
    }

    /** A point inside the target box — real players do not stare at box centers. */
    private Vec3d aimPoint(LivingEntity target) {
        var box = target.getBoundingBox();
        if (aimPoint.is("Центр") || ThreadLocalRandom.current().nextDouble() < 0.25) {
            return box.getCenter();
        }
        ThreadLocalRandom random = ThreadLocalRandom.current();
        double x = box.minX + random.nextDouble() * (box.maxX - box.minX);
        double y = box.minY + (box.maxY - box.minY) * (0.25 + random.nextDouble() * 0.75);
        double z = box.minZ + random.nextDouble() * (box.maxZ - box.minZ);
        return new Vec3d(x, y, z);
    }

    /**
     * How far the sent look may be from the target center for the hit to land: the snap cap plus
     * the angular size of the hitbox. Stable against the aim noise, so the gate never flickers.
     */
    private double attackTolerance(ClientPlayerEntity player, LivingEntity target) {
        double size = target.getBoundingBox().maxX - target.getBoundingBox().minX;
        double distance = Math.max(0.6, target.getBoundingBox().getCenter().distanceTo(player.getEyePos()));
        double boxDeg = Math.toDegrees(Math.atan(size * 0.5 / distance));
        double cap = bypass.is("ShardAC") || bypass.is("PolarAC") ? 4.0 : snapCap.get();
        return cap + boxDeg;
    }

    /** Shield breaker only: an axe from the hotbar while the target blocks. No sword swaps. */
    private void swapToAxe(ClientPlayerEntity player) {
        for (int slot = 0; slot < 9; slot++) {
            ItemStack stack = player.getInventory().getStack(slot);
            if (!stack.isEmpty() && String.valueOf(net.minecraft.registry.Registries.ITEM.getId(stack.getItem()).getPath()).contains("axe")) {
                if (player.getInventory().getSelectedSlot() != slot) {
                    zombie.client.util.ItemSwap.selectSlot(player, slot);
                    // a real hand scrolls, then hits — never in the same instant as the switch
                    nextAttackAt = Math.max(nextAttackAt,
                            System.currentTimeMillis() + CombatAssist.slotSwapGapMs(bypass.get()));
                }
                return;
            }
        }
    }

    private static boolean isBlocking(LivingEntity target) {
        return target instanceof PlayerEntity p && p.isUsingItem() && p.getActiveItem().isOf(Items.SHIELD);
    }

    private static double angleTo(ClientPlayerEntity player, Entity target) {
        double dx = target.getX() - player.getX();
        double dz = target.getZ() - player.getZ();
        double yawTo = Math.toDegrees(Math.atan2(dz, dx)) - 90.0;
        return Math.abs(MathHelper.wrapDegrees((float) (yawTo - player.getYaw())));
    }
}
