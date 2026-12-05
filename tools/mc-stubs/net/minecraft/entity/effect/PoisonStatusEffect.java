package net.minecraft.entity.effect;

import net.minecraft.entity.LivingEntity;
import net.minecraft.server.world.ServerWorld;

public class PoisonStatusEffect extends StatusEffect {
	public static int FLOWER_CONTACT_EFFECT_DURATION;
	public PoisonStatusEffect(StatusEffectCategory category, int color) { throw new UnsupportedOperationException(); }
	public boolean applyUpdateEffect(ServerWorld world, LivingEntity entity, int amplifier) { throw new UnsupportedOperationException(); }
	public boolean canApplyUpdateEffect(int duration, int amplifier) { throw new UnsupportedOperationException(); }
	public PoisonStatusEffect() {}
}
