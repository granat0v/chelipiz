package net.minecraft.entity.passive;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.mojang.datafixers.util.Pair;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.entity.ChestBlockEntity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.ai.brain.Activity;
import net.minecraft.entity.ai.brain.Brain;
import net.minecraft.entity.ai.brain.MemoryModuleState;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.entity.ai.brain.sensor.Sensor;
import net.minecraft.entity.ai.brain.sensor.SensorType;
import net.minecraft.entity.ai.brain.task.*;
import net.minecraft.entity.mob.PathAwareEntity;
import net.minecraft.inventory.Inventory;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.intprovider.UniformIntProvider;
import org.jspecify.annotations.Nullable;
import java.util.Map;
import java.util.Set;
import java.util.function.Consumer;
import java.util.function.Predicate;

public class CopperGolemBrain {
	private static float FLEEING_SPEED;
	private static float WALKING_SPEED;
	private static int HORIZONTAL_RANGE;
	private static int VERTICAL_RANGE;
	private static int OPEN_INTERACTION_TICKS;
	private static int PLAY_SOUND_INTERACTION_TICKS;
	private static Predicate<BlockState> INPUT_CHEST_PREDICATE;
	private static Predicate<BlockState> OUTPUT_CHEST_PREDICATE;
	private static ImmutableList<SensorType<? extends Sensor<? super CopperGolemEntity>>> SENSORS;
	private static ImmutableList<MemoryModuleType<?>> MEMORY_MODULES;
	public static Brain.Profile<CopperGolemEntity> createBrainProfile() { throw new UnsupportedOperationException(); }
	protected static Brain<?> create(Brain<CopperGolemEntity> brain) { throw new UnsupportedOperationException(); }
	public static void updateActivity(CopperGolemEntity entity) { throw new UnsupportedOperationException(); }
	private static void addCoreActivities(Brain<CopperGolemEntity> brain) { throw new UnsupportedOperationException(); }
	private static void addIdleActivities(Brain<CopperGolemEntity> brain) { throw new UnsupportedOperationException(); }
	private static Map<MoveItemsTask.InteractionState, MoveItemsTask.InteractionCallback> createInteractionCallbacks() { throw new UnsupportedOperationException(); }
	private static MoveItemsTask.InteractionCallback createInteractionCallback(CopperGolemState state, SoundEvent soundEvent) { throw new UnsupportedOperationException(); }
	private static Consumer<PathAwareEntity> createResetToIdleCallback() { throw new UnsupportedOperationException(); }
	private static Predicate<MoveItemsTask.Storage> createStoragePredicate() { throw new UnsupportedOperationException(); }
}
