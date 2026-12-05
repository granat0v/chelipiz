package net.minecraft.entity.ai.brain.task;

import net.minecraft.block.Block;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.intprovider.UniformIntProvider;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.BiPredicate;
import java.util.function.Function;

public class BiasedLongJumpTask<E> extends LongJumpTask<E> {
	private TagKey<Block> favoredBlocks;
	private float biasChance;
	private List<LongJumpTask.Target> unfavoredTargets;
	private boolean useBias;
	public BiasedLongJumpTask(UniformIntProvider cooldownRange, int verticalRange, int horizontalRange, float maxRange, Function<E, SoundEvent> entityToSound, TagKey<Block> favoredBlocks, float biasChance, BiPredicate<E, BlockPos> jumpToPredicate) { throw new UnsupportedOperationException(); }
	protected void run(ServerWorld world, E entity, long time) { throw new UnsupportedOperationException(); }
	protected Optional<LongJumpTask.Target> removeRandomTarget(ServerWorld world) { throw new UnsupportedOperationException(); }
	public BiasedLongJumpTask() {}
}
