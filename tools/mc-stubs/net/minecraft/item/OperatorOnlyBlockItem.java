package net.minecraft.item;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.entity.player.PlayerEntity;
import org.jspecify.annotations.Nullable;

public class OperatorOnlyBlockItem extends BlockItem {
	public OperatorOnlyBlockItem(Block block, Item.Settings settings) { throw new UnsupportedOperationException(); }
	protected BlockState getPlacementState(ItemPlacementContext context) { throw new UnsupportedOperationException(); }
	public OperatorOnlyBlockItem() {}
}
