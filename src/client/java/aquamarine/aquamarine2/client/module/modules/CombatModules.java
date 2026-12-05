package aquamarine.aquamarine2.client.module.modules;

import aquamarine.aquamarine2.client.module.Category;
import aquamarine.aquamarine2.client.module.Module;
import aquamarine.aquamarine2.client.setting.BooleanSetting;
import aquamarine.aquamarine2.client.setting.ModeSetting;
import aquamarine.aquamarine2.client.setting.NumberSetting;
import aquamarine.aquamarine2.client.util.FriendManager;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

import java.util.concurrent.ThreadLocalRandom;

public final class CombatModules {
    private CombatModules() {
    }

    public static boolean isWeapon(ItemStack stack) {
        if (stack == null || stack.isEmpty()) return false;
        return stack.isIn(ItemTags.SWORDS)
                || stack.isIn(ItemTags.AXES)
                || stack.isIn(ItemTags.MELEE_WEAPON_ENCHANTABLE);
    }

    // ==================== 1. TRIGGER BOT ====================
    public static final class TriggerBotModule extends Module {
        public final NumberSetting range = addSetting(new NumberSetting("range", "Дистанция", "Range", 3.1, 2.5, 4.5, 0.1, "m"));
        public final NumberSetting cooldown = addSetting(new NumberSetting("cooldown", "Готовность удара", "Attack Cooldown", 92, 50, 100, 1, "%"));
        public final NumberSetting minDelay = addSetting(new NumberSetting("min_delay", "Мин. задержка", "Min Delay", 18, 0, 150, 5, "ms"));
        public final NumberSetting maxDelay = addSetting(new NumberSetting("max_delay", "Макс. задержка", "Max Delay", 45, 0, 200, 5, "ms"));
        public final BooleanSetting onlyCrits = addSetting(new BooleanSetting("only_crits", "Только криты в прыжке", "Criticals Only", false));
        public final BooleanSetting weaponOnly = addSetting(new BooleanSetting("weapon_only", "Только с оружием", "Weapon Only", true));
        public final BooleanSetting playersOnly = addSetting(new BooleanSetting("players_only", "Только игроки", "Players Only", false));

        private long nextAttackTimeMs = 0L;

        public TriggerBotModule() {
            super("trigger_bot", "Авто-удар", "TriggerBot",
                    "Атакует цель под прицелом по готовности удара",
                    "Attacks crosshair target when attack cooldown is ready",
                    Category.COMBAT);
        }

        @Override
        public String hudSuffix() {
            return range.formatValue();
        }

        @Override
        public void onTick() {
            if (mc.player == null || mc.world == null || mc.interactionManager == null || mc.currentScreen != null) {
                return;
            }
            if (mc.player.isUsingItem()) {
                return;
            }
            if (weaponOnly.get() && !isWeapon(mc.player.getMainHandStack())) {
                return;
            }
            if (!(mc.crosshairTarget instanceof EntityHitResult ehr)) {
                return;
            }
            Entity target = ehr.getEntity();
            if (!(target instanceof LivingEntity living) || !living.isAlive() || target == mc.player) {
                return;
            }
            if (playersOnly.get() && !(target instanceof PlayerEntity)) {
                return;
            }
            if (target instanceof PlayerEntity pe && FriendManager.isFriend(pe.getName().getString())) {
                return;
            }
            if (mc.player.distanceTo(target) > range.floatValue()) {
                return;
            }
            if (mc.player.getAttackCooldownProgress(0.5f) < (cooldown.floatValue() / 100.0f)) {
                return;
            }
            if (onlyCrits.get() && !mc.player.isOnGround() && mc.player.getVelocity().y >= -0.04) {
                return;
            }
            if (onlyCrits.get() && mc.player.isOnGround()) {
                return;
            }
            long now = System.currentTimeMillis();
            if (now < nextAttackTimeMs) {
                return;
            }

            mc.interactionManager.attackEntity(mc.player, target);
            mc.player.swingHand(Hand.MAIN_HAND);

            int lo = Math.min(minDelay.intValue(), maxDelay.intValue());
            int hi = Math.max(minDelay.intValue(), maxDelay.intValue());
            long jitter = lo == hi ? lo : ThreadLocalRandom.current().nextInt(lo, hi + 1);
            nextAttackTimeMs = now + Math.max(25L, jitter);
        }
    }

    // ==================== 2. AIM ASSIST ====================
    public static final class AimAssistModule extends Module {
        public final NumberSetting range = addSetting(new NumberSetting("range", "Дистанция", "Range", 3.8, 2.5, 6.0, 0.1, "m"));
        public final NumberSetting fov = addSetting(new NumberSetting("fov", "Угол обзора", "FOV Cone", 75, 15, 180, 5, "°"));
        public final NumberSetting speedH = addSetting(new NumberSetting("speed_h", "Плавность X", "Horizontal Speed", 4.2, 0.5, 12.0, 0.2, ""));
        public final NumberSetting speedV = addSetting(new NumberSetting("speed_v", "Плавность Y", "Vertical Speed", 1.8, 0.0, 8.0, 0.2, ""));
        public final BooleanSetting clickOnly = addSetting(new BooleanSetting("click_only", "Только при атаке", "Click Only", true));
        public final BooleanSetting weaponOnly = addSetting(new BooleanSetting("weapon_only", "Только с оружием", "Weapon Only", true));
        public final BooleanSetting playersOnly = addSetting(new BooleanSetting("players_only", "Только игроки", "Players Only", true));

