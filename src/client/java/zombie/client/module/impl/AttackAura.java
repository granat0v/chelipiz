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
import net.minecraft.registry.Registries;
import net.minecraft.util.Hand;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import zombie.client.module.Category;
import zombie.client.module.Module;
import zombie.client.module.setting.BoolSetting;
import zombie.client.module.setting.ModeSetting;
import zombie.client.module.setting.MultiSetting;
import zombie.client.module.setting.NumberSetting;
import zombie.client.util.Clicks;
import zombie.client.util.Rotations;

/**
 * Melee aura with server-order-safe timing: the rotation is sent before the hit (like vanilla),
 * the hit fires only when the look the server already has is on the target, and aim/timing are
 * humanized (momentum turns, random aim points, non-metronome pacing) the way Meteor and
 * ThunderHack handle it. Per-anticheat limits come from {@link ServerProfile}.
 */
public final class AttackAura extends Module {
    private final ModeSetting mode = add(new ModeSetting("Режим", "Одна цель", "Одна цель", "Переключение", "Несколько"));
    private final NumberSetting range = add(new NumberSetting("Радиус", 3.4, 2.5, 6.0, 0.1, " бл."));
    private final NumberSetting wallRange = add(new NumberSetting("Сквозь стены", 0.0, 0.0, 6.0, 0.1, " бл."));
    private final NumberSetting perHit = add(new NumberSetting("Цели за удар", 2, 2, 6, 1)
            .visibleWhen(() -> mode.is("Несколько")));
    private final MultiSetting targets = add(new MultiSetting("Цели", List.of("Игроки", "Мобы", "Животные", "Невидимые"), "Игроки", "Мобы"));
    private final ModeSetting sort = add(new ModeSetting("Сначала", "Ближние", "Ближние", "Слабые", "По прицелу", "Броня", "Откат"));
    private final NumberSetting fov = add(new NumberSetting("Обзор", 180, 1, 180, 5, "°"));
    private final ModeSetting rotation = add(new ModeSetting("Повороты", "Тихие", "Выкл", "Камера", "Тихие"));
    private final ModeSetting aimPoint = add(new ModeSetting("Точка прицела", "Случайно", "Центр", "Случайно"));
    private final ModeSetting timing = add(new ModeSetting("Тайминг", "Кулдаун", "Кулдаун", "Клики"));
    private final NumberSetting cooldown = add(new NumberSetting("Готовность удара", 95, 50, 100, 1, "%")
            .visibleWhen(() -> timing.is("Кулдаун")));
    private final NumberSetting minCps = add(new NumberSetting("Мин. CPS", 7, 1, 20, 1)
            .visibleWhen(() -> timing.is("Клики")));
    private final NumberSetting maxCps = add(new NumberSetting("Макс. CPS", 11, 1, 20, 1)
            .visibleWhen(() -> timing.is("Клики")));
    private final BoolSetting smartCrit = add(new BoolSetting("Умные криты", true));
    private final BoolSetting autoJump = add(new BoolSetting("Прыжок для критов", false)
            .visibleWhen(smartCrit::enabled));
    private final BoolSetting onlyCrit = add(new BoolSetting("Только криты", false));
    private final ModeSetting weapon = add(new ModeSetting("Оружие", "Тихая", "Выкл", "Обычная", "Тихая"));
    private final BoolSetting onlyWeapon = add(new BoolSetting("Только с оружием", false));
    private final BoolSetting shieldBreaker = add(new BoolSetting("Ломать щит", true));
    private final BoolSetting sprintReset = add(new BoolSetting("Сброс спринта", true));
    private final BoolSetting lockTarget = add(new BoolSetting("Держать цель", true));
    private final BoolSetting pauseUsing = add(new BoolSetting("Пауза в еде", false));

    private LivingEntity locked;
    private Vec3d aimAt;
    private long nextAttackAt;
    private int switchIndex;
    private int weaponSlot = -1;
    private long weaponSetAt;

    private static LivingEntity lastTarget;
    private static long lastTargetAt;

    /** The entity attacked last within the past 5 s, or null. */
    public static LivingEntity currentTarget() {
        return System.currentTimeMillis() - lastTargetAt < 5000L ? lastTarget : null;
    }

