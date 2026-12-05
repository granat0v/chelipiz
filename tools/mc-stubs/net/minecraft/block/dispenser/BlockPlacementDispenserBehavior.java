package net.minecraft.block.dispenser;

import com.mojang.logging.LogUtils;
import net.minecraft.block.DispenserBlock;
import net.minecraft.item.AutomaticItemPlacementContext;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPointer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import org.slf4j.Logger;

public class BlockPlacementDispenserBehavior extends FallibleItemDispenserBehavior {
	private static Logger LOGGER;
	protected ItemStack dispenseSilently(BlockPointer pointer, ItemStack stack) { throw new UnsupportedOperationException(); }
}
