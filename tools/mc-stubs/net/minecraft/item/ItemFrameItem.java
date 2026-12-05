package net.minecraft.item;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.decoration.AbstractDecorationEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;

public class ItemFrameItem extends DecorationItem {
	public ItemFrameItem(EntityType<? extends AbstractDecorationEntity> entityType, Item.Settings settings) { throw new UnsupportedOperationException(); }
	protected boolean canPlaceOn(PlayerEntity player, Direction side, ItemStack stack, BlockPos pos) { throw new UnsupportedOperationException(); }
	public ItemFrameItem() {}
}