        public AimAssistModule() {
            super("aim_assist", "Доводка прицела", "AimAssist",
                    "Плавная помощь наведения камеры в пределах угла обзора",
                    "Smooth camera assist toward the closest target inside FOV",
                    Category.COMBAT);
        }

        @Override
        public String hudSuffix() {
            return fov.formatValue();
        }

        @Override
        public void onRenderFrame(float dt) {
            if (mc.player == null || mc.world == null || mc.currentScreen != null) {
                return;
            }
            if (clickOnly.get() && !mc.options.attackKey.isPressed()) {
                return;
            }
            if (weaponOnly.get() && !isWeapon(mc.player.getMainHandStack())) {
                return;
            }

            LivingEntity best = null;
            double bestAngle = fov.get() * 0.5;
            Vec3d eyePos = mc.player.getEyePos();

            for (Entity e : mc.world.getEntities()) {
                if (!(e instanceof LivingEntity le) || e == mc.player || !le.isAlive() || le.isInvisible()) {
                    continue;
                }
                if (playersOnly.get() && !(e instanceof PlayerEntity)) {
                    continue;
                }
                if (e instanceof PlayerEntity pe && FriendManager.isFriend(pe.getName().getString())) {
                    continue;
                }
                if (mc.player.distanceTo(e) > range.floatValue()) {
                    continue;
                }
                Vec3d targetCenter = e.getBoundingBox().getCenter();
                double dx = targetCenter.x - eyePos.x;
                double dz = targetCenter.z - eyePos.z;
                float reqYaw = (float) (MathHelper.atan2(dz, dx) * (180.0 / Math.PI)) - 90.0f;
                float diffYaw = Math.abs(MathHelper.wrapDegrees(reqYaw - mc.player.getYaw()));
                if (diffYaw < bestAngle) {
                    bestAngle = diffYaw;
                    best = le;
                }
            }

            if (best == null) {
                return;
            }

            Vec3d aimPoint = best.getBoundingBox().getCenter();
            double dx = aimPoint.x - eyePos.x;
            double dy = aimPoint.y - eyePos.y;
            double dz = aimPoint.z - eyePos.z;
            double horiz = Math.sqrt(dx * dx + dz * dz);

            float targetYaw = (float) (MathHelper.atan2(dz, dx) * (180.0 / Math.PI)) - 90.0f;
            float targetPitch = (float) -(MathHelper.atan2(dy, horiz) * (180.0 / Math.PI));

            float yawDelta = MathHelper.wrapDegrees(targetYaw - mc.player.getYaw());
            float pitchDelta = MathHelper.wrapDegrees(targetPitch - mc.player.getPitch());

            float factorH = Math.min(1.0f, speedH.floatValue() * dt);
            float factorV = Math.min(1.0f, speedV.floatValue() * dt);

            if (Math.abs(yawDelta) > 0.35f) {
                mc.player.setYaw(mc.player.getYaw() + yawDelta * factorH);
            }
            if (speedV.get() > 0.05 && Math.abs(pitchDelta) > 0.45f) {
                mc.player.setPitch(MathHelper.clamp(mc.player.getPitch() + pitchDelta * factorV, -89.5f, 89.5f));
            }
        }
    }

    // ==================== 3. SPRINT RESET (W-TAP) ====================
    public static final class SprintResetModule extends Module {
        public final NumberSetting holdTicks = addSetting(new NumberSetting("hold_ticks", "Длительность сброса", "Reset Ticks", 2, 1, 5, 1, "t"));
        public final NumberSetting chance = addSetting(new NumberSetting("chance", "Шанс срабатывания", "Chance", 100, 25, 100, 5, "%"));

        private int remainingResetTicks = 0;

        public SprintResetModule() {
            super("sprint_reset", "Сброс спринта", "SprintReset",
                    "Кратковременно сбрасывает спринт при ударе для усиления отбрасывания",
                    "Briefly resets sprint on melee hit for stronger knockback",
                    Category.COMBAT);
        }

        public void notifyAttack() {
            if (!isEnabled() || mc.player == null || !mc.player.isSprinting()) {
                return;
            }
            if (ThreadLocalRandom.current().nextInt(100) < chance.intValue()) {
                remainingResetTicks = holdTicks.intValue();
            }
        }

        @Override
        public void onTick() {
            if (mc.player == null) {
                remainingResetTicks = 0;
                return;
            }
            if (remainingResetTicks > 0) {
                mc.player.setSprinting(false);
                remainingResetTicks--;
            }
        }
    }

