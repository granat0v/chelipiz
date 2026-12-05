package net.minecraft.entity.effect;

import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.projectile.AbstractWindChargeEntity;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.collection.Pool;
import net.minecraft.world.World;

class WindChargedStatusEffect extends StatusEffect {
	private static float MIN_EXPLOSION_RADIUS;
	private static float EXPLOSION_RADIUS_RANDOM_RANGE;
	public WindChargedStatusEffect(StatusEffectCategory category, int color) { throw new UnsupportedOperationException(); }
	public void onEntityRemoval(ServerWorld world, LivingEntity entity, int amplifier, Entity.RemovalReason reason) { throw new UnsupportedOperationException(); }
	public WindChargedStatusEffect() {}
}
