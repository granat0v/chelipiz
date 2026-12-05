package net.minecraft.entity.ai.brain.task;

import com.google.common.collect.ImmutableList;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.ComposterBlock;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.entity.passive.VillagerEntity;
import net.minecraft.inventory.SimpleInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.GlobalPos;
import java.util.List;
import java.util.Optional;

public class FarmerWorkTask extends VillagerWorkTask {
	private static List<Item> COMPOSTABLES;
	private static int COMPOSTER_FULL_LEVEL;
	private static int COMPOSTER_ALMOST_FULL_LEVEL;
	private static int MAX_COMPOST_ATTEMPTS;
	private static int MIN_SEED_SURPLUS;
	private static int MAX_BREAD_IN_INVENTORY;
	private static int WHEAT_PER_BREAD;
	private static int WORLD_EVENT_COMPOSTER;
	private static float DROP_OFFSET_Y;
	protected void performAdditionalWork(ServerWorld world, VillagerEntity entity) { throw new UnsupportedOperationException(); }
	private void compostSeeds(ServerWorld world, VillagerEntity entity, GlobalPos pos, BlockState composterState) { throw new UnsupportedOperationException(); }
	private void syncComposterEvent(ServerWorld world, BlockState oldState, BlockPos pos, BlockState newState) { throw new UnsupportedOperationException(); }
	private void craftAndDropBread(ServerWorld world, VillagerEntity villager) { throw new UnsupportedOperationException(); }
}
