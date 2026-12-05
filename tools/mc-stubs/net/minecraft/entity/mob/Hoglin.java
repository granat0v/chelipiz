package net.minecraft.entity.mob;

import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.Vec3d;

public interface Hoglin {
	public static final int MIN_MOVEMENT_COOLDOWN = 0;
	public static final float BABY_SPAWN_CHANCE = 0f;
	int getMovementCooldownTicks();
	static boolean tryAttack(ServerWorld world, LivingEntity attacker, LivingEntity target) { throw new UnsupportedOperationException(); }
	static void knockback(LivingEntity attacker, LivingEntity target) { throw new UnsupportedOperationException(); }
}