    public AttackAura() {
        super("AttackAura", "Бьёт цели с человекоподобными поворотами и безопасным порядком пакетов", Category.COMBAT);
    }

    @Override
    public String suffix() {
        return mode.get();
    }

    @Override
    protected void onDisable() {
        locked = null;
        aimAt = null;
        restoreWeapon();
    }

    @Override
    public void onTick() {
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

        List<LivingEntity> found = collect(client, player);
        LivingEntity target = pick(player, found);
        if (target == null) {
            locked = null;
            aimAt = null;
            if (now - weaponSetAt > 600L) {
                restoreWeapon();
            }
            return;
        }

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
        if (hit.get(0) != locked || aimAt == null) {
            locked = hit.get(0);
            aimAt = aimPoint(locked);
        }

        // Weapon: best hotbar weapon (axe preferred when the target blocks with a shield).
        if (!weapon.is("Выкл") || shieldBreaker.enabled()) {
            prepareWeapon(player, locked);
        }
        if (onlyWeapon.enabled() && weaponScore(current(player)) < 0) {
            return;
        }

        // Rotation phase: always BEFORE the hit, like vanilla. Silent mode waits until the look
        // actually sent to the server is on the target, so the hit validates against it.
        boolean settled = true;
        if (rotation.is("Тихие")) {
            Rotations.aimAt(aimAt.x, aimAt.y, aimAt.z);
            settled = Rotations.isSettled(settleTolerance(player, locked));
        } else if (rotation.is("Камера")) {
            face(player, aimAt);
            settled = angleTo(player, locked) <= settleTolerance(player, locked) * 2.0f;
        }

        // Crit setup: a small jump makes the next hits land while falling (real crits).
        if (autoJump.enabled() && smartCrit.enabled() && player.isOnGround()
                && player.getVelocity().horizontalLengthSquared() > 1.0e-3) {
            player.jump();
        }
        boolean canCrit = player.fallDistance > 0.35 && !player.isTouchingWater() && !player.isInLava()
                && !player.hasVehicle() && player.getVelocity().y < 0.1;
        if (onlyCrit.enabled() && !canCrit) {
            return;
        }

        // Timing gate (cooldown pacing or humanized CPS model).
        if (now < nextAttackAt) {
            return;
        }
        if (timing.is("Кулдаун") && player.getAttackCooldownProgress(0.5f) < cooldown.get() / 100.0) {
            return;
        }
        if (!settled) {
            return; // finish the turn first — the hit would fail or flag otherwise
        }

        boolean wasSprinting = player.isSprinting();
        if (sprintReset.enabled() && wasSprinting) {
            player.setSprinting(false);
        }
        for (LivingEntity victim : hit) {
            client.interactionManager.attackEntity(player, victim);
        }
        player.swingHand(Hand.MAIN_HAND);
        if (sprintReset.enabled() && wasSprinting && player.getVelocity().horizontalLengthSquared() > 1.0e-3) {
            player.setSprinting(true);
        }

        lastTarget = hit.get(0);
        lastTargetAt = now;
        if (timing.is("Клики")) {
            nextAttackAt = now + Clicks.intervalMs(minCps.getInt(), maxCps.getInt(), ServerProfile.clickChaos());
        } else {
            // humans are not metronomes even with a full cooldown
            nextAttackAt = now + ThreadLocalRandom.current().nextLong(5, 60);
        }
    }

    private List<LivingEntity> collect(MinecraftClient client, ClientPlayerEntity player) {
        double reach = range.get();
        double wallReach = wallRange.get();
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
        if (lockTarget.enabled() && locked != null && found.contains(locked)) {
            return locked;
        }
        return found.isEmpty() ? null : found.get(0);
    }

    /** A point inside the target box — real players do not stare at box centers. */
    private static Vec3d aimPoint(LivingEntity target) {
        var box = target.getBoundingBox();
        if (ThreadLocalRandom.current().nextDouble() < 0.25) {
            return box.getCenter();
        }
        ThreadLocalRandom random = ThreadLocalRandom.current();
        double x = box.minX + random.nextDouble() * (box.maxX - box.minX);
        double y = box.minY + (box.maxY - box.minY) * (0.25 + random.nextDouble() * 0.75);
        double z = box.minZ + random.nextDouble() * (box.maxZ - box.minZ);
        return new Vec3d(x, y, z);
    }

