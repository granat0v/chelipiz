package net.minecraft.entity.ai.brain.task;

import com.google.common.collect.ImmutableMap;
import net.minecraft.block.BlockState;
import net.minecraft.block.ChestBlock;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.ChestBlockEntity;
import net.minecraft.block.entity.LockableContainerBlockEntity;
import net.minecraft.block.enums.ChestType;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.ai.brain.BlockPosLookTarget;
import net.minecraft.entity.ai.brain.MemoryModuleState;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.entity.ai.pathing.MobNavigation;
import net.minecraft.entity.ai.pathing.Path;
import net.minecraft.entity.mob.PathAwareEntity;
import net.minecraft.inventory.Inventory;
import net.minecraft.item.ItemStack;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.*;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.World;
import net.minecraft.world.chunk.WorldChunk;
import org.apache.commons.lang3.function.TriConsumer;
import org.jspecify.annotations.Nullable;
import java.util.*;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.stream.Stream;

public class MoveItemsTask extends MultiTickTask<PathAwareEntity> {
	public static int INTERACTION_TICKS;
	private static int VISITED_POSITION_EXPIRY;
	private static int MAX_STACK_SIZE_AT_ONCE;
	private static int VISITS_UNTIL_COOLDOWN;
	private static int MAX_UNREACHABLE_POSITIONS;
	private static int MIN_INTERACTION_DISTANCE;
	private static int COOLDOWN_EXPIRY;
	private static double QUEUING_RANGE;
	private static double INTERACTION_RANGE;
	private static double FINISHED_NAVIGATION_SIGHT_RANGE;
	private static double INTERACTION_SIGHT_RANGE;
	private float speed;
	private int horizontalRange;
	private int verticalRange;
	private Predicate<BlockState> inputContainerPredicate;
	private Predicate<BlockState> outputContainerPredicate;
	private Predicate<MoveItemsTask.Storage> storagePredicate;
	private Consumer<PathAwareEntity> travellingCallback;
	private Map<MoveItemsTask.InteractionState, MoveItemsTask.InteractionCallback> interactionCallbacks;
	private MoveItemsTask.Storage targetStorage;
	private MoveItemsTask.NavigationState navigationState;
	private MoveItemsTask.InteractionState interactionState;
	private int interactionTicks;
	public MoveItemsTask(float speed, Predicate<BlockState> inputContainerPredicate, Predicate<BlockState> outputChestPredicate, int horizontalRange, int verticalRange, Map<MoveItemsTask.InteractionState, MoveItemsTask.InteractionCallback> interactionCallbacks, Consumer<PathAwareEntity> travellingCallback, Predicate<MoveItemsTask.Storage> storagePredicate) { throw new UnsupportedOperationException(); }
	protected void run(ServerWorld world, PathAwareEntity entity, long time) { throw new UnsupportedOperationException(); }
	protected boolean shouldRun(ServerWorld world, PathAwareEntity entity) { throw new UnsupportedOperationException(); }
	protected boolean shouldKeepRunning(ServerWorld world, PathAwareEntity entity, long time) { throw new UnsupportedOperationException(); }
	protected boolean isTimeLimitExceeded(long time) { throw new UnsupportedOperationException(); }
	protected void keepRunning(ServerWorld world, PathAwareEntity entity, long time) { throw new UnsupportedOperationException(); }
	private boolean tick(ServerWorld world, PathAwareEntity entity) { throw new UnsupportedOperationException(); }
	private void tickQueuing(MoveItemsTask.Storage storage, World world, PathAwareEntity entity) { throw new UnsupportedOperationException(); }
	protected void tickTravelling(Storage storage, World world, PathAwareEntity entity) { throw new UnsupportedOperationException(); }
	private Vec3d atCenterY(PathAwareEntity entity) { throw new UnsupportedOperationException(); }
	protected void tickInteracting(Storage storage, World world, PathAwareEntity entity) { throw new UnsupportedOperationException(); }
	private void transitionToQueuing(PathAwareEntity entity) { throw new UnsupportedOperationException(); }
	private void onCannotUseStorage(PathAwareEntity entity) { throw new UnsupportedOperationException(); }
	private void walkTowardsTargetStorage(PathAwareEntity entity) { throw new UnsupportedOperationException(); }
	private void transitionToInteracting(Storage storage, PathAwareEntity entity) { throw new UnsupportedOperationException(); }
	private void transitionToTravelling(PathAwareEntity entity) { throw new UnsupportedOperationException(); }
	private BiConsumer<PathAwareEntity, Inventory> createSetInteractionStateCallback(InteractionState state) { throw new UnsupportedOperationException(); }
	private void setNavigationState(NavigationState state) { throw new UnsupportedOperationException(); }
	private void setInteractionState(InteractionState state) { throw new UnsupportedOperationException(); }
	private void setLookTarget(Storage storage, PathAwareEntity entity) { throw new UnsupportedOperationException(); }
	private void selectInteractionState(PathAwareEntity entity, Inventory inventory, BiConsumer<PathAwareEntity, Inventory> pickupItemCallback, BiConsumer<PathAwareEntity, Inventory> pickupNoItemCallback, BiConsumer<PathAwareEntity, Inventory> placeItemCallback, BiConsumer<PathAwareEntity, Inventory> placeNoItemCallback) { throw new UnsupportedOperationException(); }
	private Optional<Storage> findStorage(ServerWorld world, PathAwareEntity entity) { throw new UnsupportedOperationException(); }
	private Storage getStorageFor(PathAwareEntity entity, World world, BlockEntity blockEntity, Set<GlobalPos> visitedPositions, Set<GlobalPos> unreachablePositions, Box box) { throw new UnsupportedOperationException(); }
	private boolean isLocked(Storage storage) { throw new UnsupportedOperationException(); }
	private boolean hasValidTargetStorage(World world, PathAwareEntity entity) { throw new UnsupportedOperationException(); }
	private boolean canNavigateTo(World world, Storage storage, PathAwareEntity entity) { throw new UnsupportedOperationException(); }
	private Vec3d getTargetPos(Path path, PathAwareEntity entity) { throw new UnsupportedOperationException(); }
	private Vec3d atCenterY(PathAwareEntity entity, Vec3d pos) { throw new UnsupportedOperationException(); }
	private boolean isChestBlocked(World world, MoveItemsTask.Storage storage) { throw new UnsupportedOperationException(); }
	private boolean isUnchanged(World world, MoveItemsTask.Storage storage) { throw new UnsupportedOperationException(); }
	private Stream<Storage> getContainerStorages(Storage storage, World world) { throw new UnsupportedOperationException(); }
	private Box getSearchBoundingBox(PathAwareEntity entity) { throw new UnsupportedOperationException(); }
	private int getHorizontalRange(PathAwareEntity entity) { throw new UnsupportedOperationException(); }
	private int getVerticalRange(PathAwareEntity entity) { throw new UnsupportedOperationException(); }
	private static Set<GlobalPos> getVisitedPositions(PathAwareEntity entity) { throw new UnsupportedOperationException(); }
	private static Set<GlobalPos> getUnreachablePositions(PathAwareEntity entity) { throw new UnsupportedOperationException(); }
	private boolean hasVisited(Set<GlobalPos> visitedPositions, Set<GlobalPos> checkedPositions, MoveItemsTask.Storage storage, World visited) { throw new UnsupportedOperationException(); }
	private static boolean hasFinishedNavigation(PathAwareEntity entity) { throw new UnsupportedOperationException(); }
	protected void markVisited(PathAwareEntity entity, World world, BlockPos pos) { throw new UnsupportedOperationException(); }
	protected void markUnreachable(PathAwareEntity entity, World world, BlockPos pos) { throw new UnsupportedOperationException(); }
	private boolean testContainer(PathAwareEntity entity, BlockState state) { throw new UnsupportedOperationException(); }
	private static double getSightRange(PathAwareEntity entity) { throw new UnsupportedOperationException(); }
	private boolean isWithinRange(double range, MoveItemsTask.Storage storage, World world, PathAwareEntity entity, Vec3d pos) { throw new UnsupportedOperationException(); }
	private boolean isVisible(World world, boolean nextToStorage, Vec3d pos, MoveItemsTask.Storage storage, PathAwareEntity entity) { throw new UnsupportedOperationException(); }
	private boolean isVisible(MoveItemsTask.Storage storage, World world, PathAwareEntity entity, Vec3d pos) { throw new UnsupportedOperationException(); }
	private boolean matchesStoragePredicate(MoveItemsTask.Storage storage, World world) { throw new UnsupportedOperationException(); }
	private static boolean canPickUpItem(PathAwareEntity entity) { throw new UnsupportedOperationException(); }
	private static boolean hasItem(Inventory inventory) { throw new UnsupportedOperationException(); }
	private static boolean canInsert(PathAwareEntity entity, Inventory inventory) { throw new UnsupportedOperationException(); }
	private static boolean hasExistingStack(PathAwareEntity entity, Inventory inventory) { throw new UnsupportedOperationException(); }
	private void takeStack(PathAwareEntity entity, Inventory inventory) { throw new UnsupportedOperationException(); }
	private void placeStack(PathAwareEntity entity, Inventory inventory) { throw new UnsupportedOperationException(); }
	private static ItemStack extractStack(Inventory inventory) { throw new UnsupportedOperationException(); }
	private static ItemStack insertStack(PathAwareEntity entity, Inventory inventory) { throw new UnsupportedOperationException(); }
	protected void invalidateTargetStorage(PathAwareEntity entity) { throw new UnsupportedOperationException(); }
	protected void resetVisitedPositions(PathAwareEntity entity) { throw new UnsupportedOperationException(); }
	private void cooldown(PathAwareEntity entity) { throw new UnsupportedOperationException(); }
	protected void finishRunning(ServerWorld world, PathAwareEntity entity, long time) { throw new UnsupportedOperationException(); }
	private void resetNavigation(PathAwareEntity entity) { throw new UnsupportedOperationException(); }
	public interface InteractionCallback extends TriConsumer<PathAwareEntity, MoveItemsTask.Storage, Integer> {
	}
	public enum InteractionState {
		PICKUP_ITEM, PICKUP_NO_ITEM, PLACE_ITEM, PLACE_NO_ITEM;
	}
	public enum NavigationState {
		TRAVELLING, QUEUING, INTERACTING;
	}
	public record Storage(BlockPos pos, Inventory inventory, BlockEntity blockEntity, BlockState state) {
		public static MoveItemsTask.Storage forContainer(BlockEntity blockEntity, World world) { throw new UnsupportedOperationException(); }
		public static MoveItemsTask.Storage forContainer(BlockPos pos, World world) { throw new UnsupportedOperationException(); }
		private static Inventory getInventory(BlockEntity blockEntity, BlockState state, World world, BlockPos pos) { throw new UnsupportedOperationException(); }
	}
	public MoveItemsTask() {}
}
