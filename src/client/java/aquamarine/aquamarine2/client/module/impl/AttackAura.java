package aquamarine.aquamarine2.client.module.impl;

import aquamarine.aquamarine2.client.module.Category;
import aquamarine.aquamarine2.client.module.Module;
import aquamarine.aquamarine2.client.module.setting.BoolSetting;
import aquamarine.aquamarine2.client.module.setting.ModeSetting;
import aquamarine.aquamarine2.client.module.setting.MultiSetting;
import aquamarine.aquamarine2.client.module.setting.NumberSetting;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.decoration.ArmorStandEntity;
import net.minecraft.entity.mob.Monster;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.Hand;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/** Attacks entities in reach whenever the attack cooldown is ready. */
public final class AttackAura extends Module {
    private final ModeSetting mode = add(new ModeSetting("Режим", "Одна цель", "Одна цель", "Переключение", "Несколько"));
    private final NumberSetting range = add(new NumberSetting("Радиус", 3.6, 2.5, 6.0, 0.1, " бл."));
    private final NumberSetting perHit = add(new NumberSetting("Цели за удар", 2, 2, 6, 1).visibleWhen(() -> mode.is("Несколько")));
    private final MultiSetting targets = add(new MultiSetting("Цели", List.of("Игроки", "Мобы", "Животные", "Невидимые"), "Игроки", "Мобы"));
    private final BoolSetting walls = add(new BoolSetting("Сквозь стены", false));
    private final ModeSetting sort = add(new ModeSetting("Сначала", "Ближние", "Ближние", "Слабые", "По прицелу"));
    private final BoolSetting rotate = add(new BoolSetting("Поворачивать камеру", false));
    private final NumberSetting cooldown = add(new NumberSetting("Готовность удара", 95, 50, 100, 1, "%"));

    private int switchIndex;
    private static LivingEntity lastTarget;
    private static long lastTargetAt;

    /** The entity hit last within the past 5 s, or null. */
    public static LivingEntity currentTarget() {
        return System.currentTimeMillis() - lastTargetAt < 5000L ? lastTarget : null;
    }

    public AttackAura() {
        super("AttackAura", "Бьёт цели в радиусе, как только готов удар", Category.COMBAT);
    }

    @Override
    public String suffix() {
        return mode.get();
    }

    @Override
    public void onTick() {
        MinecraftClient client = MinecraftClient.getInstance();
        ClientPlayerEntity player = client.player;
        if (player == null || client.world == null || client.interactionManager == null || player.isSpectator()
                || !player.isAlive() || client.currentScreen != null && !(client.currentScreen instanceof aquamarine.aquamarine2.client.ui.clickgui.ClickGuiScreen)) {
            return;
        }
        if (player.getAttackCooldownProgress(0.5f) < cooldown.get() / 100.0) {
            return;
        }
        List<LivingEntity> found = collect(client, player);
        if (found.isEmpty()) {
            return;
        }
        List<LivingEntity> hit = new ArrayList<>();
        if (mode.is("Несколько")) {
            hit.addAll(found.subList(0, Math.min(found.size(), perHit.get().intValue())));
        } else if (mode.is("Переключение")) {
            switchIndex = (switchIndex + 1) % found.size();
            hit.add(found.get(switchIndex));
        } else {
            hit.add(found.get(0));
        }
        if (rotate.enabled()) {
            face(player, hit.get(0));
        }
        for (LivingEntity target : hit) {
            client.interactionManager.attackEntity(player, target);
        }
        lastTarget = hit.get(0);
        lastTargetAt = System.currentTimeMillis();
        player.swingHand(Hand.MAIN_HAND);
    }

    private List<LivingEntity> collect(MinecraftClient client, ClientPlayerEntity player) {
        double reach = range.get();
        Vec3d eyes = player.getEyePos();
        List<LivingEntity> list = new ArrayList<>();
        for (Entity entity : client.world.getEntities()) {
            if (!(entity instanceof LivingEntity living) || living == player || !living.isAlive() || living.isRemoved()
                    || living instanceof ArmorStandEntity || living.getHealth() <= 0f) {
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
            if (living.getBoundingBox().squaredMagnitude(eyes) > reach * reach) {
                continue;
            }
            if (!walls.enabled() && !player.canSee(living)) {
                continue;
            }
            list.add(living);
        }
        Comparator<LivingEntity> order = switch (sort.get()) {
            case "Слабые" -> Comparator.comparingDouble(e -> e.getHealth() + e.getAbsorptionAmount());
            case "По прицелу" -> Comparator.comparingDouble(e -> angleTo(player, e));
            default -> Comparator.comparingDouble(e -> e.getBoundingBox().squaredMagnitude(eyes));
        };
        list.sort(order);
        return list;
    }

    private static double angleTo(ClientPlayerEntity player, Entity target) {
        float[] r = rotations(player, target);
        return Math.abs(MathHelper.wrapDegrees(r[0] - player.getYaw())) + Math.abs(r[1] - player.getPitch());
    }

    private static float[] rotations(ClientPlayerEntity player, Entity target) {
        Vec3d eyes = player.getEyePos();
        Vec3d aim = target.getBoundingBox().getCenter();
        double dx = aim.x - eyes.x;
        double dy = aim.y - eyes.y;
        double dz = aim.z - eyes.z;
        double flat = Math.sqrt(dx * dx + dz * dz);
        float yaw = (float) Math.toDegrees(Math.atan2(dz, dx)) - 90f;
        float pitch = (float) -Math.toDegrees(Math.atan2(dy, flat));
        return new float[]{yaw, MathHelper.clamp(pitch, -90f, 90f)};
    }

    private static void face(ClientPlayerEntity player, Entity target) {
        float[] r = rotations(player, target);
        player.setYaw(player.getYaw() + MathHelper.wrapDegrees(r[0] - player.getYaw()));
        player.setPitch(r[1]);
    }
}