    /** How close the sent look must be before the hit, in degrees: the angular size of the target. */
    private static float settleTolerance(ClientPlayerEntity player, LivingEntity target) {
        double size = target.getBoundingBox().maxX - target.getBoundingBox().minX;
        double distance = Math.max(0.6, target.getBoundingBox().getCenter().distanceTo(player.getEyePos()));
        double degrees = Math.toDegrees(Math.atan(size * 0.6 / distance));
        return (float) MathHelper.clamp(degrees, 2.0, 14.0);
    }

    private void prepareWeapon(ClientPlayerEntity player, LivingEntity target) {
        boolean needAxe = shieldBreaker.enabled() && isBlocking(target);
        int best = findBestWeapon(player, needAxe);
        if (best < 0) {
            return;
        }
        int selected = player.getInventory().getSelectedSlot();
        if (selected == best) {
            return;
        }
        if (!weapon.is("Выкл")) {
            if (weaponSlot < 0) {
                weaponSlot = selected;
            }
            player.getInventory().setSelectedSlot(best);
            weaponSetAt = System.currentTimeMillis();
        }
    }

    private void restoreWeapon() {
        MinecraftClient client = MinecraftClient.getInstance();
        if (weaponSlot >= 0 && client.player != null && weapon.is("Тихая")) {
            client.player.getInventory().setSelectedSlot(weaponSlot);
        }
        weaponSlot = -1;
    }

    private static boolean isBlocking(LivingEntity target) {
        return target instanceof PlayerEntity p && p.isUsingItem() && p.getActiveItem().isOf(Items.SHIELD);
    }

    private static ItemStack current(ClientPlayerEntity player) {
        return player.getInventory().getStack(player.getInventory().getSelectedSlot());
    }

    private static int findBestWeapon(ClientPlayerEntity player, boolean needAxe) {
        int best = -1;
        int bestScore = -1;
        for (int slot = 0; slot < 9; slot++) {
            ItemStack stack = player.getInventory().getStack(slot);
            int score = weaponScore(stack);
            if (score < 0) {
                continue;
            }
            if (needAxe && Registries.ITEM.getId(stack.getItem()).getPath().contains("axe")) {
                score += 100;
            }
            if (score > bestScore) {
                bestScore = score;
                best = slot;
            }
        }
        return best;
    }

    private static int weaponScore(ItemStack stack) {
        if (stack == null || stack.isEmpty()) {
            return -1;
        }
        String id = Registries.ITEM.getId(stack.getItem()).getPath();
        boolean sword = id.contains("sword");
        boolean axe = id.contains("axe");
        if (!sword && !axe) {
            return -1;
        }
        int tier = id.contains("netherite") ? 5 : id.contains("diamond") ? 4 : id.contains("iron") ? 3
                : id.contains("stone") ? 2 : id.contains("wooden") || id.contains("golden") ? 1 : 0;
        return tier * 2 + (sword ? 2 : 1);
    }

    private static double angleTo(ClientPlayerEntity player, Entity target) {
        double dx = target.getX() - player.getX();
        double dz = target.getZ() - player.getZ();
        double yawTo = Math.toDegrees(Math.atan2(dz, dx)) - 90.0;
        return Math.abs(MathHelper.wrapDegrees((float) (yawTo - player.getYaw())));
    }

    private static void face(ClientPlayerEntity player, Vec3d point) {
        double dx = point.x - player.getX();
        double dy = point.y - player.getEyePos().y;
        double dz = point.z - player.getZ();
        double flat = Math.sqrt(dx * dx + dz * dz);
        player.setYaw(player.getYaw() + MathHelper.wrapDegrees(
                (float) (Math.toDegrees(Math.atan2(dz, dx)) - 90.0 - player.getYaw())));
        player.setPitch(MathHelper.clamp((float) -Math.toDegrees(Math.atan2(dy, flat)), -90f, 90f));
    }
}
