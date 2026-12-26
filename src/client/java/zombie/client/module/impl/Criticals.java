package zombie.client.module.impl;

import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.registry.Registries;
import zombie.client.module.Category;
import zombie.client.module.Module;
import zombie.client.module.ModuleManager;
import zombie.client.module.setting.BoolSetting;
import zombie.client.module.setting.ModeSetting;

/**
 * Critical hits without a full jump. Packet mode reports a tiny hop right before the hit so the
 * server counts it as falling; Jump mode sets up real falling crits instead.
 */
public final class Criticals extends Module {
    private final ModeSetting mode = add(new ModeSetting("Режим", "Умный", "Пакет", "Умный", "Прыжок"));
    private final BoolSetting onlyWeapon = add(new BoolSetting("Только с оружием", true));

    private long nextAt;

    public Criticals() {
        super("Criticals", "Критический удар без полного прыжка", Category.COMBAT);
    }

    @Override
    public String suffix() {
        return mode.get();
    }

    /** Called right before the attack packet is sent. */
    public static void beforeAttack(Entity target) {
        Criticals module = ModuleManager.get(Criticals.class);
        ClientPlayerEntity player = MinecraftClient.getInstance().player;
        if (module == null || !module.isEnabled() || player == null || !(target instanceof LivingEntity)) {
            return;
        }
        if (module.mode.is("Прыжок")) {
            return; // real jumps happen in onTick
        }
        if (module.onlyWeapon.enabled() && !holdingWeapon(player)) {
            return;
        }
        if (module.mode.is("Умный")) {
            long now = System.currentTimeMillis();
            if (now < module.nextAt) {
                return;
            }
            module.nextAt = now + ThreadLocalRandom.current().nextLong(180, 420);
        }
        if (!player.isOnGround() || player.isTouchingWater() || player.isInLava() || player.isClimbing()
                || player.hasVehicle() || player.getAbilities().flying) {
            return;
        }
        double x = player.getX();
        double y = player.getY();
        double z = player.getZ();
        boolean collision = player.horizontalCollision;
        player.networkHandler.sendPacket(new PlayerMoveC2SPacket.PositionAndOnGround(x, y + 0.0625, z, false, collision));
        player.networkHandler.sendPacket(new PlayerMoveC2SPacket.PositionAndOnGround(x, y, z, false, collision));
    }

    @Override
    public void onTick() {
        MinecraftClient client = MinecraftClient.getInstance();
        ClientPlayerEntity player = client.player;
        if (player == null || client.world == null || !player.isAlive() || !mode.is("Прыжок")) {
            return;
        }
        if (onlyWeapon.enabled() && !holdingWeapon(player)) {
            return;
        }
        // Set up real crits: hop while in combat so hits land while falling.
        if (AttackAura.currentTarget() != null && player.isOnGround() && !player.getAbilities().flying
                && player.getVelocity().horizontalLengthSquared() > 1.0e-3
                && player.getAttackCooldownProgress(0.5f) > 0.65f) {
            player.jump();
        }
    }

    private static boolean holdingWeapon(ClientPlayerEntity player) {
        ItemStack stack = player.getInventory().getStack(player.getInventory().getSelectedSlot());
        if (stack.isEmpty()) {
            return false;
        }
        String id = Registries.ITEM.getId(stack.getItem()).getPath();
        return id.contains("sword") || id.contains("axe");
    }
}
