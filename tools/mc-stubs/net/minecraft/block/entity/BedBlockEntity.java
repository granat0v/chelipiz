package net.minecraft.block.entity;

import net.minecraft.block.BedBlock;
import net.minecraft.block.BlockState;
import net.minecraft.network.packet.s2c.play.BlockEntityUpdateS2CPacket;
import net.minecraft.util.DyeColor;
import net.minecraft.util.math.BlockPos;

public class BedBlockEntity extends BlockEntity {
	private DyeColor color;
	public BedBlockEntity(BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	public BedBlockEntity(BlockPos pos, BlockState state, DyeColor color) { throw new UnsupportedOperationException(); }
	public BlockEntityUpdateS2CPacket toUpdatePacket() { throw new UnsupportedOperationException(); }
	public DyeColor getColor() { throw new UnsupportedOperationException(); }
	public BedBlockEntity() {}
}
