package zombie.client.module.impl;

import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import zombie.client.module.Category;
import zombie.client.module.Module;
import zombie.client.module.ModuleManager;
import zombie.client.module.setting.BoolSetting;
import zombie.client.module.setting.ModeSetting;
import zombie.client.module.setting.NumberSetting;
import zombie.client.util.CombatAssist;

/**
 * Knockback control with honest, profile-capped modes:
 * <ul>
 *   <li><b>Легит</b> — a light, humanized horizontal reduction (the slider), effective value
 *       capped by the selected anticheat profile.</li>
 *   <li><b>Максимум</b> — ask for the full cancel; the profile cap still applies. On «Выкл»
 *       there is no anticheat measuring knockback, so the full cancel really happens there —
 *       and only there.</li>
 * </ul>
 *
 * <p>The old "Рейдж" mode (100% cancel + a position-compensation trick that shifted the player
 * by the dropped push during {@code sendMovementPackets}) is removed, because both halves were
 * fiction against a simulation anticheat: Grim confirms the server-sent velocity via
 * transactions and then compares the client's actual movement against it with a small,
 * slowly-regenerating offset budget — a fully cancelled knockback blows that budget on the
 * first hit and accumulates a setback every hit after. Teleporting the reported position by the
 * missing push does not hide it either: the compensation tick reports a displacement the
 * client's own physics never travelled, and the snap-back next tick is a second impossible
 * movement. What actually exists is the budget: a reduction inside the profile cap
 * ({@link CombatAssist#velocityReductionCap}) stays within the advantage the check regenerates
 * away between hits, especially when applied only in combat and smoothed per-hit so no two
 * knockbacks are reduced identically. Vertical knockback is never touched in «Легит» (jumps
 * and crits keep working); explosions follow the same cap unless disabled.
 *
 * <p>A saved «Рейдж» value no longer exists and falls back to «Легит» — the safe default — via
 * the mode sanitizer.
 */
public final class Velocity extends Module {
    private final ModeSetting mode = add(new ModeSetting("Режим", "Легит", "Легит", "Максимум")
            .describe("Максимум просит полное снятие, но профиль античита всё равно капает значение"));
    // legit
    private final NumberSetting reduction = add(new NumberSetting("Снижение", 35, 0, 100, 1, "%")
            .describe("Какую долю отбрасывания убирать в легит-режиме (сверху — кап профиля)")
            .visibleWhen(() -> mode.is("Легит")));
    private final BoolSetting onlyAir = add(new BoolSetting("Только в прыжках", true)
            .describe("Легит работает в прыжках: меньше снос по горизонтали — криты быстрее")
            .visibleWhen(() -> mode.is("Легит")));
    private final BoolSetting onlyCombat = add(new BoolSetting("Только в бою", true)
            .visibleWhen(() -> mode.is("Легит")));
    // shared
    private final ModeSetting bypass = add(new ModeSetting("Обход", "GrimNew", "Выкл", "GrimNew", "PolarAC", "ShardAC", "Vulcan", "Matrix")
            .describe("Кап снижения под античит сервера: Grim считает снятый КБ по транзакциям"));
    private final BoolSetting explosions = add(new BoolSetting("Взрывы", true)
            .describe("Тот же кап применяется и к взрывному отбрасыванию"));
    private final BoolSetting verticalRage = add(new BoolSetting("Вертикаль в максимуме", false)
            .describe("В «Максимум» резать и вертикаль (только полное снятие возможно на «Выкл») ")
            .visibleWhen(() -> mode.is("Максимум")));

    public Velocity() {
        super("Velocity", "Управление отбрасыванием с честным капом под античит: Grim видит снятый КБ по транзакциям, поэтому 100% — только без античита", Category.COMBAT);
    }

    @Override
    public String suffix() {
        return mode.get() + " · " + bypass.get();
    }

    public static Velocity active() {
        Velocity v = ModuleManager.get(Velocity.class);
        return v.isEnabled() ? v : null;
    }

    /** The reduction actually applied this hit: slider/mode request, capped by profile, humanized. */
    private double effectiveReduction() {
        double requested = mode.is("Максимум") ? 1.0 : reduction.get() / 100.0;
        double capped = Math.min(requested, CombatAssist.velocityReductionCap(bypass.get()));
        if (capped <= 0.0) {
            return 0.0;
        }
        // humanized: no two knockbacks are reduced identically, and never exactly at the cap
        double humanized = capped * (0.90 + ThreadLocalRandom.current().nextDouble() * 0.10);
        return MathHelper.clamp(humanized, 0.0, 1.0);
    }

    /** New velocity for an absolute velocity update. */
    public Vec3d blend(Vec3d current, Vec3d incoming) {
        Vec3d push = incoming.subtract(current);
        double removed = mode.is("Максимум") || legitApplies() ? effectiveReduction() : 0.0;
        if (removed <= 0.0) {
            return incoming;
        }
        double keep = 1.0 - removed;
        double keepY = mode.is("Максимум") && verticalRage.enabled() ? keep : 1.0;
        return new Vec3d(current.x + push.x * keep, current.y + push.y * keepY, current.z + push.z * keep);
    }

    /** Scales an additive push such as explosion knockback. */
    public Vec3d scale(Vec3d push) {
        if (!explosions.enabled()) {
            return push;
        }
        double removed = mode.is("Максимум") || legitApplies() ? effectiveReduction() : 0.0;
        if (removed <= 0.0) {
            return push;
        }
        double keep = 1.0 - removed;
        double keepY = mode.is("Максимум") && verticalRage.enabled() ? keep : 1.0;
        return new Vec3d(push.x * keep, push.y * keepY, push.z * keep);
    }

    private boolean legitApplies() {
        ClientPlayerEntity player = MinecraftClient.getInstance().player;
        if (player == null) {
            return false;
        }
        if (onlyCombat.enabled() && !inCombat(player)) {
            return false;
        }
        if (onlyAir.enabled() && player.isOnGround()) {
            return false;
        }
        return true;
    }

    private static boolean inCombat(ClientPlayerEntity player) {
        return player.hurtTime > 0 || AttackAura.currentTarget() != null;
    }

    /**
     * Movement-packet hooks (kept for the mixin). The old position-shift compensation is gone:
     * reporting a displacement the client's physics never travelled is itself a simulation
     * violation, so movement packets now always carry the real client position.
     */
    public static void beforeMoveSend(ClientPlayerEntity player) {
        // intentionally empty — see class doc
    }

    public static void afterMoveSend(ClientPlayerEntity player) {
        // intentionally empty — see class doc
    }
}
