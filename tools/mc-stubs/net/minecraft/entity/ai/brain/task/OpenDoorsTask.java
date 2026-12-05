package net.minecraft.entity.ai.brain.task;

import com.mojang.datafixers.kinds.OptionalBox.Mu;
import net.minecraft.block.BlockState;
import net.minecraft.block.DoorBlock;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.brain.Brain;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.entity.ai.brain.MemoryQueryResult;
import net.minecraft.entity.ai.pathing.Path;
import net.minecraft.entity.ai.pathing.PathNode;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.GlobalPos;
import org.apache.commons.lang3.mutable.MutableInt;
import org.apache.commons.lang3.mutable.MutableObject;
import org.jspecify.annotations.Nullable;
import java.util.*;
import java.util.HashSet;

public class OpenDoorsTask {
	private static int RUN_TIME;
	private static double PATHING_DISTANCE;
	private static double REACH_DISTANCE;
	public static Task<LivingEntity> create() { throw new UnsupportedOperationException(); }
	public static void pathToDoor(ServerWorld world, LivingEntity entity, PathNode lastNode, PathNode currentNode, Set<GlobalPos> doors, Optional<List<LivingEntity>> otherMobs) { throw new UnsupportedOperationException(); }
	private static boolean hasOtherMobReachedDoor(LivingEntity entity, BlockPos pos, Optional<List<LivingEntity>> otherMobs) { throw new UnsupportedOperationException(); }
	private static boolean hasReached(Brain<?> brain, BlockPos pos) { throw new UnsupportedOperationException(); }
	private static boolean cannotReachDoor(ServerWorld world, LivingEntity entity, GlobalPos doorPos) { throw new UnsupportedOperationException(); }
	private static Optional<Set<GlobalPos>> storePos(MemoryQueryResult<Mu, Set<GlobalPos>> queryResult, Optional<Set<GlobalPos>> doors, ServerWorld world, BlockPos pos) { throw new UnsupportedOperationException(); }
}
