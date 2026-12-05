package net.minecraft.entity;

import net.minecraft.block.*;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import java.util.Optional;

public class LargeEntitySpawnHelper {
	public static <T extends MobEntity>Optional<T> trySpawnAt(EntityType<T> entityType, SpawnReason reason, ServerWorld world, BlockPos pos, int tries, int horizontalRange, int verticalRange, LargeEntitySpawnHelper.Requirements requirements, boolean requireEmptySpace) { throw new UnsupportedOperationException(); }
	private static boolean findSpawnPos(ServerWorld world, int verticalRange, BlockPos.Mutable pos, LargeEntitySpawnHelper.Requirements requirements) { throw new UnsupportedOperationException(); }
	public interface Requirements {
		public static final LargeEntitySpawnHelper.Requirements IRON_GOLEM = null;
		public static final LargeEntitySpawnHelper.Requirements WARDEN = null;
		public static final LargeEntitySpawnHelper.Requirements CREAKING = null;
		boolean canSpawnOn(ServerWorld world, BlockPos pos, BlockState state, BlockPos abovePos, BlockState aboveState);
	}
}
