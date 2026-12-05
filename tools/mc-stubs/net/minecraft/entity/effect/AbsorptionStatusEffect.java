package net.minecraft.entity.effect;

import net.minecraft.entity.LivingEntity;
import net.minecraft.server.world.ServerWorld;

class AbsorptionStatusEffect extends StatusEffect {
	private static float BASE_ABSORPTION_PER_LEVEL;
	public AbsorptionStatusEffect(StatusEffectCategory category, int color) { throw new UnsupportedOperationException(); }
	public boolean applyUpdateEffect(ServerWorld world, LivingEntity entity, int amplifier) { throw new UnsupportedOperationException(); }
	public boolean canApplyUpdateEffect(int duration, int amplifier) { throw new UnsupportedOperationException(); }
	public void onApplied(LivingEntity entity, int amplifier) { throw new UnsupportedOperationException(); }
	public AbsorptionStatusEffect() {}
}
