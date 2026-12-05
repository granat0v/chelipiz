package net.minecraft.entity.effect;

import com.google.common.annotations.VisibleForTesting;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.mob.SlimeEntity;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.World;
import net.minecraft.world.rule.GameRules;
import java.util.ArrayList;
import java.util.List;
import java.util.function.ToIntFunction;

class OozingStatusEffect extends StatusEffect {
	private static int SLIME_SEARCH_RADIUS;
	private static double SLIME_SPAWN_Y_OFFSET;
	public static int SPAWNED_SLIME_SIZE;
	private ToIntFunction<Random> slimeCountFunction;
	public OozingStatusEffect(StatusEffectCategory category, int color, ToIntFunction<Random> slimeCountFunction) { throw new UnsupportedOperationException(); }
	protected static int getSlimesToSpawn(int maxEntityCramming, SlimeCounter slimeCounter, int potentialSlimes) { throw new UnsupportedOperationException(); }
	public void onEntityRemoval(ServerWorld world, LivingEntity entity, int amplifier, Entity.RemovalReason reason) { throw new UnsupportedOperationException(); }
	private void spawnSlime(World world, double x, double y, double z) { throw new UnsupportedOperationException(); }
	protected interface SlimeCounter {
		int count(int limit);
		static SlimeCounter around(LivingEntity entity) { throw new UnsupportedOperationException(); }
	}
	public OozingStatusEffect() {}
}
