package net.minecraft.block.entity;

import net.minecraft.block.BlockState;
import net.minecraft.text.Text;
import net.minecraft.util.math.BlockPos;

public class DropperBlockEntity extends DispenserBlockEntity {
	private static Text CONTAINER_NAME_TEXT;
	public DropperBlockEntity(BlockPos blockPos, BlockState blockState) { throw new UnsupportedOperationException(); }
	protected Text getContainerName() { throw new UnsupportedOperationException(); }
	public DropperBlockEntity() {}
}
