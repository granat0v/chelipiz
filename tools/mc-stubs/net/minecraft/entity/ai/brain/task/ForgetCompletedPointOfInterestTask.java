package net.minecraft.entity.ai.brain.task;

import net.minecraft.block.BedBlock;
import net.minecraft.block.BlockState;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.entity.passive.VillagerEntity;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.GlobalPos;
import net.minecraft.world.poi.PointOfInterestType;
import java.util.List;
import java.util.function.Predicate;

public class ForgetCompletedPointOfInterestTask {
	private static double CHECK_RANGE;
	public static Task<LivingEntity> create(Predicate<RegistryEntry<PointOfInterestType>> poiTypePredicate, MemoryModuleType<GlobalPos> poiPosModule) { throw new UnsupportedOperationException(); }
	private static boolean isBedOccupiedByOthers(ServerWorld world, BlockPos pos, LivingEntity entity) { throw new UnsupportedOperationException(); }
	private static boolean isSleepingVillagerAt(ServerWorld world, BlockPos pos) { throw new UnsupportedOperationException(); }
}
