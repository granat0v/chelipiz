package net.minecraft.entity.effect;

import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.server.world.ServerWorld;
import org.jspecify.annotations.Nullable;

class InstantHealthOrDamageStatusEffect extends InstantStatusEffect {
	private boolean damage;
	public InstantHealthOrDamageStatusEffect(StatusEffectCategory category, int color, boolean damage) { throw new UnsupportedOperationException(); }
	public boolean applyUpdateEffect(ServerWorld world, LivingEntity entity, int amplifier) { throw new UnsupportedOperationException(); }
	public void applyInstantEffect(ServerWorld world, Entity effectEntity, Entity attacker, LivingEntity target, int amplifier, double proximity) { throw new UnsupportedOperationException(); }
	public InstantHealthOrDamageStatusEffect() {}
}
