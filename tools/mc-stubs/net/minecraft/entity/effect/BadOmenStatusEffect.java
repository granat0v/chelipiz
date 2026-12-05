package net.minecraft.entity.effect;

import net.minecraft.entity.LivingEntity;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.village.raid.Raid;
import net.minecraft.world.Difficulty;

class BadOmenStatusEffect extends StatusEffect {
	private static int RAID_OMEN_DURATION;
	public BadOmenStatusEffect(StatusEffectCategory category, int color) { throw new UnsupportedOperationException(); }
	public boolean canApplyUpdateEffect(int duration, int amplifier) { throw new UnsupportedOperationException(); }
	public boolean applyUpdateEffect(ServerWorld world, LivingEntity entity, int amplifier) { throw new UnsupportedOperationException(); }
	public BadOmenStatusEffect() {}
}