    // ==================== 4. AUTO TOTEM ====================
    public static final class AutoTotemModule extends Module {
        public final NumberSetting healthThreshold = addSetting(new NumberSetting("health", "Порог здоровья", "Health Threshold", 12.0, 2.0, 20.0, 0.5, "HP"));
        public final NumberSetting swapDelayTicks = addSetting(new NumberSetting("delay", "Задержка слота", "Swap Delay", 1, 0, 6, 1, "t"));
        public final BooleanSetting fallDanger = addSetting(new BooleanSetting("fall_danger", "Учитывать падение", "Fall Danger", true));

        private int cooldownTicks = 0;

        public AutoTotemModule() {
            super("auto_totem", "Авто-тотем", "AutoTotem",
                    "Перемещает тотем бессмертия во вторую руку при низком здоровье",
                    "Equips a Totem of Undying into offhand below health threshold",
                    Category.COMBAT);
        }

        @Override
        public String hudSuffix() {
            return healthThreshold.formatValue();
        }

        @Override
        public void onTick() {
            if (mc.player == null || mc.interactionManager == null) {
                return;
            }
            if (cooldownTicks > 0) {
                cooldownTicks--;
                return;
            }
            if (mc.currentScreen instanceof HandledScreen<?>) {
                return;
            }
            ItemStack offhand = mc.player.getEquippedStack(EquipmentSlot.OFFHAND);
            if (offhand.isOf(Items.TOTEM_OF_UNDYING)) {
                return;
            }

            float totalHp = mc.player.getHealth() + mc.player.getAbsorptionAmount();
            boolean danger = totalHp <= healthThreshold.floatValue()
                    || (fallDanger.get() && mc.player.fallDistance > 10.0f);
            if (!danger) {
                return;
            }

            int foundSlot = -1;
            for (int i = 0; i < 36; i++) {
                if (mc.player.getInventory().getStack(i).isOf(Items.TOTEM_OF_UNDYING)) {
                    foundSlot = i;
                    break;
                }
            }
            if (foundSlot == -1) {
                return;
            }

            int syncId = mc.player.playerScreenHandler.syncId;
            int containerSlot = foundSlot < 9 ? (foundSlot + 36) : foundSlot;
            mc.interactionManager.clickSlot(syncId, containerSlot, 40, SlotActionType.SWAP, mc.player);
            cooldownTicks = swapDelayTicks.intValue() + 1;
        }
    }

    // ==================== 5. NO FRIEND HIT ====================
    public static final class NoFriendHitModule extends Module {
        public NoFriendHitModule() {
            super("no_friend_hit", "Защита друзей", "NoFriendHit",
                    "Блокирует случайные удары по игрокам из списка друзей",
                    "Prevents accidentally attacking players in your friend list",
                    Category.COMBAT);
        }
    }

    // ==================== 6. HIT FEEDBACK ====================
    public static final class HitFeedbackModule extends Module {
        public final ModeSetting soundType = addSetting(new ModeSetting("sound", "Звук попадания", "Hit Sound", 0,
                new ModeSetting.Option("none", "Выкл", "None"),
                new ModeSetting.Option("orb", "Сфера", "Orb"),
                new ModeSetting.Option("chime", "Аметист", "Chime"),
                new ModeSetting.Option("bell", "Колокольчик", "Bell")
        ));
        public final NumberSetting pitch = addSetting(new NumberSetting("pitch", "Тон звука", "Pitch", 1.15, 0.5, 2.0, 0.05, "x")
                .visibleWhen(() -> !soundType.is("none")));
        public final NumberSetting volume = addSetting(new NumberSetting("volume", "Громкость", "Volume", 0.55, 0.1, 1.0, 0.05, "")
                .visibleWhen(() -> !soundType.is("none")));
        public final BooleanSetting hitMarker = addSetting(new BooleanSetting("marker", "Метка на прицеле", "Crosshair Marker", true));

        private long lastHitTimeMs = 0L;

        public HitFeedbackModule() {
            super("hit_feedback", "Отклик удара", "HitFeedback",
                    "Тонкий звуковой отклик и метка на прицеле при попадании",
                    "Subtle audio cue and crosshair hit marker on successful hit",
                    Category.COMBAT);
        }

        public void onAttackLanded() {
            lastHitTimeMs = System.currentTimeMillis();
            if (!isEnabled() || mc.player == null) {
                return;
            }
            if (!soundType.is("none")) {
                var evt = switch (soundType.current().id()) {
                    case "chime" -> SoundEvents.BLOCK_AMETHYST_BLOCK_CHIME;
                    case "bell" -> SoundEvents.BLOCK_NOTE_BLOCK_BELL.value();
                    default -> SoundEvents.ENTITY_EXPERIENCE_ORB_PICKUP;
                };
                mc.player.playSound(evt, volume.floatValue(), pitch.floatValue());
            }
        }

        public float markerAlpha() {
            if (!isEnabled() || !hitMarker.get()) return 0.0f;
            long elapsed = System.currentTimeMillis() - lastHitTimeMs;
            if (elapsed < 0 || elapsed > 240L) return 0.0f;
            return 1.0f - (elapsed / 240.0f);
        }
    }
}
