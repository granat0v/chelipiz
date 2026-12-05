package net.minecraft.util;

import net.minecraft.block.BlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.ItemEntity;
import net.minecraft.inventory.Inventory;
import net.minecraft.item.ItemStack;
import net.minecraft.util.collection.DefaultedList;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class ItemScatterer {
	private static double VELOCITY_DEVIATION;
	private static double VERTICAL_VELOCITY_MEAN;
	private static int SPLIT_MIN;
	private static int SPLIT_RANGE;
	public static void spawn(World world, BlockPos pos, Inventory inventory) { throw new UnsupportedOperationException(); }
	public static void spawn(World world, Entity entity, Inventory inventory) { throw new UnsupportedOperationException(); }
	private static void spawn(World world, double x, double y, double z, Inventory inventory) { throw new UnsupportedOperationException(); }
	public static void spawn(World world, BlockPos pos, DefaultedList<ItemStack> stacks) { throw new UnsupportedOperationException(); }
	public static void spawn(World world, double x, double y, double z, ItemStack stack) { throw new UnsupportedOperationException(); }
	public static void onStateReplaced(BlockState state, World world, BlockPos pos) { throw new UnsupportedOperationException(); }
}
