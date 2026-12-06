package net.minecraft.entity.ai.brain.task;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import org.apache.commons.lang3.tuple.Pair;
import net.minecraft.block.BedBlock;
import net.minecraft.block.BlockState;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.entity.ai.brain.MemoryModuleState;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.entity.passive.PassiveEntity;
import net.minecraft.entity.passive.VillagerEntity;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.village.VillagerProfession;
import net.minecraft.village.raid.Raid;
import net.minecraft.world.poi.PointOfInterestTypes;
import java.util.Optional;

public class VillagerTaskListProvider {
	private static float JOB_WALKING_SPEED;
	public static int CORE_TASK_PRIORITY;
	public static int SECONDARY_TASK_PRIORITY;
	public static float TASK_SPEED_MODIFIER;
	public static ImmutableList<Pair<Integer, ? extends Task<? super VillagerEntity>>> createCoreTasks(RegistryEntry<VillagerProfession> profession, float speed) { throw new UnsupportedOperationException(); }
	private static boolean isUnoccupiedBedAt(ServerWorld world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public static ImmutableList<Pair<Integer, ? extends Task<? super VillagerEntity>>> createWorkTasks(RegistryEntry<VillagerProfession> profession, float speed) { throw new UnsupportedOperationException(); }
	public static ImmutableList<Pair<Integer, ? extends Task<? super VillagerEntity>>> createPlayTasks(float speed) { throw new UnsupportedOperationException(); }
	public static ImmutableList<Pair<Integer, ? extends Task<? super VillagerEntity>>> createRestTasks(RegistryEntry<VillagerProfession> registryEntry, float speed) { throw new UnsupportedOperationException(); }
	public static ImmutableList<Pair<Integer, ? extends Task<? super VillagerEntity>>> createMeetTasks(RegistryEntry<VillagerProfession> registryEntry, float speed) { throw new UnsupportedOperationException(); }
	public static ImmutableList<Pair<Integer, ? extends Task<? super VillagerEntity>>> createIdleTasks(RegistryEntry<VillagerProfession> registryEntry, float speed) { throw new UnsupportedOperationException(); }
	public static ImmutableList<Pair<Integer, ? extends Task<? super VillagerEntity>>> createPanicTasks(RegistryEntry<VillagerProfession> registryEntry, float speed) { throw new UnsupportedOperationException(); }
	public static ImmutableList<Pair<Integer, ? extends Task<? super VillagerEntity>>> createPreRaidTasks(RegistryEntry<VillagerProfession> registryEntry, float speed) { throw new UnsupportedOperationException(); }
	public static ImmutableList<Pair<Integer, ? extends Task<? super VillagerEntity>>> createRaidTasks(RegistryEntry<VillagerProfession> registryEntry, float speed) { throw new UnsupportedOperationException(); }
	public static ImmutableList<Pair<Integer, ? extends Task<? super VillagerEntity>>> createHideTasks(RegistryEntry<VillagerProfession> registryEntry, float speed) { throw new UnsupportedOperationException(); }
	private static Pair<Integer, Task<LivingEntity>> createFreeFollowTask() { throw new UnsupportedOperationException(); }
	private static Pair<Integer, Task<LivingEntity>> createBusyFollowTask() { throw new UnsupportedOperationException(); }
	private static boolean hasActiveRaid(ServerWorld world, LivingEntity entity) { throw new UnsupportedOperationException(); }
	private static boolean wonRaid(ServerWorld world, LivingEntity entity) { throw new UnsupportedOperationException(); }
}
