package net.minecraft.entity.effect;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.world.ServerWorld;

class HungerStatusEffect extends StatusEffect {
	private static float BASE_EXHAUSTION_PER_TICK;
	public HungerStatusEffect(StatusEffectCategory category, int color) { throw new UnsupportedOperationException(); }
	public boolean applyUpdateEffect(ServerWorld world, LivingEntity entity, int amplifier) { throw new UnsupportedOperationException(); }
	public boolean canApplyUpdateEffect(int duration, int amplifier) { throw new UnsupportedOperationException(); }
	public HungerStatusEffect() {}
}
