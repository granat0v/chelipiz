package net.minecraft.entity.effect;

import com.google.common.collect.Sets;
import net.minecraft.block.Blocks;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.rule.GameRules;
import java.util.Set;
import java.util.function.ToIntFunction;

class WeavingStatusEffect extends StatusEffect {
	private static int COBWEB_SEARCH_COUNT;
	private static int COBWEB_SEARCH_RADIUS;
	private static int BLOCK_UPDATE_FLAGS;
	private static int COBWEB_PLACE_WORLD_EVENT;
	private ToIntFunction<Random> cobwebCountFunction;
	public WeavingStatusEffect(StatusEffectCategory category, int color, ToIntFunction<Random> cobwebCountFunction) { throw new UnsupportedOperationException(); }
	public void onEntityRemoval(ServerWorld world, LivingEntity entity, int amplifier, Entity.RemovalReason reason) { throw new UnsupportedOperationException(); }
	private void tryPlaceCobweb(ServerWorld world, Random random, BlockPos origin) { throw new UnsupportedOperationException(); }
	public WeavingStatusEffect() {}
}
