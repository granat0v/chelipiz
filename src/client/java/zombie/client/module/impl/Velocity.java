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

/**
 * Knockback control with two modes, each picking its own behaviour per situation:
 * <ul>
 *   <li><b>Легит</b> — a light, humanized reduction that works in jump PvP: less horizontal push
 *       while you are in the air keeps you in melee range, so crit combos come faster. Vertical
 *       knockback is untouched so jumps still work.</li>
 *   <li><b>Рейдж</b> — full knockback removal, built GrimNew-style: the knockback is dropped on
 *       the packet and the next movement packets carry the displacement the server's prediction
 *       expects (the "EventMove" compensation), so the simulation stays consistent.</li>
 * </ul>
 */
public final class Velocity extends Module {
    private final ModeSetting mode = add(new ModeSetting("Режим", "Легит", "Легит", "Рейдж"));
    // legit
    private final NumberSetting reduction = add(new NumberSetting("Снижение", 35, 0, 100, 1, "%")
            .describe("Какую долю отбрасывания убирать в легит-режиме")
            .visibleWhen(() -> mode.is("Легит")));
    private final BoolSetting onlyAir = add(new BoolSetting("Только в прыжках", true)
            .describe("Легит работает в прыжках: меньше снос по горизонтали — криты быстрее")
            .visibleWhen(() -> mode.is("Легит")));
    private final BoolSetting onlyCombat = add(new BoolSetting("Только в бою", true)
            .visibleWhen(() -> mode.is("Легит")));
    // rage
    private final BoolSetting explosions = add(new BoolSetting("Взрывы", true)
            .visibleWhen(() -> mode.is("Рейдж")));
    private final BoolSetting compensate = add(new BoolSetting("Компенсация движения", true)
            .describe("GrimNew-стиль: пакет движения несёт ожидаемый сервером сдвиг (EventMove)")
            .visibleWhen(() -> mode.is("Рейдж")));
    private final NumberSetting compensateTicks = add(new NumberSetting("Тик компенсации", 1, 1, 3, 1, " т.")
            .visibleWhen(() -> mode.is("Рейдж") && compensate.enabled()));

    // rage state: the push that was dropped and is owed to the server's prediction
    private static boolean flag;
    private static Vec3d pendingPush = Vec3d.ZERO;
    private static int compensateLeft;
    private static double savedX;
    private static double savedY;
    private static double savedZ;
    private static boolean shifted;

    public Velocity() {
        super("Velocity", "Управление отбрасыванием: легит для PvP и рейдж 100% под GrimNew", Category.COMBAT);
    }

    @Override
    public String suffix() {
        return mode.get();
    }

    @Override
    protected void onDisable() {
        flag = false;
        pendingPush = Vec3d.ZERO;
        compensateLeft = 0;
    }

    public static Velocity active() {
        Velocity v = ModuleManager.get(Velocity.class);
        return v.isEnabled() ? v : null;
    }

    /** New velocity for an absolute velocity update. */
    public Vec3d blend(Vec3d current, Vec3d incoming) {
        Vec3d push = incoming.subtract(current);
        if (mode.is("Рейдж")) {
            remember(push);
            return new Vec3d(current.x, current.y, current.z);
        }
        double removed = legitApplies() ? reduction.get() / 100.0 : 0.0;
        if (removed <= 0.0) {
            return incoming;
        }
        // humanized: no two knockbacks are reduced identically
        removed = MathHelper.clamp(removed * (0.94 + ThreadLocalRandom.current().nextDouble() * 0.12), 0.0, 1.0);
        double keep = 1.0 - removed;
        // horizontal only — vertical stays so jumps and crits keep working
        return new Vec3d(current.x + push.x * keep, current.y + push.y, current.z + push.z * keep);
    }

    /** Scales an additive push such as explosion knockback. */
    public Vec3d scale(Vec3d push) {
        if (mode.is("Рейдж")) {
            if (!explosions.enabled()) {
                return push;
            }
            remember(push);
            return Vec3d.ZERO;
        }
        double removed = legitApplies() ? reduction.get() / 100.0 : 0.0;
        if (removed <= 0.0) {
            return push;
        }
        removed = MathHelper.clamp(removed * (0.94 + ThreadLocalRandom.current().nextDouble() * 0.12), 0.0, 1.0);
        double keep = 1.0 - removed;
        return new Vec3d(push.x * keep, push.y, push.z * keep);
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

    private void remember(Vec3d push) {
        if (!compensate.enabled()) {
            return;
        }
        flag = true;
        pendingPush = pendingPush.add(push);
        compensateLeft = Math.max(1, compensateTicks.getInt());
    }

    /**
     * Movement event hook (the "EventMove" compensation): while a dropped knockback is owed, the
     * movement packets of the next ticks carry the displacement the server predicted, so its
     * simulation stays consistent while the client never actually moved.
     */
    public static void beforeMoveSend(ClientPlayerEntity player) {
        shifted = false;
        if (!flag || compensateLeft <= 0) {
            return;
        }
        Velocity module = active();
        if (module == null || !module.compensate.enabled()) {
            return;
        }
        savedX = player.getX();
        savedY = player.getY();
        savedZ = player.getZ();
        double share = 1.0 / Math.max(1, module.compensateTicks.getInt());
        player.setPosition(savedX + pendingPush.x * share, savedY + pendingPush.y * share, savedZ + pendingPush.z * share);
        shifted = true;
    }

    public static void afterMoveSend(ClientPlayerEntity player) {
        if (!shifted) {
            return;
        }
        shifted = false;
        player.setPosition(savedX, savedY, savedZ);
        compensateLeft--;
        if (compensateLeft <= 0) {
            flag = false;
            pendingPush = Vec3d.ZERO;
        }
    }
}
