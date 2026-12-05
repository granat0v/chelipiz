package net.minecraft.entity.ai.brain.task;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.brain.MemoryModuleState;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.entity.passive.VillagerEntity;
import net.minecraft.inventory.SimpleInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.village.VillagerProfession;
import java.util.Set;
import java.util.stream.Collectors;

public class GatherItemsVillagerTask extends MultiTickTask<VillagerEntity> {
	private static float WALK_SPEED;
	private static int APPROACH_RANGE;
	private static double TALK_DISTANCE_SQ;
	private static int WHEAT_SHARE_THRESHOLD;
	private Set<Item> gatherableItems;
	public GatherItemsVillagerTask() { throw new UnsupportedOperationException(); }
	protected boolean shouldRun(ServerWorld world, VillagerEntity entity) { throw new UnsupportedOperationException(); }
	protected boolean shouldKeepRunning(ServerWorld world, VillagerEntity entity, long time) { throw new UnsupportedOperationException(); }
	protected void run(ServerWorld world, VillagerEntity entity, long time) { throw new UnsupportedOperationException(); }
	protected void keepRunning(ServerWorld world, VillagerEntity entity, long time) { throw new UnsupportedOperationException(); }
	protected void finishRunning(ServerWorld world, VillagerEntity entity, long time) { throw new UnsupportedOperationException(); }
	private static Set<Item> getGatherableItems(VillagerEntity entity, VillagerEntity target) { throw new UnsupportedOperationException(); }
	private static void giveHalfOfStack(VillagerEntity villager, Set<Item> validItems, LivingEntity target) { throw new UnsupportedOperationException(); }
}
