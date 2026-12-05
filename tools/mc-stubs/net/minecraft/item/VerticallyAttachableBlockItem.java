package net.minecraft.item;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.ShapeContext;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.WorldView;
import org.jspecify.annotations.Nullable;
import java.util.Map;

public class VerticallyAttachableBlockItem extends BlockItem {
	protected Block wallBlock;
	private Direction verticalAttachmentDirection;
	public VerticallyAttachableBlockItem(Block standingBlock, Block wallBlock, Direction verticalAttachmentDirection, Item.Settings settings) { throw new UnsupportedOperationException(); }
	protected boolean canPlaceAt(WorldView world, BlockState state, BlockPos pos) { throw new UnsupportedOperationException(); }
	protected BlockState getPlacementState(ItemPlacementContext context) { throw new UnsupportedOperationException(); }
	public void appendBlocks(Map<Block, Item> map, Item item) { throw new UnsupportedOperationException(); }
	public VerticallyAttachableBlockItem() {}
}
