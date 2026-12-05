package net.minecraft.item;

import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.world.World;

public class ItemUsage {
	public static ActionResult consumeHeldItem(World world, PlayerEntity player, Hand hand) { throw new UnsupportedOperationException(); }
	public static ItemStack exchangeStack(ItemStack inputStack, PlayerEntity player, ItemStack outputStack, boolean creativeOverride) { throw new UnsupportedOperationException(); }
	public static ItemStack exchangeStack(ItemStack inputStack, PlayerEntity player, ItemStack outputStack) { throw new UnsupportedOperationException(); }
	public static void spawnItemContents(ItemEntity itemEntity, Iterable<ItemStack> contents) { throw new UnsupportedOperationException(); }
}
