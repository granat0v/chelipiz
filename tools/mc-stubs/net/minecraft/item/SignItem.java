package net.minecraft.item;

import net.minecraft.block.AbstractSignBlock;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.entity.SignBlockEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.World;
import org.jspecify.annotations.Nullable;

public class SignItem extends VerticallyAttachableBlockItem {
	public SignItem(Block standingBlock, Block wallBlock, Item.Settings settings) { throw new UnsupportedOperationException(); }
	public SignItem(Item.Settings settings, Block standingBlock, Block wallBlock, Direction verticalAttachmentDirection) { throw new UnsupportedOperationException(); }
	protected boolean postPlacement(BlockPos pos, World world, PlayerEntity player, ItemStack stack, BlockState state) { throw new UnsupportedOperationException(); }
	public SignItem() {}
}
