package net.minecraft.entity.ai.brain.task;

import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.entity.ai.brain.BlockPosLookTarget;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.entity.ai.brain.WalkTarget;
import net.minecraft.entity.mob.PathAwareEntity;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.util.math.BlockPos;
import org.apache.commons.lang3.mutable.MutableLong;

public class SeekWaterTask {
	private static long RETRY_DELAY_SHORT;
	private static long RETRY_DELAY_LONG;
	private static long RETRY_DELAY_EXTRA;
	private static double MIN_WATER_ENTRY_DISTANCE;
	public static Task<PathAwareEntity> create(int range, float speed) { throw new UnsupportedOperationException(); }
}
