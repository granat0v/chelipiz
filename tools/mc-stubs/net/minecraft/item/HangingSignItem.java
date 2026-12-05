package net.minecraft.item;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.WallHangingSignBlock;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.WorldView;

public class HangingSignItem extends SignItem {
	public HangingSignItem(Block hangingSign, Block wallHangingSign, Item.Settings settings) { throw new UnsupportedOperationException(); }
	protected boolean canPlaceAt(WorldView world, BlockState state, BlockPos pos) { throw new UnsupportedOperationException(); }
	public HangingSignItem() {}
}
