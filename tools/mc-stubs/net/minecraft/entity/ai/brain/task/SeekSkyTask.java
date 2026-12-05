package net.minecraft.entity.ai.brain.task;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.entity.ai.brain.WalkTarget;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.Heightmap;
import org.jspecify.annotations.Nullable;
import java.util.Optional;

public class SeekSkyTask {
	private static int SEARCH_ATTEMPTS;
	private static int SEARCH_HORIZONTAL_RANGE;
	private static int SEARCH_VERTICAL_RANGE;
	public static SingleTickTask<LivingEntity> create(float speed) { throw new UnsupportedOperationException(); }
	private static Vec3d findNearbySky(ServerWorld world, LivingEntity entity) { throw new UnsupportedOperationException(); }
	public static boolean isSkyVisible(ServerWorld world, LivingEntity entity, BlockPos pos) { throw new UnsupportedOperationException(); }
}
