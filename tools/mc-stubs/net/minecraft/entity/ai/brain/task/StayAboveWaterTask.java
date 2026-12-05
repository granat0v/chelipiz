package net.minecraft.entity.ai.brain.task;

import com.google.common.collect.ImmutableMap;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.server.world.ServerWorld;

public class StayAboveWaterTask<T> extends MultiTickTask<T> {
	private float chance;
	public StayAboveWaterTask(float chance) { throw new UnsupportedOperationException(); }
	public static <T extends MobEntity>boolean isUnderwater(T entity) { throw new UnsupportedOperationException(); }
	protected boolean shouldRun(ServerWorld world, T entity) { throw new UnsupportedOperationException(); }
	protected boolean shouldKeepRunning(ServerWorld world, T entity, long time) { throw new UnsupportedOperationException(); }
	protected void keepRunning(ServerWorld world, T entity, long time) { throw new UnsupportedOperationException(); }
	public StayAboveWaterTask() {}
}
